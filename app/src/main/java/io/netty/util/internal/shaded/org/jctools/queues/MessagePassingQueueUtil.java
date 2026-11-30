package io.netty.util.internal.shaded.org.jctools.queues;

import defpackage.a;
import io.netty.util.internal.shaded.org.jctools.util.PortableJvmInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class MessagePassingQueueUtil {
    public static <E> void drain(MessagePassingQueue<E> messagePassingQueue, MessagePassingQueue$Consumer<E> messagePassingQueue$Consumer, MessagePassingQueue$WaitStrategy messagePassingQueue$WaitStrategy, MessagePassingQueue$ExitCondition messagePassingQueue$ExitCondition) {
        if (messagePassingQueue$Consumer == null) {
            xm5.a("c is null");
            return;
        }
        if (messagePassingQueue$WaitStrategy == null) {
            xm5.a("wait is null");
            return;
        }
        if (messagePassingQueue$ExitCondition == null) {
            xm5.a("exit condition is null");
            return;
        }
        while (true) {
            int iIdle = 0;
            while (messagePassingQueue$ExitCondition.keepRunning()) {
                E eRelaxedPoll = messagePassingQueue.relaxedPoll();
                if (eRelaxedPoll == null) {
                    iIdle = messagePassingQueue$WaitStrategy.idle(iIdle);
                } else {
                    messagePassingQueue$Consumer.accept(eRelaxedPoll);
                }
            }
            return;
        }
    }

    public static <E> void fill(MessagePassingQueue<E> messagePassingQueue, MessagePassingQueue$Supplier<E> messagePassingQueue$Supplier, MessagePassingQueue$WaitStrategy messagePassingQueue$WaitStrategy, MessagePassingQueue$ExitCondition messagePassingQueue$ExitCondition) {
        if (messagePassingQueue$WaitStrategy == null) {
            xm5.a("waiter is null");
            return;
        }
        if (messagePassingQueue$ExitCondition == null) {
            xm5.a("exit condition is null");
            return;
        }
        while (true) {
            int iIdle = 0;
            while (messagePassingQueue$ExitCondition.keepRunning()) {
                if (messagePassingQueue.fill(messagePassingQueue$Supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH) == 0) {
                    iIdle = messagePassingQueue$WaitStrategy.idle(iIdle);
                }
            }
            return;
        }
    }

    public static <E> int fillBounded(MessagePassingQueue<E> messagePassingQueue, MessagePassingQueue$Supplier<E> messagePassingQueue$Supplier) {
        return fillInBatchesToLimit(messagePassingQueue, messagePassingQueue$Supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH, messagePassingQueue.capacity());
    }

    public static <E> int fillInBatchesToLimit(MessagePassingQueue<E> messagePassingQueue, MessagePassingQueue$Supplier<E> messagePassingQueue$Supplier, int i, int i2) {
        long j = 0;
        do {
            int iFill = messagePassingQueue.fill(messagePassingQueue$Supplier, i);
            if (iFill == 0) {
                return (int) j;
            }
            j += (long) iFill;
        } while (j <= i2);
        return (int) j;
    }

    public static <E> int fillUnbounded(MessagePassingQueue<E> messagePassingQueue, MessagePassingQueue$Supplier<E> messagePassingQueue$Supplier) {
        return fillInBatchesToLimit(messagePassingQueue, messagePassingQueue$Supplier, PortableJvmInfo.RECOMENDED_OFFER_BATCH, 4096);
    }

    public static <E> int drain(MessagePassingQueue<E> messagePassingQueue, MessagePassingQueue$Consumer<E> messagePassingQueue$Consumer) {
        int i = 0;
        if (messagePassingQueue$Consumer == null) {
            xm5.a("c is null");
            return 0;
        }
        while (true) {
            E eRelaxedPoll = messagePassingQueue.relaxedPoll();
            if (eRelaxedPoll == null) {
                return i;
            }
            i++;
            messagePassingQueue$Consumer.accept(eRelaxedPoll);
        }
    }

    public static <E> int drain(MessagePassingQueue<E> messagePassingQueue, MessagePassingQueue$Consumer<E> messagePassingQueue$Consumer, int i) {
        int i2 = 0;
        if (messagePassingQueue$Consumer == null) {
            xm5.a("c is null");
            return 0;
        }
        if (i < 0) {
            a.a("limit is negative: ", i);
            return 0;
        }
        if (i == 0) {
            return 0;
        }
        while (i2 < i) {
            E eRelaxedPoll = messagePassingQueue.relaxedPoll();
            if (eRelaxedPoll == null) {
                break;
            }
            messagePassingQueue$Consumer.accept(eRelaxedPoll);
            i2++;
        }
        return i2;
    }
}

package io.netty.util.internal.shaded.org.jctools.queues;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface MessagePassingQueue<T> {
    public static final int UNBOUNDED_CAPACITY = -1;

    int capacity();

    void clear();

    int drain(MessagePassingQueue$Consumer<T> messagePassingQueue$Consumer);

    int drain(MessagePassingQueue$Consumer<T> messagePassingQueue$Consumer, int i);

    void drain(MessagePassingQueue$Consumer<T> messagePassingQueue$Consumer, MessagePassingQueue$WaitStrategy messagePassingQueue$WaitStrategy, MessagePassingQueue$ExitCondition messagePassingQueue$ExitCondition);

    int fill(MessagePassingQueue$Supplier<T> messagePassingQueue$Supplier);

    int fill(MessagePassingQueue$Supplier<T> messagePassingQueue$Supplier, int i);

    void fill(MessagePassingQueue$Supplier<T> messagePassingQueue$Supplier, MessagePassingQueue$WaitStrategy messagePassingQueue$WaitStrategy, MessagePassingQueue$ExitCondition messagePassingQueue$ExitCondition);

    boolean isEmpty();

    boolean offer(T t);

    T peek();

    T poll();

    boolean relaxedOffer(T t);

    T relaxedPeek();

    T relaxedPoll();

    int size();
}

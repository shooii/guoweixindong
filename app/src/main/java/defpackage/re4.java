package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class re4 implements Executor {
    public final Executor b;
    public final Deque a = new ArrayDeque();
    public final re4$b c = new re4$b(this);
    public re4$c d = re4$c.IDLE;
    public long e = 0;

    public re4(Executor executor) {
        this.b = (Executor) hw3.g(executor);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x005f  */
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        re4$c re4_c;
        boolean z;
        hw3.g(runnable);
        synchronized (this.a) {
            re4$c re4_c2 = this.d;
            if (re4_c2 != re4$c.RUNNING && re4_c2 != (re4_c = re4$c.QUEUED)) {
                long j = this.e;
                re4$a re4_a = new re4$a(this, runnable);
                this.a.add(re4_a);
                re4$c re4_c3 = re4$c.QUEUING;
                this.d = re4_c3;
                try {
                    this.b.execute(this.c);
                    if (this.d != re4_c3) {
                        return;
                    }
                    synchronized (this.a) {
                        try {
                            if (this.e == j && this.d == re4_c3) {
                                this.d = re4_c;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.a) {
                        try {
                            re4$c re4_c4 = this.d;
                            if (re4_c4 != re4$c.IDLE && re4_c4 != re4$c.QUEUING) {
                                z = false;
                            } else if (this.a.removeLastOccurrence(re4_a)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!(e instanceof RejectedExecutionException) || z) {
                                throw e;
                            }
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            this.a.add(runnable);
        }
    }
}

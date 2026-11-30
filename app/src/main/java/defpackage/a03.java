package defpackage;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a03 extends e06 {
    public static final ThreadLocal b = new ThreadLocal();
    public final ThreadPoolExecutor a;

    public a03() {
        ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(iAvailableProcessors, iAvailableProcessors, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new uq6(threadFactoryDefaultThreadFactory));
        this.a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static void R(Deque deque, Runnable runnable) {
        ew3.k(deque);
        deque.add(runnable);
        if (deque.size() <= 1) {
            do {
                runnable.run();
                deque.removeFirst();
                runnable = (Runnable) deque.peekFirst();
            } while (runnable != null);
        }
    }

    public static /* synthetic */ void k(Runnable runnable) {
        R((Deque) b.get(), runnable);
    }

    public static /* synthetic */ void l(Runnable runnable) {
        b.set(new ArrayDeque());
        runnable.run();
    }

    @Override // defpackage.jf7
    public final /* synthetic */ Object b() {
        return this.a;
    }

    @Override // defpackage.e06
    public final ExecutorService e() {
        return this.a;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Deque deque = (Deque) b.get();
        if (deque == null || deque.size() > 1) {
            this.a.execute(new ln6(runnable));
        } else {
            R(deque, runnable);
        }
    }
}

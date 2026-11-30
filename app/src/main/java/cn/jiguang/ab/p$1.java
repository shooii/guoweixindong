package cn.jiguang.ab;

import defpackage.bi1;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p$1 extends ThreadPoolExecutor implements AutoCloseable {
    final /* synthetic */ p a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p$1(p pVar, int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactory threadFactory) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactory);
        this.a = pVar;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void afterExecute(Runnable runnable, Throwable th) {
        try {
            if (getActiveCount() > 1 || !getQueue().isEmpty() || p.a(this.a).hasMessages(233)) {
                return;
            }
        } catch (Throwable unused) {
        }
        try {
            p.b(this.a).set(true);
            p.c(this.a).countDown();
        } catch (Throwable unused2) {
        }
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        bi1.a(this);
    }
}

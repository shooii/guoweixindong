package cn.jiguang.commons.C;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$d implements ThreadFactory {
    private final String a;
    private final AtomicInteger b = new AtomicInteger(1);

    public a$d(String str) {
        this.a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, this.a + "_" + this.b.getAndIncrement());
        thread.setDaemon(true);
        thread.setUncaughtExceptionHandler(new a$d$a(this));
        return thread;
    }
}

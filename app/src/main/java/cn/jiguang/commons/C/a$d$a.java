package cn.jiguang.commons.C;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$d$a implements Thread$UncaughtExceptionHandler {
    final /* synthetic */ a$d a;

    public a$d$a(a$d a_d) {
        this.a = a_d;
    }

    @Override // java.lang.Thread$UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        cn.jiguang.commons.w.a.a("SdkThreadPoolManager", "uncaught exception in thread " + thread.getName(), th);
    }
}

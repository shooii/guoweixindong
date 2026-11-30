package cn.jiguang.au;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class b implements Runnable {
    private Thread$UncaughtExceptionHandler a;
    protected String h;

    public b(String str) {
        this.h = str;
        this.a = new b$2(this);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setUncaughtExceptionHandler(this.a);
        a();
        Thread.currentThread().setUncaughtExceptionHandler(null);
    }

    public b() {
        this.a = new b$1(this);
    }
}

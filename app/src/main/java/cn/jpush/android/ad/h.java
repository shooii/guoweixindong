package cn.jpush.android.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class h implements Runnable {
    private Thread$UncaughtExceptionHandler a;
    protected String e;

    public h(String str) {
        this.e = str;
        this.a = new h$2(this);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public void run() {
        Thread.currentThread().setUncaughtExceptionHandler(this.a);
        a();
        Thread.currentThread().setUncaughtExceptionHandler(null);
    }

    public h() {
        this.a = new h$1(this);
    }
}

package cn.jpush.android.ad;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$a$1 implements Runnable {
    final /* synthetic */ Runnable a;
    final /* synthetic */ f$a b;

    public f$a$1(f$a f_a, Runnable runnable) {
        this.b = f_a;
        this.a = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.run();
    }
}

package cn.jpush.android.ac;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$5 implements Runnable {
    final /* synthetic */ Throwable a;
    final /* synthetic */ e b;

    public e$5(e eVar, Throwable th) {
        this.b = eVar;
        this.a = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        throw new RuntimeException(this.a);
    }
}

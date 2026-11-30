package cn.jiguang.as;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$1 implements Runnable {
    final /* synthetic */ a a;

    public a$1(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a.a(this.a).get()) {
            return;
        }
        a.b(this.a);
    }
}

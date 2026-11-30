package cn.jiguang.commons.y;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a$a implements Runnable {
    final /* synthetic */ a$a a;

    public a$a$a(a$a a_a) {
        this.a = a_a;
    }

    @Override // java.lang.Runnable
    public void run() {
        cn.jiguang.commons.w.a.a(this.a.a, "delay time is over,ready to request");
        this.a.b.run();
    }
}

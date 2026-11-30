package cn.jiguang.v;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$2 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ g b;

    public g$2(g gVar, String str) {
        this.b = gVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        g.a(this.b, this.a);
    }
}

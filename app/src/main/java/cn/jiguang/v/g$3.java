package cn.jiguang.v;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$3 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ cn.jiguang.e.a b;
    final /* synthetic */ g c;

    public g$3(g gVar, String str, cn.jiguang.e.a aVar) {
        this.c = gVar;
        this.a = str;
        this.b = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        g.a(this.c, this.a, this.b);
    }
}

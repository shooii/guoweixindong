package cn.jiguang.commons.H;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$a$a implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ h$a b;

    public h$a$a(h$a h_a, String str) {
        this.b = h_a;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        h.a(this.b.a, this.a);
    }
}

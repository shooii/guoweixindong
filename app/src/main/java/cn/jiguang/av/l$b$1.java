package cn.jiguang.av;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l$b$1 implements Runnable {
    final /* synthetic */ l$b a;

    public l$b$1(l$b l_b) {
        this.a = l_b;
    }

    @Override // java.lang.Runnable
    public void run() {
        l$b.a(this.a).run();
    }
}

package cn.jiguang.commons.J;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$d implements Runnable {
    final /* synthetic */ a$f a;
    final /* synthetic */ a b;

    public a$d(a aVar, a$f a_f) {
        this.b = aVar;
        this.a = a_f;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a.c(this.b).get()) {
            a.c(this.b, this.a);
            a.d(this.b);
        }
    }
}

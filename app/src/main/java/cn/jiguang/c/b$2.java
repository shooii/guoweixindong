package cn.jiguang.c;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 implements Runnable {
    final /* synthetic */ Object[] a;
    final /* synthetic */ b b;

    public b$2(b bVar, Object[] objArr) {
        this.b = bVar;
        this.a = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        cn.jiguang.dy.b.a().a(cn.jiguang.av.c.a(), ((Integer) this.a[0]).intValue());
    }
}

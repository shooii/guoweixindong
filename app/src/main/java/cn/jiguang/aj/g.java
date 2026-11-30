package cn.jiguang.aj;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g {
    private volatile cn.jiguang.ak.i a;
    private final Object b = new Object();

    public cn.jiguang.ak.i a() {
        cn.jiguang.ak.i iVarJ;
        synchronized (this.b) {
            try {
                iVarJ = this.a != null ? this.a.j() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return iVarJ;
    }

    public g$a b() {
        g$a g_a;
        synchronized (this.b) {
            try {
                if (this.a != null) {
                    this.a.i();
                }
                cn.jiguang.ak.i iVar = this.a;
                this.a = new cn.jiguang.ak.i();
                g_a = new g$a(this.a.j(), iVar != null ? iVar.j() : null);
            } catch (Throwable th) {
                throw th;
            }
        }
        return g_a;
    }
}

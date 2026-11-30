package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class in3 implements gz3 {
    public static final dx0 c = gn3.b();
    public static final gz3 d = hn3.a();
    public dx0 a;
    public volatile gz3 b;

    public in3(dx0 dx0Var, gz3 gz3Var) {
        this.a = dx0Var;
        this.b = gz3Var;
    }

    public static in3 a() {
        return new in3(c, d);
    }

    public static /* synthetic */ Object c() {
        return null;
    }

    public void d(gz3 gz3Var) {
        dx0 dx0Var;
        if (this.b != d) {
            uk5.a("provide() can be called only once.");
            return;
        }
        synchronized (this) {
            dx0Var = this.a;
            this.a = null;
            this.b = gz3Var;
        }
        dx0Var.a(gz3Var);
    }

    @Override // defpackage.gz3
    public Object get() {
        return this.b.get();
    }

    public static /* synthetic */ void b(gz3 gz3Var) {
    }
}

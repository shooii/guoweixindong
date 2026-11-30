package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class pr4$b implements mr4 {
    public static final mr4 d = new qr4();
    public final Object a = new Object();
    public volatile mr4 b;
    public Object c;

    public pr4$b(mr4 mr4Var) {
        this.b = (mr4) fw3.n(mr4Var);
    }

    public static /* synthetic */ Void a() {
        throw new IllegalStateException();
    }

    @Override // defpackage.mr4
    public Object get() {
        mr4 mr4Var = this.b;
        mr4 mr4Var2 = d;
        if (mr4Var != mr4Var2) {
            synchronized (this.a) {
                try {
                    if (this.b != mr4Var2) {
                        Object obj = this.b.get();
                        this.c = obj;
                        this.b = mr4Var2;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return q53.a(this.c);
    }

    public String toString() {
        Object obj = this.b;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (obj == d) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}

package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a31 implements iz3, mj2 {
    public static final Object c = new Object();
    public volatile iz3 a;
    public volatile Object b = c;

    public a31(iz3 iz3Var) {
        this.a = iz3Var;
    }

    public static mj2 a(iz3 iz3Var) {
        return iz3Var instanceof mj2 ? (mj2) iz3Var : new a31((iz3) bw3.b(iz3Var));
    }

    public static iz3 b(iz3 iz3Var) {
        bw3.b(iz3Var);
        return iz3Var instanceof a31 ? iz3Var : new a31(iz3Var);
    }

    public static Object c(Object obj, Object obj2) {
        if (obj == c || obj == obj2) {
            return obj2;
        }
        kt1.a("Scoped provider was invoked recursively returning different results: ", obj, " & ", obj2, ". This is likely due to a circular dependency.");
        return null;
    }

    @Override // defpackage.iz3
    public Object get() {
        Object obj;
        Object obj2 = this.b;
        Object obj3 = c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.b;
                if (obj == obj3) {
                    obj = this.a.get();
                    this.b = c(this.b, obj);
                    this.a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}

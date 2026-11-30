package defpackage;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class lz0 extends WeakReference {
    public lz0(iz0 iz0Var) {
        super(iz0Var);
    }

    public boolean a(Object obj) {
        iz0 iz0Var = (iz0) get();
        return (obj instanceof iz0) && iz0Var != null && iz0Var.a() == ((iz0) obj).a();
    }

    public boolean b() {
        return get() == 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof WeakReference)) {
            return false;
        }
        iz0 iz0Var = (iz0) get();
        Object obj2 = ((WeakReference) obj).get();
        return iz0Var != null && (obj2 instanceof iz0) && iz0Var.a().equals(((iz0) obj2).a());
    }

    public int hashCode() {
        if (get() != 0) {
            return ((iz0) get()).hashCode();
        }
        return 0;
    }
}

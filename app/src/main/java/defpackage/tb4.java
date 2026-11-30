package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tb4 {
    public final xb4 a;
    public b44$b b;

    public tb4(xb4 xb4Var) {
        xb4Var.getClass();
        this.a = xb4Var;
    }

    public final Bundle a(String str) {
        str.getClass();
        return this.a.c(str);
    }

    public final tb4$b b(String str) {
        str.getClass();
        return this.a.d(str);
    }

    public final void c(String str, tb4$b tb4_b) {
        str.getClass();
        tb4_b.getClass();
        this.a.i(str, tb4_b);
    }

    public final void d(Class cls) {
        cls.getClass();
        if (!this.a.e()) {
            uk5.a("Can not perform this action after onSaveInstanceState");
            return;
        }
        b44$b b44_b = this.b;
        if (b44_b == null) {
            b44_b = new b44$b(this);
        }
        this.b = b44_b;
        try {
            cls.getDeclaredConstructor(null);
            b44$b b44_b2 = this.b;
            if (b44_b2 != null) {
                b44_b2.b(cls.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }
}

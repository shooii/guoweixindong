package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class hx0 implements he4 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final tv1 d;

    public hx0(CharSequence charSequence, int i, int i2, tv1 tv1Var) {
        charSequence.getClass();
        tv1Var.getClass();
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = tv1Var;
    }

    public static final /* synthetic */ tv1 b(hx0 hx0Var) {
        return hx0Var.d;
    }

    public static final /* synthetic */ CharSequence c(hx0 hx0Var) {
        return hx0Var.a;
    }

    public static final /* synthetic */ int d(hx0 hx0Var) {
        return hx0Var.c;
    }

    public static final /* synthetic */ int e(hx0 hx0Var) {
        return hx0Var.b;
    }

    @Override // defpackage.he4
    public Iterator iterator() {
        return new hx0$a(this);
    }
}

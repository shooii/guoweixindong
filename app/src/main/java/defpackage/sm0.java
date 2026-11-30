package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class sm0 implements dw4 {
    public final int a;
    public final int b;
    public q54 c;

    public sm0(int i, int i2) {
        if (!b85.t(i, i2)) {
            th5.a("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: ", i, " and height: ", i2);
            throw null;
        }
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.dw4
    public final void a(aj4 aj4Var) {
        aj4Var.d(this.a, this.b);
    }

    @Override // defpackage.dw4
    public final void e(q54 q54Var) {
        this.c = q54Var;
    }

    @Override // defpackage.dw4
    public final q54 getRequest() {
        return this.c;
    }

    @Override // defpackage.sk2
    public void onDestroy() {
    }

    @Override // defpackage.sk2
    public void onStart() {
    }

    @Override // defpackage.sk2
    public void onStop() {
    }

    @Override // defpackage.dw4
    public void c(Drawable drawable) {
    }

    @Override // defpackage.dw4
    public final void f(aj4 aj4Var) {
    }

    @Override // defpackage.dw4
    public void g(Drawable drawable) {
    }

    public sm0() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}

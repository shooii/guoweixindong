package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q20 implements k75 {
    public final o21 b;

    public q20(Context context) {
        this.b = o21.c(context);
    }

    @Override // defpackage.k75
    public bi0 a(k75$b k75_b, int i) {
        g33 g33VarH0 = g33.h0();
        mf4$b mf4_b = new mf4$b();
        mf4_b.z(ax4.b(k75_b, i));
        g33VarH0.I(j75.z, mf4_b.p());
        g33VarH0.I(j75.B, p20.a);
        o70$a o70_a = new o70$a();
        o70_a.t(ax4.a(k75_b, i));
        g33VarH0.I(j75.A, o70_a.h());
        g33VarH0.I(j75.C, k75_b == k75$b.IMAGE_CAPTURE ? n62.c : u00.a);
        if (k75_b == k75$b.PREVIEW) {
            g33VarH0.I(y62.s, this.b.f());
        }
        g33VarH0.I(y62.n, Integer.valueOf(this.b.d(true).getRotation()));
        if (k75_b == k75$b.VIDEO_CAPTURE || k75_b == k75$b.STREAM_SHARING) {
            g33VarH0.I(j75.H, Boolean.TRUE);
        }
        return ln3.g0(g33VarH0);
    }
}

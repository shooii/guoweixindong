package defpackage;

import android.hardware.camera2.CaptureRequest$Key;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k20$a implements hd1 {
    public final g33 a = g33.h0();

    @Override // defpackage.hd1
    public d33 a() {
        return this.a;
    }

    public k20 c() {
        return new k20(ln3.g0(this.a));
    }

    public k20$a d(bi0 bi0Var) {
        e(bi0Var, bi0$c.OPTIONAL);
        return this;
    }

    public k20$a e(bi0 bi0Var, bi0$c bi0_c) {
        for (bi0$a bi0_a : bi0Var.c()) {
            this.a.W(bi0_a, bi0_c, bi0Var.d(bi0_a));
        }
        return this;
    }

    public k20$a f(CaptureRequest$Key captureRequest$Key, Object obj) {
        this.a.I(k20.e0(captureRequest$Key), obj);
        return this;
    }

    public k20$a g(CaptureRequest$Key captureRequest$Key, Object obj, bi0$c bi0_c) {
        this.a.W(k20.e0(captureRequest$Key), bi0_c, obj);
        return this;
    }
}

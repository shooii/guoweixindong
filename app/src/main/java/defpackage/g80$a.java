package defpackage;

import android.hardware.camera2.CaptureRequest$Key;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g80$a implements hd1 {
    public final g33 a = g33.h0();

    public static /* synthetic */ boolean c(g80$a g80_a, bi0 bi0Var, bi0$a bi0_a) {
        g80_a.a().W(bi0_a, bi0Var.f(bi0_a), bi0Var.d(bi0_a));
        return true;
    }

    public static g80$a e(bi0 bi0Var) {
        g80$a g80_a = new g80$a();
        bi0Var.h("camera2.captureRequest.option.", new f80(g80_a, bi0Var));
        return g80_a;
    }

    @Override // defpackage.hd1
    public d33 a() {
        return this.a;
    }

    public g80 d() {
        return new g80(ln3.g0(this.a));
    }

    public g80$a f(CaptureRequest$Key captureRequest$Key, Object obj) {
        this.a.I(k20.e0(captureRequest$Key), obj);
        return this;
    }
}

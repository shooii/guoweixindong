package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class k62 implements j75, y62, yc2 {
    public static final bi0$a P;
    public static final bi0$a Q;
    public static final bi0$a R;
    public static final bi0$a S;
    public static final bi0$a T;
    public static final bi0$a U;
    public static final bi0$a V;
    public static final bi0$a W;
    public static final bi0$a X;
    public static final bi0$a Y;
    public static final bi0$a Z;
    public static final bi0$a a0;
    public static final bi0$a b0;
    public final ln3 O;

    static {
        Class cls = Integer.TYPE;
        P = bi0$a.a("camerax.core.imageCapture.captureMode", cls);
        Q = bi0$a.a("camerax.core.imageCapture.flashMode", cls);
        R = bi0$a.a("camerax.core.imageCapture.captureBundle", j70.class);
        S = bi0$a.a("camerax.core.imageCapture.bufferFormat", Integer.class);
        T = bi0$a.a("camerax.core.imageCapture.outputFormat", Integer.class);
        U = bi0$a.a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        V = bi0$a.a("camerax.core.imageCapture.imageReaderProxyProvider", o72.class);
        W = bi0$a.a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        X = bi0$a.a("camerax.core.imageCapture.flashType", cls);
        Y = bi0$a.a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        Z = bi0$a.a("camerax.core.imageCapture.screenFlash", i62$i.class);
        a0 = bi0$a.a("camerax.core.useCase.postviewResolutionSelector", n64.class);
        b0 = bi0$a.a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public k62(ln3 ln3Var) {
        this.O = ln3Var;
    }

    public j70 e0(j70 j70Var) {
        return (j70) b(R, j70Var);
    }

    public int f0() {
        return ((Integer) d(P)).intValue();
    }

    public int g0(int i) {
        return ((Integer) b(Q, Integer.valueOf(i))).intValue();
    }

    public int h0(int i) {
        return ((Integer) b(X, Integer.valueOf(i))).intValue();
    }

    public o72 i0() {
        ch5.a(b(V, null));
        return null;
    }

    public Executor j0(Executor executor) {
        return (Executor) b(yc2.w, executor);
    }

    public int k0() {
        return ((Integer) d(Y)).intValue();
    }

    public i62$i l0() {
        return (i62$i) b(Z, null);
    }

    @Override // defpackage.p34
    public bi0 m() {
        return this.O;
    }

    public boolean m0() {
        return e(P);
    }

    @Override // defpackage.w62
    public int o() {
        return ((Integer) d(w62.j)).intValue();
    }
}

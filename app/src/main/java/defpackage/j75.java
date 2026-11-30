package defpackage;

import android.util.Range;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface j75 extends gw4, w62 {
    public static final bi0$a D;
    public static final bi0$a E;
    public static final bi0$a F;
    public static final bi0$a G;
    public static final bi0$a H;
    public static final bi0$a I;
    public static final bi0$a J;
    public static final bi0$a K;
    public static final bi0$a L;
    public static final bi0$a M;
    public static final bi0$a N;
    public static final bi0$a z = bi0$a.a("camerax.core.useCase.defaultSessionConfig", mf4.class);
    public static final bi0$a A = bi0$a.a("camerax.core.useCase.defaultCaptureConfig", o70.class);
    public static final bi0$a B = bi0$a.a("camerax.core.useCase.sessionConfigUnpacker", mf4$e.class);
    public static final bi0$a C = bi0$a.a("camerax.core.useCase.captureConfigUnpacker", o70$b.class);

    static {
        Class cls = Integer.TYPE;
        D = bi0$a.a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        E = bi0$a.a("camerax.core.useCase.sessionType", cls);
        F = bi0$a.a("camerax.core.useCase.targetFrameRate", Range.class);
        G = bi0$a.a("camerax.core.useCase.isStrictFrameRateRequired", Boolean.class);
        Class cls2 = Boolean.TYPE;
        H = bi0$a.a("camerax.core.useCase.zslDisabled", cls2);
        I = bi0$a.a("camerax.core.useCase.highResolutionDisabled", cls2);
        J = bi0$a.a("camerax.core.useCase.captureType", k75$b.class);
        K = bi0$a.a("camerax.core.useCase.previewStabilizationMode", cls);
        L = bi0$a.a("camerax.core.useCase.videoStabilizationMode", cls);
        M = bi0$a.a("camerax.core.useCase.takePictureManagerProvider", sv4$b.class);
        N = bi0$a.a("camerax.core.useCase.streamUseCase", rn4.class);
    }

    default mf4 A(mf4 mf4Var) {
        return (mf4) b(z, mf4Var);
    }

    default int B() {
        return ((Integer) b(K, 0)).intValue();
    }

    default boolean C() {
        Boolean bool = (Boolean) b(G, Boolean.FALSE);
        Objects.requireNonNull(bool);
        return bool.booleanValue();
    }

    default o70 F(o70 o70Var) {
        return (o70) b(A, o70Var);
    }

    default o70$b G(o70$b o70_b) {
        return (o70$b) b(C, o70_b);
    }

    default mf4 M() {
        return (mf4) d(z);
    }

    default boolean N(boolean z2) {
        return ((Boolean) b(H, Boolean.valueOf(z2))).booleanValue();
    }

    default rn4 R() {
        rn4 rn4Var = (rn4) b(N, rn4.DEFAULT);
        Objects.requireNonNull(rn4Var);
        return rn4Var;
    }

    default k75$b S() {
        return (k75$b) d(J);
    }

    default mf4$e Y(mf4$e mf4_e) {
        return (mf4$e) b(B, mf4_e);
    }

    default boolean a0(boolean z2) {
        return ((Boolean) b(I, Boolean.valueOf(z2))).booleanValue();
    }

    default boolean b0() {
        return e(F);
    }

    default int n(int i) {
        return ((Integer) b(E, Integer.valueOf(i))).intValue();
    }

    default sv4$b p() {
        sv4$b sv4_b = (sv4$b) b(M, new j75$a(this));
        Objects.requireNonNull(sv4_b);
        return sv4_b;
    }

    default int v() {
        return ((Integer) b(L, 0)).intValue();
    }

    default Range w(Range range) {
        return (Range) b(F, range);
    }

    default int y(int i) {
        return ((Integer) b(D, Integer.valueOf(i))).intValue();
    }
}

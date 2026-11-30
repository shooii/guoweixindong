package defpackage;

import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a70 implements gw4 {
    public static final bi0$a P = bi0$a.a("camerax.core.appConfig.cameraFactoryProvider", r40$a.class);
    public static final bi0$a Q = bi0$a.a("camerax.core.appConfig.deviceSurfaceManagerProvider", m40$a.class);
    public static final bi0$a R = bi0$a.a("camerax.core.appConfig.useCaseConfigFactoryProvider", k75$c.class);
    public static final bi0$a S = bi0$a.a("camerax.core.appConfig.cameraExecutor", Executor.class);
    public static final bi0$a T = bi0$a.a("camerax.core.appConfig.schedulerHandler", Handler.class);
    public static final bi0$a U;
    public static final bi0$a V;
    public static final bi0$a W;
    public static final bi0$a X;
    public static final bi0$a Y;
    public static final bi0$a Z;
    public static final bi0$a a0;
    public final ln3 O;

    static {
        Class cls = Integer.TYPE;
        U = bi0$a.a("camerax.core.appConfig.minimumLoggingLevel", cls);
        V = bi0$a.a("camerax.core.appConfig.availableCamerasLimiter", b60.class);
        W = bi0$a.a("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE);
        X = bi0$a.a("camerax.core.appConfig.cameraProviderInitRetryPolicy", d84.class);
        Y = bi0$a.a("camerax.core.appConfig.quirksSettings", uz3.class);
        Z = bi0$a.a("camerax.core.appConfig.configImplType", cls);
        a0 = bi0$a.a("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE);
    }

    public a70(ln3 ln3Var) {
        this.O = ln3Var;
    }

    public b60 e0(b60 b60Var) {
        return (b60) this.O.b(V, b60Var);
    }

    public Executor f0(Executor executor) {
        return (Executor) this.O.b(S, executor);
    }

    public r40$a g0(r40$a r40_a) {
        return (r40$a) this.O.b(P, r40_a);
    }

    public long h0() {
        return ((Long) this.O.b(W, -1L)).longValue();
    }

    public d84 i0() {
        d84 d84Var = (d84) this.O.b(X, d84.b);
        Objects.requireNonNull(d84Var);
        return d84Var;
    }

    public int j0() {
        return ((Integer) this.O.b(Z, -1)).intValue();
    }

    public m40$a k0(m40$a m40_a) {
        return (m40$a) this.O.b(Q, m40_a);
    }

    public uz3 l0() {
        return (uz3) this.O.b(Y, null);
    }

    @Override // defpackage.p34
    public bi0 m() {
        return this.O;
    }

    public Handler m0(Handler handler) {
        return (Handler) this.O.b(T, handler);
    }

    public k75$c n0(k75$c k75_c) {
        return (k75$c) this.O.b(R, k75_c);
    }

    public boolean o0() {
        return ((Boolean) this.O.b(a0, Boolean.TRUE)).booleanValue();
    }
}

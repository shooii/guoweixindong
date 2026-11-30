package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ca4 {
    public static volatile vv1 a;
    public static volatile vv1 b;
    public static volatile vv1 c;
    public static volatile vv1 d;
    public static volatile vv1 e;
    public static volatile vv1 f;
    public static volatile vv1 g;

    public static Object a(vv1 vv1Var, Object obj) {
        try {
            return vv1Var.apply(obj);
        } catch (Throwable th) {
            throw ba1.a(th);
        }
    }

    public static zc4 b(vv1 vv1Var, nr4 nr4Var) {
        Object objA = a(vv1Var, nr4Var);
        Objects.requireNonNull(objA, "Scheduler Supplier result can't be null");
        return (zc4) objA;
    }

    public static zc4 c(nr4 nr4Var) {
        try {
            Object obj = nr4Var.get();
            Objects.requireNonNull(obj, "Scheduler Supplier result can't be null");
            return (zc4) obj;
        } catch (Throwable th) {
            throw ba1.a(th);
        }
    }

    public static zc4 d(Executor executor, boolean z, boolean z2) {
        return new ia1(executor, z, z2);
    }

    public static zc4 e(ThreadFactory threadFactory) {
        Objects.requireNonNull(threadFactory, "threadFactory is null");
        return new ui4(threadFactory);
    }

    public static zc4 f(nr4 nr4Var) {
        Objects.requireNonNull(nr4Var, "Scheduler Supplier can't be null");
        vv1 vv1Var = a;
        return vv1Var == null ? c(nr4Var) : b(vv1Var, nr4Var);
    }

    public static zc4 g(nr4 nr4Var) {
        Objects.requireNonNull(nr4Var, "Scheduler Supplier can't be null");
        vv1 vv1Var = c;
        return vv1Var == null ? c(nr4Var) : b(vv1Var, nr4Var);
    }

    public static zc4 h(nr4 nr4Var) {
        Objects.requireNonNull(nr4Var, "Scheduler Supplier can't be null");
        vv1 vv1Var = d;
        return vv1Var == null ? c(nr4Var) : b(vv1Var, nr4Var);
    }

    public static zc4 i(nr4 nr4Var) {
        Objects.requireNonNull(nr4Var, "Scheduler Supplier can't be null");
        vv1 vv1Var = b;
        return vv1Var == null ? c(nr4Var) : b(vv1Var, nr4Var);
    }

    public static ei0 j(ei0 ei0Var) {
        vv1 vv1Var = g;
        return vv1Var != null ? (ei0) a(vv1Var, ei0Var) : ei0Var;
    }

    public static hi3 k(hi3 hi3Var) {
        vv1 vv1Var = f;
        return vv1Var != null ? (hi3) a(vv1Var, hi3Var) : hi3Var;
    }

    public static zc4 l(zc4 zc4Var) {
        vv1 vv1Var = e;
        return vv1Var == null ? zc4Var : (zc4) a(vv1Var, zc4Var);
    }
}

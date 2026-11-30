package defpackage;

import java.lang.reflect.Type;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ma implements w63 {
    public static final long f = wq1.a("left");
    public static final long g = wq1.a("right");
    public final Class b;
    public final Type c;
    public final Type d;
    public final BiFunction e;

    public ma(Class cls, Type type, Type type2) {
        this.b = cls;
        this.c = type;
        this.d = type2;
        try {
            this.e = ri2.b(cls.getMethod("of", Object.class, Object.class));
        } catch (NoSuchMethodException e) {
            od2.a("Pair.of method not found", e);
            throw null;
        }
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object objR1;
        Object objR2;
        if (xf2Var.Z0()) {
            return null;
        }
        if (xf2Var.S0((byte) -110)) {
            long jG2 = xf2Var.G2();
            if (jG2 != 4645080105124911238L && jG2 != -2802985644706367574L && jG2 != 8310287657375596772L) {
                le2.a("not support inputType : ", xf2Var.m0());
                return null;
            }
        }
        if (xf2Var.c1()) {
            objR1 = null;
            objR2 = null;
            for (int i = 0; i < 100 && !xf2Var.b1(); i++) {
                if (xf2Var.F0()) {
                    long jK1 = xf2Var.K1();
                    if (jK1 == f) {
                        objR1 = xf2Var.r1(this.c);
                    } else if (jK1 == g) {
                        objR2 = xf2Var.r1(this.d);
                    } else if (i == 0) {
                        objR1 = xf2Var.c0();
                        objR2 = xf2Var.r1(this.d);
                    } else {
                        xf2Var.P2();
                    }
                } else {
                    if (i != 0) {
                        he2.a(xf2Var.s0("not support input"));
                        return null;
                    }
                    objR1 = xf2Var.r1(this.c);
                    objR2 = xf2Var.r1(this.d);
                }
            }
        } else {
            if (!xf2Var.t0()) {
                he2.a(xf2Var.s0("not support input"));
                return null;
            }
            if (xf2Var.Q2() != 2) {
                he2.a(xf2Var.s0("not support input"));
                return null;
            }
            objR1 = xf2Var.r1(this.c);
            objR2 = xf2Var.r1(this.d);
        }
        return this.e.apply(objR1, objR2);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object objR1;
        Object objR2;
        if (xf2Var.Z0()) {
            return null;
        }
        if (xf2Var.c1()) {
            objR1 = null;
            objR2 = null;
            for (int i = 0; i < 100 && !xf2Var.b1(); i++) {
                if (xf2Var.F0()) {
                    long jK1 = xf2Var.K1();
                    if (jK1 == f) {
                        objR1 = xf2Var.r1(this.c);
                    } else if (jK1 == g) {
                        objR2 = xf2Var.r1(this.d);
                    } else if (i == 0) {
                        objR1 = xf2Var.c0();
                        xf2Var.T0(':');
                        objR2 = xf2Var.r1(this.d);
                    } else {
                        xf2Var.P2();
                    }
                } else {
                    if (i != 0) {
                        he2.a(xf2Var.s0("not support input"));
                        return null;
                    }
                    objR1 = xf2Var.r1(this.c);
                    xf2Var.T0(':');
                    objR2 = xf2Var.r1(this.d);
                }
            }
        } else {
            if (!xf2Var.P0()) {
                he2.a(xf2Var.s0("not support input"));
                return null;
            }
            objR1 = xf2Var.r1(this.c);
            objR2 = xf2Var.r1(this.d);
            if (!xf2Var.O0()) {
                he2.a(xf2Var.s0("not support input"));
                return null;
            }
        }
        return this.e.apply(objR1, objR2);
    }
}

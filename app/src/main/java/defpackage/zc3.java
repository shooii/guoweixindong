package defpackage;

import java.lang.reflect.Type;
import java.util.function.IntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zc3 implements w63 {
    public final long b;
    public final IntFunction c;
    public final eg2 d;

    public zc3(Class cls, long j, eg2 eg2Var, IntFunction intFunction) {
        this.b = j;
        this.d = eg2Var;
        this.c = intFunction;
    }

    public static zc3 a(Class cls, long j, eg2 eg2Var, IntFunction intFunction) {
        return new zc3(cls, j, eg2Var, intFunction);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return readObject(xf2Var, type, obj, j);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        if (xf2Var.a1()) {
            return null;
        }
        int iT1 = xf2Var.T1();
        eg2 eg2Var = this.d;
        if (eg2Var != null) {
            eg2Var.u(iT1);
        }
        try {
            return this.c.apply(iT1);
        } catch (Exception e) {
            od2.a(xf2Var.s0("create object error"), e);
            return null;
        }
    }
}

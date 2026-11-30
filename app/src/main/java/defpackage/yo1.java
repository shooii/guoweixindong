package defpackage;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.OffsetDateTime;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yo1 extends uo1 {
    public final Function H;

    public yo1(String str, int i, long j, String str2, String str3, Type type, Class cls, Method method, Function function) {
        super(str, i, j, str2, str3, type, cls, null, method);
        this.H = function;
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return this.H.apply(obj);
    }

    @Override // defpackage.uo1, defpackage.ro1, defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        OffsetDateTime offsetDateTime = (OffsetDateTime) this.H.apply(obj);
        if (offsetDateTime == null) {
            if (((this.d | ig2Var.T()) & ig2$b.WriteNulls.mask) == 0) {
                return false;
            }
            u(ig2Var);
            ig2Var.G1();
            return true;
        }
        u(ig2Var);
        if (this.F == null) {
            this.F = d(ig2Var, OffsetDateTime.class);
        }
        if (this.F != jh3.p) {
            this.F.write(ig2Var, offsetDateTime, this.a, this.E, this.d);
        } else {
            ig2Var.I1(offsetDateTime);
        }
        return true;
    }
}

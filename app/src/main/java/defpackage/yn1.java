package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class yn1 extends gm1 {
    public final boolean y;

    public yn1(String str, int i, long j, String str2, String str3, Class cls, Field field, Method method) {
        super(str, i, j, str2, str3, cls, cls, field, method);
        this.y = (ig2$b.BrowserCompatible.mask & j) != 0;
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        try {
            Long l = (Long) a(obj);
            if (l != null) {
                y(ig2Var, l.longValue());
                return true;
            }
            if (((this.d | ig2Var.T()) & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullNumberAsZero.mask)) == 0) {
                return false;
            }
            u(ig2Var);
            ig2Var.H1();
            return true;
        } catch (RuntimeException e) {
            if (ig2Var.c0()) {
                return false;
            }
            throw e;
        }
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        Long l = (Long) a(obj);
        if (l == null) {
            ig2Var.G1();
        } else {
            ig2Var.r1(l);
        }
    }

    public final void y(ig2 ig2Var, long j) {
        boolean z = false;
        boolean z2 = ((ig2Var.T() | this.d) & (ig2$b.WriteNonStringValueAsString.mask | ig2$b.WriteLongAsString.mask)) != 0;
        u(ig2Var);
        if (!z2) {
            if (this.y && !ig2Var.d && (j > 9007199254740991L || j < -9007199254740991L)) {
                z = true;
            }
            z2 = z;
        }
        if (z2) {
            ig2Var.S1(Long.toString(j));
        } else {
            ig2Var.q1(j);
        }
    }
}

package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jo1 extends io1 {
    public jo1(String str, Type type, int i, long j, String str2, String str3, Type type2, Class cls, Field field) {
        super(str, type, i, j, str2, str3, type2, cls, field, null);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        List list = (List) a(obj);
        ig2$a ig2_a = ig2Var.a;
        if (list == null) {
            if (((this.d | ig2_a.i()) & (ig2$b.WriteNulls.mask | ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask)) == 0) {
                return false;
            }
            u(ig2Var);
            ig2Var.K0();
            return true;
        }
        String strZ0 = ig2Var.z0(this, list);
        if (strZ0 != null) {
            u(ig2Var);
            ig2Var.P1(strZ0);
            ig2Var.w0(list);
            return true;
        }
        if (this.y == String.class) {
            B(ig2Var, true, list);
        } else {
            z(ig2Var, list);
        }
        ig2Var.w0(list);
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        String strA0;
        List list = (List) a(obj);
        if (list == null) {
            ig2Var.G1();
            return;
        }
        boolean zD0 = ig2Var.d0();
        if (zD0 && (strA0 = ig2Var.A0(this.a, list)) != null) {
            ig2Var.P1(strA0);
            ig2Var.w0(list);
        } else {
            C(ig2Var, list);
            if (zD0) {
                ig2Var.w0(list);
            }
        }
    }
}

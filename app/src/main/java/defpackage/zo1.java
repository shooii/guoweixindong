package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zo1 extends gm1 {
    public zo1(String str, int i, long j, String str2, String str3, Field field) {
        super(str, i, j, str2, str3, String.class, String.class, field, null);
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        String strTrim = (String) a(obj);
        if (strTrim == null) {
            long jT = this.d | ig2Var.T();
            long j = ig2$b.WriteNulls.mask;
            long j2 = ig2$b.NullAsDefaultValue.mask;
            long j3 = ig2$b.WriteNullStringAsEmpty.mask;
            if (((j | j2 | j3) & jT) == 0 || (ig2$b.NotWriteDefaultValue.mask & jT) != 0) {
                return false;
            }
            if ((jT & (j2 | j3)) != 0) {
                u(ig2Var);
                ig2Var.S1("");
                return true;
            }
        }
        if (this.t && strTrim != null) {
            strTrim = strTrim.trim();
        }
        u(ig2Var);
        if (this.s && ig2Var.d) {
            ig2Var.Y1(strTrim);
        } else if (this.u) {
            ig2Var.L1(strTrim);
        } else {
            ig2Var.S1(strTrim);
        }
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        String strTrim = (String) a(obj);
        if (strTrim == null) {
            ig2Var.G1();
            return;
        }
        if (this.t) {
            strTrim = strTrim.trim();
        }
        if (this.u) {
            ig2Var.L1(strTrim);
        } else {
            ig2Var.S1(strTrim);
        }
    }
}

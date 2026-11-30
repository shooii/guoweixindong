package defpackage;

import java.lang.reflect.Field;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class jn1 extends gm1 {
    public jn1(String str, int i, long j, String str2, String str3, Field field) {
        super(str, i, j, str2, str3, Float.class, Float.class, field, null);
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        if (obj == null) {
            le2.a("field.get error, ", this.a);
            return null;
        }
        try {
            return (this.k == -1 || this.c.isPrimitive()) ? this.i.get(obj) : md2.a.getObject(obj, this.k);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            fm1.a("field.get error, ", this.a, e);
            return null;
        }
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        Float f = (Float) a(obj);
        if (f == null) {
            long jU = ig2Var.U(this.d);
            if ((ig2$b.WriteNulls.mask & jU) == 0 || (jU & ig2$b.NotWriteDefaultValue.mask) != 0) {
                return false;
            }
            u(ig2Var);
            ig2Var.H1();
            return true;
        }
        u(ig2Var);
        float fFloatValue = f.floatValue();
        DecimalFormat decimalFormat = this.g;
        if (decimalFormat != null) {
            ig2Var.g1(fFloatValue, decimalFormat);
        } else {
            ig2Var.f1(fFloatValue);
        }
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        Float f = (Float) a(obj);
        if (f == null) {
            ig2Var.H1();
            return;
        }
        float fFloatValue = f.floatValue();
        DecimalFormat decimalFormat = this.g;
        if (decimalFormat != null) {
            ig2Var.g1(fFloatValue, decimalFormat);
        } else {
            ig2Var.f1(fFloatValue);
        }
    }
}

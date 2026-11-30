package defpackage;

import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lg3 extends xh3 {
    public static final lg3 c = new lg3(null);
    public final DecimalFormat b;

    public lg3(DecimalFormat decimalFormat) {
        this.b = decimalFormat;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        DecimalFormat decimalFormat = this.b;
        if (decimalFormat != null) {
            ig2Var.L1(decimalFormat.format(obj));
            return;
        }
        ig2Var.f1(((Float) obj).floatValue());
        long jU = ig2Var.U(j);
        if ((ig2$b.WriteClassName.mask & jU) == 0 || (ig2$b.WriteNonStringKeyAsString.mask & jU) != 0 || (jU & ig2$b.NotWriteNumberClassName.mask) != 0 || type == Float.class || type == Float.TYPE) {
            return;
        }
        ig2Var.K1('F');
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
        } else {
            ig2Var.f1(((Float) obj).floatValue());
        }
    }
}

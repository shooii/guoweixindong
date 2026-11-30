package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tg3 extends xh3 {
    public static final tg3 c = new tg3(null);
    public final Class b;

    public tg3(Class cls) {
        this.b = cls;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.H1();
            return;
        }
        long jLongValue = ((Number) obj).longValue();
        ig2Var.q1(jLongValue);
        if (jLongValue < -2147483648L || jLongValue > 2147483647L) {
            return;
        }
        ig2$b ig2_b = ig2$b.WriteClassName;
        if ((ig2_b.mask & j) != 0) {
            long jT = ig2Var.T();
            if ((ig2_b.mask & jT) == 0 && (jT & (ig2$b.WriteNonStringValueAsString.mask | ig2$b.WriteLongAsString.mask)) == 0) {
                ig2Var.K1('L');
            }
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.H1();
        } else {
            ig2Var.q1(((Long) obj).longValue());
        }
    }
}

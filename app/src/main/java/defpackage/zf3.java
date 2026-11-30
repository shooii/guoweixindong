package defpackage;

import java.lang.reflect.Type;
import java.util.function.BiFunction;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zf3 extends xh3 {
    public final ToIntFunction b;
    public final BiFunction c;

    public zf3(ToIntFunction toIntFunction, BiFunction biFunction) {
        this.b = toIntFunction;
        this.c = biFunction;
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        int iApplyAsInt = this.b.applyAsInt(obj);
        ig2Var.C0();
        for (int i = 0; i < iApplyAsInt; i++) {
            boolean zBooleanValue = ((Boolean) this.c.apply(obj, Integer.valueOf(i))).booleanValue();
            if (i != 0) {
                ig2Var.T0();
            }
            ig2Var.O0(zBooleanValue);
        }
        ig2Var.e();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        if (ig2Var.n0(obj, type, j)) {
            ig2Var.b2(yf3.d, yf3.e);
        }
        int iApplyAsInt = this.b.applyAsInt(obj);
        ig2Var.D0(iApplyAsInt);
        for (int i = 0; i < iApplyAsInt; i++) {
            ig2Var.O0(((Boolean) this.c.apply(obj, Integer.valueOf(i))).booleanValue());
        }
    }
}

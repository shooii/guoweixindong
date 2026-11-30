package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qh3 extends xh3 {
    public static final byte[] b = wd2.b("[String");
    public static final long c = wq1.a("[String");
    public static final qh3 d = new qh3();

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.K0();
        } else {
            ig2Var.W1((String[]) obj);
        }
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.K0();
            return;
        }
        if (ig2Var.n0(obj, type, j)) {
            ig2Var.b2(b, c);
        }
        String[] strArr = (String[]) obj;
        ig2Var.D0(strArr.length);
        for (String str : strArr) {
            if (str != null) {
                ig2Var.S1(str);
            } else if (ig2Var.a0(ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullStringAsEmpty.mask)) {
                ig2Var.S1("");
            } else {
                ig2Var.G1();
            }
        }
    }
}

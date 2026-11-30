package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ug3 extends xh3 {
    public static final ug3 b = new ug3();
    public static final byte[] c = wd2.b("[Long");
    public static final long d = wq1.a("[Long");

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            if (!ig2Var.a0(ig2$b.NullAsDefaultValue.mask | ig2$b.WriteNullListAsEmpty.mask)) {
                ig2Var.G1();
                return;
            } else {
                ig2Var.C0();
                ig2Var.e();
                return;
            }
        }
        Long[] lArr = (Long[]) obj;
        ig2Var.C0();
        for (int i = 0; i < lArr.length; i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            Long l = lArr[i];
            if (l == null) {
                ig2Var.G1();
            } else {
                ig2Var.r1(l);
            }
        }
        ig2Var.e();
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        if (ig2Var.m0(obj, type)) {
            ig2Var.b2(c, d);
        }
        Long[] lArr = (Long[]) obj;
        ig2Var.D0(lArr.length);
        for (Long l : lArr) {
            if (l == null) {
                ig2Var.G1();
            } else {
                ig2Var.r1(l);
            }
        }
    }
}

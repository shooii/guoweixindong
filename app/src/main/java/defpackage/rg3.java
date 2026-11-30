package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rg3 extends xh3 {
    public static final rg3 b = new rg3();
    public static final byte[] c = wd2.b("[Integer");
    public static final long d = wq1.a("[Integer");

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
        Integer[] numArr = (Integer[]) obj;
        ig2Var.C0();
        for (int i = 0; i < numArr.length; i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            Integer num = numArr[i];
            if (num == null) {
                ig2Var.G1();
            } else {
                ig2Var.o1(num);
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
        Integer[] numArr = (Integer[]) obj;
        ig2Var.D0(numArr.length);
        for (Integer num : numArr) {
            if (num == null) {
                ig2Var.G1();
            } else {
                ig2Var.o1(num);
            }
        }
    }
}

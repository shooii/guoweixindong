package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xg3 extends xh3 {
    public static final xg3 b = new xg3();
    public static final byte[] c = wd2.b("[Byte");
    public static final long d = wq1.a("[Byte");

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.G1();
            return;
        }
        Byte[] bArr = (Byte[]) obj;
        ig2Var.C0();
        for (int i = 0; i < bArr.length; i++) {
            if (i != 0) {
                ig2Var.T0();
            }
            Byte b2 = bArr[i];
            if (b2 == null) {
                ig2Var.G1();
            } else {
                ig2Var.m1(b2.byteValue());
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
        Byte[] bArr = (Byte[]) obj;
        ig2Var.D0(bArr.length);
        for (Byte b2 : bArr) {
            if (b2 == null) {
                ig2Var.G1();
            } else {
                ig2Var.m1(b2.byteValue());
            }
        }
    }
}

package defpackage;

import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class og3 extends xh3 {
    public static final og3 b = new og3();

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.H1();
            return;
        }
        ig2Var.m1(((Short) obj).shortValue());
        long jU = ig2Var.U(j);
        if ((ig2$b.WriteClassName.mask & jU) == 0 || (ig2$b.WriteNonStringKeyAsString.mask & jU) != 0 || (jU & ig2$b.NotWriteNumberClassName.mask) != 0 || type == Short.class || type == Short.TYPE) {
            return;
        }
        ig2Var.K1('S');
    }

    @Override // defpackage.be3
    public void writeJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            ig2Var.H1();
        } else {
            ig2Var.l1(((Short) obj).shortValue());
        }
    }
}

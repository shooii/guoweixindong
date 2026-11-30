package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sl4 extends xh4 {
    public final op3 a = new op3();
    public final np3 b = new np3();
    public pz4 c;

    @Override // defpackage.xh4
    public wx2 b(ey2 ey2Var, ByteBuffer byteBuffer) {
        wx2$a ul4Var;
        pz4 pz4Var = this.c;
        if (pz4Var == null || ey2Var.j != pz4Var.f()) {
            pz4 pz4Var2 = new pz4(ey2Var.f);
            this.c = pz4Var2;
            pz4Var2.a(ey2Var.f - ey2Var.j);
        }
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        this.a.d0(bArrArray, iLimit);
        this.b.o(bArrArray, iLimit);
        this.b.r(39);
        long jH = (((long) this.b.h(1)) << 32) | ((long) this.b.h(32));
        this.b.r(20);
        int iH = this.b.h(12);
        int iH2 = this.b.h(8);
        this.a.g0(14);
        if (iH2 == 0) {
            ul4Var = new ul4();
        } else if (iH2 == 255) {
            ul4Var = rx3.d(this.a, iH, jH);
        } else if (iH2 == 4) {
            ul4Var = vl4.d(this.a);
        } else if (iH2 != 5) {
            ul4Var = iH2 != 6 ? null : gz4.d(this.a, jH, this.c);
        } else {
            ul4Var = tl4.d(this.a, jH, this.c);
        }
        return ul4Var == null ? new wx2(new wx2$a[0]) : new wx2(ul4Var);
    }
}

package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kn0 implements q34 {
    public static final z74[] b = new z74[0];
    public final ap0 a = new ap0();

    public static mq c(mq mqVar) throws f53 {
        int[] iArrI = mqVar.i();
        int[] iArrE = mqVar.e();
        if (iArrI == null || iArrE == null) {
            throw f53.getNotFoundInstance();
        }
        int iD = d(iArrI, mqVar);
        int i = iArrI[1];
        int i2 = iArrE[1];
        int i3 = iArrI[0];
        int i4 = ((iArrE[0] - i3) + 1) / iD;
        int i5 = ((i2 - i) + 1) / iD;
        if (i4 <= 0 || i5 <= 0) {
            throw f53.getNotFoundInstance();
        }
        int i6 = iD / 2;
        int i7 = i + i6;
        int i8 = i3 + i6;
        mq mqVar2 = new mq(i4, i5);
        for (int i9 = 0; i9 < i5; i9++) {
            int i10 = (i9 * iD) + i7;
            for (int i11 = 0; i11 < i4; i11++) {
                if (mqVar.d((i11 * iD) + i8, i10)) {
                    mqVar2.l(i11, i9);
                }
            }
        }
        return mqVar2;
    }

    public static int d(int[] iArr, mq mqVar) throws f53 {
        int iJ = mqVar.j();
        int i = iArr[0];
        int i2 = iArr[1];
        while (i < iJ && mqVar.d(i, i2)) {
            i++;
        }
        if (i == iJ) {
            throw f53.getNotFoundInstance();
        }
        int i3 = i - iArr[0];
        if (i3 != 0) {
            return i3;
        }
        throw f53.getNotFoundInstance();
    }

    @Override // defpackage.q34
    public w74 a(hq hqVar, Map map) throws f53, na0 {
        kp0 kp0VarB;
        z74[] z74VarArrB;
        if (map == null || !map.containsKey(oo0.PURE_BARCODE)) {
            ay0 ay0VarB = new xx0(hqVar.a()).b();
            kp0VarB = this.a.b(ay0VarB.a());
            z74VarArrB = ay0VarB.b();
        } else {
            kp0VarB = this.a.b(c(hqVar.a()));
            z74VarArrB = b;
        }
        w74 w74Var = new w74(kp0VarB.h(), kp0VarB.e(), z74VarArrB, an.DATA_MATRIX);
        List listA = kp0VarB.a();
        if (listA != null) {
            w74Var.h(y74.BYTE_SEGMENTS, listA);
        }
        String strB = kp0VarB.b();
        if (strB != null) {
            w74Var.h(y74.ERROR_CORRECTION_LEVEL, strB);
        }
        return w74Var;
    }

    @Override // defpackage.q34
    public w74 b(hq hqVar) {
        return a(hqVar, null);
    }

    @Override // defpackage.q34
    public void reset() {
    }
}

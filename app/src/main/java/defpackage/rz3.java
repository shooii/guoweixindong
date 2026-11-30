package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class rz3 implements q34 {
    public static final z74[] b = new z74[0];
    public final cp0 a = new cp0();

    private static mq c(mq mqVar) throws f53 {
        int[] iArrI = mqVar.i();
        int[] iArrE = mqVar.e();
        if (iArrI == null || iArrE == null) {
            throw f53.getNotFoundInstance();
        }
        float fD = d(iArrI, mqVar);
        int i = iArrI[1];
        int i2 = iArrE[1];
        int i3 = iArrI[0];
        int i4 = iArrE[0];
        if (i3 >= i4 || i >= i2) {
            throw f53.getNotFoundInstance();
        }
        int i5 = i2 - i;
        if (i5 != i4 - i3 && (i4 = i3 + i5) >= mqVar.j()) {
            throw f53.getNotFoundInstance();
        }
        int iRound = Math.round(((i4 - i3) + 1) / fD);
        int iRound2 = Math.round((i5 + 1) / fD);
        if (iRound <= 0 || iRound2 <= 0) {
            throw f53.getNotFoundInstance();
        }
        if (iRound2 != iRound) {
            throw f53.getNotFoundInstance();
        }
        int i6 = (int) (fD / 2.0f);
        int i7 = i + i6;
        int i8 = i3 + i6;
        int i9 = (((int) ((iRound - 1) * fD)) + i8) - i4;
        if (i9 > 0) {
            if (i9 > i6) {
                throw f53.getNotFoundInstance();
            }
            i8 -= i9;
        }
        int i10 = (((int) ((iRound2 - 1) * fD)) + i7) - i2;
        if (i10 > 0) {
            if (i10 > i6) {
                throw f53.getNotFoundInstance();
            }
            i7 -= i10;
        }
        mq mqVar2 = new mq(iRound, iRound2);
        for (int i11 = 0; i11 < iRound2; i11++) {
            int i12 = ((int) (i11 * fD)) + i7;
            for (int i13 = 0; i13 < iRound; i13++) {
                if (mqVar.d(((int) (i13 * fD)) + i8, i12)) {
                    mqVar2.l(i13, i11);
                }
            }
        }
        return mqVar2;
    }

    public static float d(int[] iArr, mq mqVar) throws f53 {
        int iG = mqVar.g();
        int iJ = mqVar.j();
        int i = iArr[0];
        boolean z = true;
        int i2 = iArr[1];
        int i3 = 0;
        while (i < iJ && i2 < iG) {
            if (z != mqVar.d(i, i2)) {
                i3++;
                if (i3 == 5) {
                    break;
                }
                z = !z;
            }
            i++;
            i2++;
        }
        if (i == iJ || i2 == iG) {
            throw f53.getNotFoundInstance();
        }
        return (i - iArr[0]) / 7.0f;
    }

    @Override // defpackage.q34
    public final w74 a(hq hqVar, Map map) throws f53 {
        kp0 kp0VarB;
        z74[] z74VarArrB;
        if (map == null || !map.containsKey(oo0.PURE_BARCODE)) {
            ay0 ay0VarE = new zx0(hqVar.a()).e(map);
            kp0VarB = this.a.b(ay0VarE.a(), map);
            z74VarArrB = ay0VarE.b();
        } else {
            kp0VarB = this.a.b(c(hqVar.a()), map);
            z74VarArrB = b;
        }
        if (kp0VarB.d() instanceof qz3) {
            ((qz3) kp0VarB.d()).a(z74VarArrB);
        }
        w74 w74Var = new w74(kp0VarB.h(), kp0VarB.e(), z74VarArrB, an.QR_CODE);
        List listA = kp0VarB.a();
        if (listA != null) {
            w74Var.h(y74.BYTE_SEGMENTS, listA);
        }
        String strB = kp0VarB.b();
        if (strB != null) {
            w74Var.h(y74.ERROR_CORRECTION_LEVEL, strB);
        }
        if (kp0VarB.i()) {
            w74Var.h(y74.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(kp0VarB.g()));
            w74Var.h(y74.STRUCTURED_APPEND_PARITY, Integer.valueOf(kp0VarB.f()));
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

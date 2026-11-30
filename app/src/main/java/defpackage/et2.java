package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class et2 implements q34 {
    public static final z74[] b = new z74[0];
    public final bp0 a = new bp0();

    private static mq c(mq mqVar) throws f53 {
        int[] iArrF = mqVar.f();
        if (iArrF == null) {
            throw f53.getNotFoundInstance();
        }
        int i = iArrF[0];
        int i2 = iArrF[1];
        int i3 = iArrF[2];
        int i4 = iArrF[3];
        mq mqVar2 = new mq(30, 33);
        for (int i5 = 0; i5 < 33; i5++) {
            int i6 = (((i5 * i4) + (i4 / 2)) / 33) + i2;
            for (int i7 = 0; i7 < 30; i7++) {
                if (mqVar.d(((((i7 * i3) + (i3 / 2)) + (((i5 & 1) * i3) / 2)) / 30) + i, i6)) {
                    mqVar2.l(i7, i5);
                }
            }
        }
        return mqVar2;
    }

    @Override // defpackage.q34
    public w74 a(hq hqVar, Map map) throws f53, na0, as1 {
        kp0 kp0VarB = this.a.b(c(hqVar.a()), map);
        w74 w74Var = new w74(kp0VarB.h(), kp0VarB.e(), b, an.MAXICODE);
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

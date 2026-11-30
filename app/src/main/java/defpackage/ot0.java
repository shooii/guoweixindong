package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ot0 extends uy1 {
    @Override // defpackage.uy1
    public mq c(mq mqVar, int i, int i2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, float f15, float f16) {
        return d(mqVar, i, i2, fs3.b(f, f2, f3, f4, f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, f15, f16));
    }

    @Override // defpackage.uy1
    public mq d(mq mqVar, int i, int i2, fs3 fs3Var) throws f53 {
        if (i <= 0 || i2 <= 0) {
            throw f53.getNotFoundInstance();
        }
        mq mqVar2 = new mq(i, i2);
        int i3 = i * 2;
        float[] fArr = new float[i3];
        for (int i4 = 0; i4 < i2; i4++) {
            float f = i4 + 0.5f;
            for (int i5 = 0; i5 < i3; i5 += 2) {
                fArr[i5] = (i5 / 2) + 0.5f;
                fArr[i5 + 1] = f;
            }
            fs3Var.f(fArr);
            uy1.a(mqVar, fArr);
            for (int i6 = 0; i6 < i3; i6 += 2) {
                try {
                    if (mqVar.d((int) fArr[i6], (int) fArr[i6 + 1])) {
                        mqVar2.l(i6 / 2, i4);
                    }
                } catch (ArrayIndexOutOfBoundsException unused) {
                    throw f53.getNotFoundInstance();
                }
            }
        }
        return mqVar2;
    }
}

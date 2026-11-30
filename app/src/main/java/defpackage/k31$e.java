package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k31$e extends k31 {
    @Override // defpackage.k31
    public k31$g a(int i, int i2, int i3, int i4) {
        return k31.i ? k31$g.QUALITY : k31$g.MEMORY;
    }

    @Override // defpackage.k31
    public float b(int i, int i2, int i3, int i4) {
        if (k31.i) {
            return Math.min(i3 / i, i4 / i2);
        }
        int iMax = Math.max(i2 / i4, i / i3);
        if (iMax == 0) {
            return 1.0f;
        }
        return 1.0f / Integer.highestOneBit(iMax);
    }
}

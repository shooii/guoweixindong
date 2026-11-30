package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k31$b extends k31 {
    @Override // defpackage.k31
    public k31$g a(int i, int i2, int i3, int i4) {
        return k31$g.MEMORY;
    }

    @Override // defpackage.k31
    public float b(int i, int i2, int i3, int i4) {
        int iCeil = (int) Math.ceil(Math.max(i2 / i4, i / i3));
        int iMax = Math.max(1, Integer.highestOneBit(iCeil));
        return 1.0f / (iMax << (iMax >= iCeil ? 0 : 1));
    }
}

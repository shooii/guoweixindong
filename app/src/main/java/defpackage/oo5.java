package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class oo5 {
    public static byte[] a(byte[] bArr) {
        return b(bArr, bArr.length);
    }

    public static byte[] b(byte[] bArr, int i) {
        oo5$b oo5_b = new oo5$b(new byte[(i * 3) / 4]);
        if (!oo5_b.a(bArr, i)) {
            xm5.a("bad base-64");
            return null;
        }
        int i2 = oo5_b.b;
        byte[] bArr2 = oo5_b.a;
        if (i2 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(bArr2, 0, bArr3, 0, i2);
        return bArr3;
    }
}

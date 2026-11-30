package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pg2 extends og2 {
    public pg2(ig2$a ig2_a) {
        super(ig2_a);
    }

    @Override // defpackage.og2, defpackage.ig2
    public void S1(String str) {
        if (str == null) {
            X1();
            return;
        }
        int iApplyAsInt = md2.y.applyAsInt(str);
        byte[] bArr = (byte[]) md2.z.apply(str);
        if (iApplyAsInt == 0) {
            h2(bArr);
        } else {
            i2(bArr);
        }
    }
}

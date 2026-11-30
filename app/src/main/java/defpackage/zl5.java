package defpackage;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zl5 extends am5 {
    public zl5(am5 am5Var) {
        super(am5Var);
    }

    @Override // defpackage.am5
    public final byte[] b(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(new SimpleDateFormat("yyyyMMdd HHmmss").format(new Date()));
        stringBuffer.append(" ");
        stringBuffer.append(UUID.randomUUID().toString());
        stringBuffer.append(" ");
        if (stringBuffer.length() != 53) {
            return new byte[0];
        }
        byte[] bArrN = fr5.n(stringBuffer.toString());
        byte[] bArr2 = new byte[bArrN.length + bArr.length];
        System.arraycopy(bArrN, 0, bArr2, 0, bArrN.length);
        System.arraycopy(bArr, 0, bArr2, bArrN.length, bArr.length);
        return bArr2;
    }
}

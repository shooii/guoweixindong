package defpackage;

import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class xq6 extends ih7 {
    public final int a;

    public xq6(byte[] bArr) {
        ew3.a(bArr.length == 25);
        this.a = Arrays.hashCode(bArr);
    }

    public static byte[] y(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            nj5.a(e);
            return null;
        }
    }

    @Override // defpackage.iw5
    public final int e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        i52 i52VarO;
        if (obj != null && (obj instanceof iw5)) {
            try {
                iw5 iw5Var = (iw5) obj;
                if (iw5Var.e() == this.a && (i52VarO = iw5Var.o()) != null) {
                    return Arrays.equals(z(), (byte[]) od3.y(i52VarO));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    @Override // defpackage.iw5
    public final i52 o() {
        return od3.z(z());
    }

    public abstract byte[] z();
}

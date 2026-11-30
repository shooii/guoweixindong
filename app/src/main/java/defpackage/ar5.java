package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ar5 {
    public static String a(String str) {
        if (str == null) {
            return null;
        }
        return fr5.A(e(str));
    }

    public static String b(byte[] bArr) {
        return fr5.A(c(bArr, fr5.t("ETUQ1")));
    }

    public static byte[] c(byte[] bArr, String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Throwable th) {
            xj5.c(th, "MD5", "gmb");
            return null;
        }
    }

    public static String d(String str) {
        return fr5.B(f(str));
    }

    public static byte[] e(String str) {
        try {
            return g(str);
        } catch (Throwable th) {
            xj5.c(th, "MD5", "gmb");
            return new byte[0];
        }
    }

    public static byte[] f(String str) {
        try {
            return g(str);
        } catch (Throwable th) {
            th.printStackTrace();
            return new byte[0];
        }
    }

    public static byte[] g(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance(fr5.t("ETUQ1"));
        messageDigest.update(fr5.n(str));
        return messageDigest.digest();
    }
}

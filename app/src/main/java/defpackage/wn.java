package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class wn {
    public static final wn a = new wn$c("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", '=');
    public static final wn b = new wn$c("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_", '=');
    public static final wn c = new wn$d("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567", '=');
    public static final wn d = new wn$d("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV", '=');
    public static final wn e = new wn$b("base16()", "0123456789ABCDEF");

    public static wn a() {
        return e;
    }

    public String b(byte[] bArr) {
        return c(bArr, 0, bArr.length);
    }

    public final String c(byte[] bArr, int i, int i2) {
        fw3.r(i, i + i2, bArr.length);
        StringBuilder sb = new StringBuilder(f(i2));
        try {
            d(sb, bArr, i, i2);
            return sb.toString();
        } catch (IOException e2) {
            nj5.a(e2);
            return null;
        }
    }

    public abstract void d(Appendable appendable, byte[] bArr, int i, int i2);

    public abstract wn e();

    public abstract int f(int i);
}

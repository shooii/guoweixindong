package defpackage;

import android.content.Context;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ll5 {
    public Context a;
    public String b;
    public String c;
    public String d;
    public String e;

    /* JADX INFO: Thrown type has an unknown type hierarchy: sq5 */
    public ll5(Context context, String str, String str2, String str3) throws sq5 {
        if (TextUtils.isEmpty(str3) || str3.length() > 256) {
            throw new sq5("无效的参数 - IllegalArgumentException");
        }
        this.a = context.getApplicationContext();
        this.c = str;
        this.d = str2;
        this.b = str3;
    }

    public static byte[] c(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public final void a(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 65536) {
            throw new sq5("无效的参数 - IllegalArgumentException");
        }
        this.e = str;
    }

    public final byte[] b() {
        int iCurrentTimeMillis = 0;
        byte[] byteArray = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    fr5.k(byteArrayOutputStream2, this.c);
                    fr5.k(byteArrayOutputStream2, this.d);
                    fr5.k(byteArrayOutputStream2, this.b);
                    fr5.k(byteArrayOutputStream2, String.valueOf(wq5.K(this.a)));
                    try {
                        iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                    } catch (Throwable unused) {
                    }
                    byteArrayOutputStream2.write(c(iCurrentTimeMillis));
                    byteArrayOutputStream2.write(d(this.e));
                    byteArrayOutputStream2.write(fr5.n(this.e));
                    byteArray = byteArrayOutputStream2.toByteArray();
                    byteArrayOutputStream2.close();
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        ak5.l(th, "se", "tds");
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        return byteArray;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
        return byteArray;
    }

    public final byte[] d(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        byte[] bArrN = fr5.n(this.e);
        return bArrN == null ? new byte[]{0, 0} : fr5.m(bArrN.length);
    }
}

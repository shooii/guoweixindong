package cn.jiguang.av;

import android.content.Context;
import java.util.Arrays;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class t$a {
    private int a;
    private byte[] b;
    private byte[] c;
    private String d;

    private static t$a a(String str, String str2, String str3) {
        if (str3 == null) {
            return null;
        }
        try {
            String strB = v.b(u.b(16));
            byte[] bArrA = a(v.e(strB + str + str2));
            t$a t_a = new t$a();
            byte[] bArrC = t.c(strB, str3, t.f);
            t_a.c = bArrA;
            t_a.d = strB;
            t_a.b = bArrC;
            t_a.a = 3;
            return t_a;
        } catch (Throwable th) {
            cn.jiguang.w.f.b("SecureKey", "Exception in rsaBody", th);
            return null;
        }
    }

    private static t$a b(String str, String str2, String str3) {
        if (str3 == null) {
            return null;
        }
        try {
            h$a h_aC = h.c(str3);
            if (h_aC == null) {
                cn.jiguang.w.f.c("SecureKey", "Failed to generate ECC shared secret, fallback to next encryption method");
                return null;
            }
            byte[] bArr = h_aC.a;
            byte[] bytes = (str + str2).getBytes();
            byte[] bArr2 = new byte[bArr.length + bytes.length];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            System.arraycopy(bytes, 0, bArr2, bArr.length, bytes.length);
            byte[] bArrA = a(v.a(bArr2));
            t$a t_a = new t$a();
            t_a.a = 2;
            t_a.d = h_aC.c;
            t_a.c = bArrA;
            t_a.b = h_aC.b;
            return t_a;
        } catch (Throwable th) {
            cn.jiguang.w.f.b("SecureKey", "Exception in eccBody", th);
            return null;
        }
    }

    public String c() {
        return this.d;
    }

    public int d() {
        return this.a;
    }

    public String toString() {
        return "SecureKey{type=" + this.a + ", keyBody=" + Arrays.toString(this.b) + ", sha256Key=" + Arrays.toString(this.c) + ", randomKey='" + this.d + "'}";
    }

    private static t$a a(String str, String str2) {
        try {
            String strB = v.b(u.b(16));
            byte[] bArrA = a(v.e(strB + str + str2));
            t$a t_a = new t$a();
            t_a.a = 1;
            t_a.d = strB;
            t_a.c = bArrA;
            t_a.b = strB.getBytes();
            return t_a;
        } catch (Throwable th) {
            cn.jiguang.w.f.b("SecureKey", "Exception in aesBody", th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [cn.jiguang.av.t$a] */
    public static t$a a(Context context, String str, String str2, String str3, String str4, boolean z) {
        String strA = "SecureKey";
        if (str2 == null) {
            str2 = "";
        }
        if (z) {
            try {
                if (cn.jiguang.y.g.a()) {
                    t$a t_aB = b(str, str2, str3);
                    if (t_aB != null) {
                        return t_aB;
                    }
                } else {
                    cn.jiguang.w.f.c("SecureKey", "ECC encryption is not forced");
                }
                t$a t_aA = a(str, str2, str4);
                if (t_aA != null) {
                    return t_aA;
                }
            } catch (Throwable th) {
                cn.jiguang.w.f.b(strA, "Exception in encryptReportData", th);
                return null;
            }
        }
        strA = a(str, str2);
        return strA;
    }

    public byte[] a() {
        return this.b;
    }

    private static byte[] a(byte[] bArr) {
        return v.b(bArr).toLowerCase().substring(0, 32).getBytes();
    }

    public byte[] b() {
        return this.c;
    }
}

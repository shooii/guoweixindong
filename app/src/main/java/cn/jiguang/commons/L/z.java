package cn.jiguang.commons.L;

import android.text.TextUtils;
import android.util.Base64;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class z {
    private static final ThreadLocal a = new z$a();

    public static byte[] a(byte[] bArr, String str, String str2, boolean z) throws Exception {
        if (str == null || str2 == null || bArr == null) {
            return null;
        }
        ThreadLocal threadLocal = a;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        z$b z_b = weakReference != null ? (z$b) weakReference.get() : null;
        if (z_b == null || z_b.a == null) {
            z$b z_b2 = new z$b(Cipher.getInstance(cn.jiguang.commons.p000a.d.k));
            threadLocal.set(new WeakReference(z_b2));
            z_b = z_b2;
        }
        try {
            if (!TextUtils.equals(z_b.b, str) || !TextUtils.equals(z_b.c, str2) || !Objects.equals(z_b.d, Boolean.valueOf(z))) {
                z_b.a.init(z ? 1 : 2, new SecretKeySpec(d(str, "UTF-8"), cn.jiguang.commons.p000a.d.j), new IvParameterSpec(str2.getBytes("UTF-8")));
                z_b.b = str;
                z_b.c = str2;
                z_b.d = Boolean.valueOf(z);
            }
            return z_b.a.doFinal(bArr);
        } catch (Exception e) {
            a.remove();
            throw e;
        }
    }

    public static String c(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                return a(str.getBytes("UTF-8"), str2, str2);
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("SECURE", "failed to aes encrypt: " + e.getMessage());
            }
        }
        return "";
    }

    private static byte[] d(String str, String str2) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        int length = str.length() / 2;
        byte[] bytes = str.substring(0, length).getBytes(str2);
        byte[] bytes2 = str.substring(length).getBytes(str2);
        byte[] bArr = new byte[bytes.length + bytes2.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        System.arraycopy(bytes2, 0, bArr, bytes.length, bytes2.length);
        return bArr;
    }

    public static String a(byte[] bArr, String str, String str2) {
        if (bArr == null || str == null || str2 == null) {
            return null;
        }
        return Base64.encodeToString(a(bArr, str, str2, true), 2);
    }

    public static byte[] a(String str, String str2, String str3) {
        if (str == null || str2 == null || str3 == null) {
            return null;
        }
        return a(Base64.decode(str, 2), str2, str3, false);
    }

    public static String a(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                return new String(a(str, str2, str2), "UTF-8");
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("SECURE", "failed to aes decrypt: " + e.getMessage());
            }
        }
        return "";
    }
}

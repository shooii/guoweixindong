package cn.jiguang.commons.L;

import com.bluetrum.devicemanager.cmd.Command;
import java.lang.ref.WeakReference;
import java.security.MessageDigest;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class k {
    private static final ThreadLocal a = new k$a();
    private static final ThreadLocal c = new k$b();
    private static final ThreadLocal d = new k$c();

    private static MessageDigest a(String str) {
        MessageDigest messageDigest;
        ThreadLocal threadLocal;
        MessageDigest messageDigest2;
        WeakReference weakReference;
        try {
            String str2 = cn.jiguang.commons.p000a.d.g;
            if (str2.equals(str)) {
                threadLocal = a;
                WeakReference weakReference2 = (WeakReference) threadLocal.get();
                messageDigest = weakReference2 != null ? (MessageDigest) weakReference2.get() : null;
                if (messageDigest == null) {
                    messageDigest2 = MessageDigest.getInstance(str2);
                    weakReference = new WeakReference(messageDigest2);
                    threadLocal.set(weakReference);
                    messageDigest = messageDigest2;
                }
            } else {
                String str3 = cn.jiguang.commons.p000a.d.h;
                if (str3.equals(str)) {
                    threadLocal = c;
                    WeakReference weakReference3 = (WeakReference) threadLocal.get();
                    messageDigest = weakReference3 != null ? (MessageDigest) weakReference3.get() : null;
                    if (messageDigest == null) {
                        messageDigest2 = MessageDigest.getInstance(str3);
                        weakReference = new WeakReference(messageDigest2);
                        threadLocal.set(weakReference);
                        messageDigest = messageDigest2;
                    }
                } else {
                    String str4 = cn.jiguang.commons.p000a.d.i;
                    if (str4.equals(str)) {
                        ThreadLocal threadLocal2 = d;
                        WeakReference weakReference4 = (WeakReference) threadLocal2.get();
                        messageDigest = weakReference4 != null ? (MessageDigest) weakReference4.get() : null;
                        if (messageDigest == null) {
                            messageDigest = MessageDigest.getInstance(str4);
                            threadLocal2.set(new WeakReference(messageDigest));
                        }
                    } else {
                        messageDigest = null;
                    }
                }
            }
            if (messageDigest != null) {
                messageDigest.reset();
            }
            return messageDigest;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("DigestUtils", "failed to get digest: " + th.getMessage());
            return null;
        }
    }

    public static byte[] c(String str) {
        if (str == null) {
            return null;
        }
        try {
            return c(str.getBytes("UTF-8"));
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("DigestUtils", "md5 encoding error: " + e.getMessage());
            return null;
        }
    }

    public static String d(String str) {
        byte[] bArrC = c(str);
        return bArrC != null ? a(bArrC) : "";
    }

    public static byte[] e(byte[] bArr) {
        MessageDigest messageDigestA;
        if (bArr == null || (messageDigestA = a(cn.jiguang.commons.p000a.d.h)) == null) {
            return null;
        }
        return messageDigestA.digest(bArr);
    }

    public static byte[] f(byte[] bArr) {
        MessageDigest messageDigestA;
        if (bArr == null || (messageDigestA = a(cn.jiguang.commons.p000a.d.i)) == null) {
            return null;
        }
        return messageDigestA.digest(bArr);
    }

    public static String g(byte[] bArr) {
        byte[] bArrF = f(bArr);
        return bArrF != null ? a(bArrF) : "";
    }

    public static String h(byte[] bArr) {
        byte[] bArrE = e(bArr);
        return bArrE != null ? a(bArrE) : "";
    }

    public static String d(byte[] bArr) {
        byte[] bArrC = c(bArr);
        return bArrC != null ? a(bArrC) : "";
    }

    public static byte[] c(byte[] bArr) {
        MessageDigest messageDigestA;
        if (bArr == null || (messageDigestA = a(cn.jiguang.commons.p000a.d.g)) == null) {
            return null;
        }
        return messageDigestA.digest(bArr);
    }

    public static String a(byte[] bArr, char c2) {
        return a(bArr, true, c2);
    }

    private static String a(byte[] bArr, boolean z, char c2) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        boolean z2 = c2 != 0;
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(z2 ? (length * 3) - 1 : length * 2);
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & Command.INFO_MAX_PACKET_SIZE;
            if (i2 < 16) {
                sb.append('0');
            }
            String hexString = Integer.toHexString(i2);
            if (z) {
                hexString = hexString.toUpperCase();
            }
            sb.append(hexString);
            if (z2 && i < bArr.length - 1) {
                sb.append(c2);
            }
        }
        return sb.toString();
    }

    public static String a(byte[] bArr) {
        return a(bArr, false, (char) 0);
    }
}

package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.cert.CertificateException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ct {
    public static String a() {
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = WakedResultReceiver.CONTEXT_KEY;
            if (!cq.a()) {
                str = "0";
            }
            int length = strValueOf.length();
            return strValueOf.substring(0, length - 2) + str + strValueOf.substring(length - 1);
        } catch (Throwable th) {
            dl.a(th, "CI", "TS");
            return null;
        }
    }

    private static ct$a b(Context context, boolean z) {
        ct$a ct_a = new ct$a(null);
        ct_a.a = cu.v(context);
        ct_a.b = cu.m(context);
        String strH = cu.h(context);
        if (strH == null) {
            strH = "";
        }
        ct_a.c = strH;
        ct_a.d = cq.c(context);
        ct_a.e = Build.MODEL;
        ct_a.f = Build.MANUFACTURER;
        ct_a.g = Build.DEVICE;
        ct_a.h = cq.b(context);
        ct_a.i = cq.d(context);
        ct_a.j = String.valueOf(Build$VERSION.SDK_INT);
        ct_a.k = cu.x(context);
        ct_a.l = cu.u(context);
        ct_a.m = cu.r(context) + "";
        ct_a.n = cu.q(context) + "";
        ct_a.o = cu.z(context);
        ct_a.p = cu.p(context);
        if (z) {
            ct_a.q = "";
        } else {
            ct_a.q = cu.l(context);
        }
        if (z) {
            ct_a.r = "";
        } else {
            ct_a.r = cu.k(context);
        }
        if (z) {
            ct_a.s = "";
            ct_a.t = "";
        } else {
            String[] strArrN = cu.n(context);
            ct_a.s = strArrN[0];
            ct_a.t = strArrN[1];
        }
        ct_a.w = cu.a();
        String strB = cu.b(context);
        if (TextUtils.isEmpty(strB)) {
            ct_a.x = "";
        } else {
            ct_a.x = strB;
        }
        ct_a.y = "aid=" + cu.j(context) + "|serial=" + cu.i(context) + "|storage=" + cu.c() + "|ram=" + cu.y(context) + "|arch=" + cu.d();
        String strA = cu.a(context);
        if (!TextUtils.isEmpty(strA)) {
            ct_a.y += "|adiuExtras=" + strA;
        }
        String strA2 = cu.a(context, ",", true);
        if (!TextUtils.isEmpty(strA2)) {
            ct_a.y += "|multiImeis=" + strA2;
        }
        String strW = cu.w(context);
        if (!TextUtils.isEmpty(strW)) {
            ct_a.y += "|meid=" + strW;
        }
        return ct_a;
    }

    public static String a(Context context, String str, String str2) {
        try {
            return cx.b(cq.e(context) + ":" + str.substring(0, str.length() - 3) + ":" + str2);
        } catch (Throwable th) {
            dl.a(th, "CI", "Sco");
            return null;
        }
    }

    public static String a(Context context) {
        try {
            ct$a ct_a = new ct$a(null);
            ct_a.d = cq.c(context);
            ct_a.i = cq.d(context);
            return a(context, ct_a);
        } catch (Throwable th) {
            dl.a(th, "CI", "IX");
            return null;
        }
    }

    public static byte[] a(Context context, byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        return cv.a(bArr);
    }

    public static byte[] a(Context context, boolean z) {
        try {
            return b(context, b(context, z));
        } catch (Throwable th) {
            dl.a(th, "CI", "gz");
            return null;
        }
    }

    private static String a(Context context, ct$a ct_a) {
        return cv.b(b(context, ct_a));
    }

    private static byte[] a(Context context, ByteArrayOutputStream byteArrayOutputStream) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException {
        return b(context, db.b(byteArrayOutputStream.toByteArray()));
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (!TextUtils.isEmpty(str)) {
            db.a(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, db.a(str));
        } else {
            db.a(byteArrayOutputStream, (byte) 0, new byte[0]);
        }
    }

    public static byte[] b(Context context, byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        PublicKey publicKeyD = db.d();
        if (bArr.length > 117) {
            byte[] bArr2 = new byte[117];
            System.arraycopy(bArr, 0, bArr2, 0, 117);
            byte[] bArrA = cv.a(bArr2, publicKeyD);
            byte[] bArr3 = new byte[bArr.length + 11];
            System.arraycopy(bArrA, 0, bArr3, 0, 128);
            System.arraycopy(bArr, 117, bArr3, 128, bArr.length - 117);
            return bArr3;
        }
        return cv.a(bArr, publicKeyD);
    }

    private static byte[] b(Context context, ct$a ct_a) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                a(byteArrayOutputStream, ct_a.a);
                a(byteArrayOutputStream, ct_a.b);
                a(byteArrayOutputStream, ct_a.c);
                a(byteArrayOutputStream, ct_a.d);
                a(byteArrayOutputStream, ct_a.e);
                a(byteArrayOutputStream, ct_a.f);
                a(byteArrayOutputStream, ct_a.g);
                a(byteArrayOutputStream, ct_a.h);
                a(byteArrayOutputStream, ct_a.i);
                a(byteArrayOutputStream, ct_a.j);
                a(byteArrayOutputStream, ct_a.k);
                a(byteArrayOutputStream, ct_a.l);
                a(byteArrayOutputStream, ct_a.m);
                a(byteArrayOutputStream, ct_a.n);
                a(byteArrayOutputStream, ct_a.o);
                a(byteArrayOutputStream, ct_a.p);
                a(byteArrayOutputStream, ct_a.q);
                a(byteArrayOutputStream, ct_a.r);
                a(byteArrayOutputStream, ct_a.s);
                a(byteArrayOutputStream, ct_a.t);
                a(byteArrayOutputStream, ct_a.u);
                a(byteArrayOutputStream, ct_a.v);
                a(byteArrayOutputStream, ct_a.w);
                a(byteArrayOutputStream, ct_a.x);
                a(byteArrayOutputStream, ct_a.y);
                byte[] bArrA = a(context, byteArrayOutputStream);
                try {
                    byteArrayOutputStream.close();
                    return bArrA;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return bArrA;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    dl.a(th, "CI", "gzx");
                    return null;
                } finally {
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
        }
    }

    public static String b(Context context) {
        try {
            return a(context, b(context, false));
        } catch (Throwable th) {
            dl.a(th, "CI", "gCX");
            return null;
        }
    }
}

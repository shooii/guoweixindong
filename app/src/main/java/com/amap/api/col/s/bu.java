package com.amap.api.col.s;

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
public final class bu {
    public static String a() {
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = WakedResultReceiver.CONTEXT_KEY;
            if (!br.a()) {
                str = "0";
            }
            int length = strValueOf.length();
            return strValueOf.substring(0, length - 2) + str + strValueOf.substring(length - 1);
        } catch (Throwable th) {
            cp.a(th, "CI", "TS");
            return null;
        }
    }

    private static bu$a b(Context context, boolean z) {
        bu$a bu_a = new bu$a((byte) 0);
        bu_a.a = bv.r(context);
        bu_a.b = bv.k(context);
        String strH = bv.h(context);
        if (strH == null) {
            strH = "";
        }
        bu_a.c = strH;
        bu_a.d = br.c(context);
        bu_a.e = Build.MODEL;
        bu_a.f = Build.MANUFACTURER;
        bu_a.g = Build.DEVICE;
        bu_a.h = br.b(context);
        bu_a.i = br.d(context);
        bu_a.j = String.valueOf(Build$VERSION.SDK_INT);
        bu_a.k = bv.t(context);
        bu_a.l = bv.o(context);
        StringBuilder sb = new StringBuilder();
        sb.append(bv.n(context));
        bu_a.m = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(bv.m(context));
        bu_a.n = sb2.toString();
        bu_a.o = bv.v(context);
        bu_a.p = bv.l(context);
        bu_a.q = "";
        bu_a.r = "";
        String[] strArrD = bv.d();
        bu_a.s = strArrD[0];
        bu_a.t = strArrD[1];
        bu_a.w = bv.a();
        String strA = bv.a(context);
        if (TextUtils.isEmpty(strA)) {
            bu_a.x = "";
        } else {
            bu_a.x = strA;
        }
        bu_a.y = "aid=" + bv.j(context);
        if ((z && cm.d) || cm.e) {
            String strG = bv.g(context);
            if (!TextUtils.isEmpty(strG)) {
                bu_a.y += "|oaid=" + strG;
            }
        }
        String strA2 = bv.a(context, ",");
        if (!TextUtils.isEmpty(strA2)) {
            bu_a.y += "|multiImeis=" + strA2;
        }
        String strS = bv.s(context);
        if (!TextUtils.isEmpty(strS)) {
            bu_a.y += "|meid=" + strS;
        }
        bu_a.y += "|serial=" + bv.i(context);
        String strB = bv.b();
        if (!TextUtils.isEmpty(strB)) {
            bu_a.y += "|adiuExtras=" + strB;
        }
        bu_a.y += "|storage=" + bv.e() + "|ram=" + bv.u(context) + "|arch=" + bv.f();
        String strB2 = co.a().b();
        if (TextUtils.isEmpty(strB2)) {
            bu_a.z = "";
            return bu_a;
        }
        bu_a.z = strB2;
        return bu_a;
    }

    public static String a(Context context, String str, String str2) {
        try {
            return bz.a(br.e(context) + ":" + str.substring(0, str.length() - 3) + ":" + str2);
        } catch (Throwable th) {
            cp.a(th, "CI", "Sco");
            return null;
        }
    }

    public static byte[] a(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        return bw.a(bArr);
    }

    public static byte[] a(Context context, boolean z) {
        try {
            return b(b(context, z));
        } catch (Throwable th) {
            cp.a(th, "CI", "gz");
            return null;
        }
    }

    public static String a(Context context) {
        return b(context);
    }

    private static String a(bu$a bu_a) {
        return bw.b(b(bu_a));
    }

    private static void a(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (!TextUtils.isEmpty(str)) {
            cd.a(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, cd.a(str));
        } else {
            cd.a(byteArrayOutputStream, (byte) 0, new byte[0]);
        }
    }

    private static byte[] b(byte[] bArr) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, CertificateException, NullPointerException {
        PublicKey publicKeyD = cd.d();
        if (bArr.length > 117) {
            byte[] bArr2 = new byte[117];
            System.arraycopy(bArr, 0, bArr2, 0, 117);
            byte[] bArrA = bw.a(bArr2, publicKeyD);
            byte[] bArr3 = new byte[bArr.length + 11];
            System.arraycopy(bArrA, 0, bArr3, 0, 128);
            System.arraycopy(bArr, 117, bArr3, 128, bArr.length - 117);
            return bArr3;
        }
        return bw.a(bArr, publicKeyD);
    }

    private static byte[] b(bu$a bu_a) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                a(byteArrayOutputStream, bu_a.a);
                a(byteArrayOutputStream, bu_a.b);
                a(byteArrayOutputStream, bu_a.c);
                a(byteArrayOutputStream, bu_a.d);
                a(byteArrayOutputStream, bu_a.e);
                a(byteArrayOutputStream, bu_a.f);
                a(byteArrayOutputStream, bu_a.g);
                a(byteArrayOutputStream, bu_a.h);
                a(byteArrayOutputStream, bu_a.i);
                a(byteArrayOutputStream, bu_a.j);
                a(byteArrayOutputStream, bu_a.k);
                a(byteArrayOutputStream, bu_a.l);
                a(byteArrayOutputStream, bu_a.m);
                a(byteArrayOutputStream, bu_a.n);
                a(byteArrayOutputStream, bu_a.o);
                a(byteArrayOutputStream, bu_a.p);
                a(byteArrayOutputStream, bu_a.q);
                a(byteArrayOutputStream, bu_a.r);
                a(byteArrayOutputStream, bu_a.s);
                a(byteArrayOutputStream, bu_a.t);
                a(byteArrayOutputStream, bu_a.u);
                a(byteArrayOutputStream, bu_a.v);
                a(byteArrayOutputStream, bu_a.w);
                a(byteArrayOutputStream, bu_a.x);
                a(byteArrayOutputStream, bu_a.y);
                a(byteArrayOutputStream, bu_a.z);
                byte[] bArrB = b(cd.b(byteArrayOutputStream.toByteArray()));
                try {
                    byteArrayOutputStream.close();
                    return bArrB;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return bArrB;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    cp.a(th, "CI", "gzx");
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

    private static String b(Context context) {
        try {
            return a(b(context, false));
        } catch (Throwable th) {
            cp.a(th, "CI", "gCXi");
            return null;
        }
    }
}

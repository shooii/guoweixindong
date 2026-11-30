package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import com.umeng.analytics.pro.bc;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class vq5 {
    public static String a() {
        try {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            String str = SdkVersion.MINI_VERSION;
            if (!tq5.d()) {
                str = "0";
            }
            int length = strValueOf.length();
            return strValueOf.substring(0, length - 2) + str + strValueOf.substring(length - 1);
        } catch (Throwable th) {
            xj5.c(th, "CI", "TS");
            return null;
        }
    }

    public static String b(Context context) {
        return h(context);
    }

    public static String c(Context context, String str, String str2) {
        try {
            return ar5.a(tq5.i(context) + ":" + str.substring(0, str.length() - 3) + ":" + str2);
        } catch (Throwable th) {
            xj5.c(th, "CI", "Sco");
            return null;
        }
    }

    public static String d(vq5$a vq5_a) {
        return xq5.f(j(vq5_a));
    }

    public static void e(ByteArrayOutputStream byteArrayOutputStream, String str) {
        if (TextUtils.isEmpty(str)) {
            fr5.j(byteArrayOutputStream, (byte) 0, new byte[0]);
        } else {
            fr5.j(byteArrayOutputStream, str.getBytes().length > 255 ? (byte) -1 : (byte) str.getBytes().length, fr5.n(str));
        }
    }

    public static byte[] f(Context context, boolean z, boolean z2) {
        try {
            return j(i(context, z, z2));
        } catch (Throwable th) {
            xj5.c(th, "CI", "gz");
            return null;
        }
    }

    public static byte[] g(byte[] bArr) {
        return xq5.b(bArr);
    }

    public static String h(Context context) {
        try {
            return d(i(context, false, false));
        } catch (Throwable th) {
            xj5.c(th, "CI", "gCXi");
            return null;
        }
    }

    public static vq5$a i(Context context, boolean z, boolean z2) {
        vq5$a vq5_a = new vq5$a((byte) 0);
        vq5_a.a = wq5.N();
        vq5_a.b = wq5.G();
        String strD = wq5.D(context);
        if (strD == null) {
            strD = "";
        }
        vq5_a.c = strD;
        vq5_a.d = tq5.g(context);
        vq5_a.e = Build.MODEL;
        vq5_a.f = Build.MANUFACTURER;
        vq5_a.g = Build.DEVICE;
        vq5_a.h = tq5.e(context);
        vq5_a.i = tq5.h(context);
        vq5_a.j = String.valueOf(Build$VERSION.SDK_INT);
        vq5_a.k = wq5.R();
        vq5_a.l = wq5.Q(context);
        StringBuilder sb = new StringBuilder();
        sb.append(wq5.K(context));
        vq5_a.m = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(wq5.I(context));
        vq5_a.n = sb2.toString();
        vq5_a.o = wq5.b0(context);
        vq5_a.p = wq5.H(context);
        vq5_a.q = "";
        vq5_a.r = "";
        if (z) {
            vq5_a.s = "";
            vq5_a.t = "";
        } else {
            String[] strArrJ = wq5.J();
            vq5_a.s = strArrJ[0];
            vq5_a.t = strArrJ[1];
        }
        vq5_a.w = wq5.m();
        String strN = wq5.n(context);
        if (TextUtils.isEmpty(strN)) {
            vq5_a.x = "";
        } else {
            vq5_a.x = strN;
        }
        vq5_a.y = "aid=" + wq5.E();
        if ((z2 && hj5.e) || hj5.f) {
            String strB = wq5.B(context);
            if (!TextUtils.isEmpty(strB)) {
                vq5_a.y += "|oaid=" + strB;
            }
        }
        String strL = wq5.L();
        if (!TextUtils.isEmpty(strL)) {
            vq5_a.y += "|multiImeis=" + strL;
        }
        String strP = wq5.P();
        if (!TextUtils.isEmpty(strP)) {
            vq5_a.y += "|meid=" + strP;
        }
        vq5_a.y += "|serial=" + wq5.C();
        String strT = wq5.t();
        if (!TextUtils.isEmpty(strT)) {
            vq5_a.y += "|adiuExtras=" + strT;
        }
        vq5_a.y += "|storage=" + wq5.T() + "|ram=" + wq5.Z(context) + "|arch=" + wq5.V();
        String strB2 = wj5.a().b();
        if (TextUtils.isEmpty(strB2)) {
            vq5_a.z = "";
        } else {
            vq5_a.z = strB2;
        }
        if (z) {
            gj5.a(context);
            String strB3 = gj5.b();
            if (!TextUtils.isEmpty(strB3)) {
                vq5_a.A = strB3;
            }
        }
        return vq5_a;
    }

    public static byte[] j(vq5$a vq5_a) {
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                e(byteArrayOutputStream, vq5_a.a);
                e(byteArrayOutputStream, vq5_a.b);
                e(byteArrayOutputStream, vq5_a.c);
                e(byteArrayOutputStream, vq5_a.d);
                e(byteArrayOutputStream, vq5_a.e);
                e(byteArrayOutputStream, vq5_a.f);
                e(byteArrayOutputStream, vq5_a.g);
                e(byteArrayOutputStream, vq5_a.h);
                e(byteArrayOutputStream, vq5_a.i);
                e(byteArrayOutputStream, vq5_a.j);
                e(byteArrayOutputStream, vq5_a.k);
                e(byteArrayOutputStream, vq5_a.l);
                e(byteArrayOutputStream, vq5_a.m);
                e(byteArrayOutputStream, vq5_a.n);
                e(byteArrayOutputStream, vq5_a.o);
                e(byteArrayOutputStream, vq5_a.p);
                e(byteArrayOutputStream, vq5_a.q);
                e(byteArrayOutputStream, vq5_a.r);
                e(byteArrayOutputStream, vq5_a.s);
                e(byteArrayOutputStream, vq5_a.t);
                e(byteArrayOutputStream, vq5_a.u);
                e(byteArrayOutputStream, vq5_a.v);
                e(byteArrayOutputStream, vq5_a.w);
                e(byteArrayOutputStream, vq5_a.x);
                e(byteArrayOutputStream, vq5_a.y);
                e(byteArrayOutputStream, vq5_a.z);
                e(byteArrayOutputStream, vq5_a.A);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                new String(byteArray);
                byte[] bArrK = k(fr5.s(byteArray));
                try {
                    byteArrayOutputStream.close();
                    return bArrK;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return bArrK;
                }
            } catch (Throwable th2) {
                th = th2;
                try {
                    xj5.c(th, "CI", "gzx");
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

    public static byte[] k(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        PublicKey publicKeyW = fr5.w();
        if (bArr.length <= 117) {
            return xq5.c(bArr, publicKeyW);
        }
        byte[] bArr2 = new byte[117];
        System.arraycopy(bArr, 0, bArr2, 0, 117);
        byte[] bArrC = xq5.c(bArr2, publicKeyW);
        byte[] bArr3 = new byte[bArr.length + 11];
        System.arraycopy(bArrC, 0, bArr3, 0, bc.d);
        System.arraycopy(bArr, 117, bArr3, bc.d, bArr.length - 117);
        return bArr3;
    }
}

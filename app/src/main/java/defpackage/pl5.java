package defpackage;

import android.content.Context;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class pl5 {
    public static hl5 a(WeakReference weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference(new hl5());
        }
        return (hl5) weakReference.get();
    }

    public static String b() {
        return fr5.a(System.currentTimeMillis());
    }

    public static String c(Context context, er5 er5Var) {
        StringBuilder sb = new StringBuilder();
        try {
            String strA = wq5.A();
            sb.append("\"sim\":\"");
            sb.append(strA);
            sb.append("\",\"sdkversion\":\"");
            sb.append(er5Var.f());
            sb.append("\",\"product\":\"");
            sb.append(er5Var.a());
            sb.append("\",\"ed\":\"");
            sb.append(er5Var.g());
            sb.append("\",\"nt\":\"");
            sb.append(wq5.w(context));
            sb.append("\",\"np\":\"");
            sb.append(wq5.u(context));
            sb.append("\",\"mnc\":\"");
            sb.append(wq5.z());
            sb.append("\",\"ant\":\"");
            sb.append(wq5.y(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public static String d(String str, String str2, int i, String str3, String str4) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str2);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",\"detail\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }

    public static void e(Context context, hl5 hl5Var, String str, int i, int i2, String str2) {
        hl5Var.a = yj5.i(context, str);
        hl5Var.d = i;
        hl5Var.b = i2;
        hl5Var.c = str2;
    }

    public static byte[] f(vk5 vk5Var, String str) {
        vk5$e vk5_eA;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            vk5_eA = vk5Var.a(str);
            if (vk5_eA != null) {
                try {
                    InputStream inputStreamA = vk5_eA.a();
                    if (inputStreamA != null) {
                        bArr = new byte[inputStreamA.available()];
                        inputStreamA.read(bArr);
                        try {
                            inputStreamA.close();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        try {
                            vk5_eA.close();
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                        return bArr;
                    }
                    if (inputStreamA != null) {
                        try {
                            inputStreamA.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                    try {
                        vk5_eA.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        ak5.l(th, "sui", "rdS");
                        return bArr;
                    } finally {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (Throwable th6) {
                                th6.printStackTrace();
                            }
                        }
                        if (vk5_eA != null) {
                            try {
                                vk5_eA.close();
                            } catch (Throwable th7) {
                                th7.printStackTrace();
                            }
                        }
                    }
                }
            } else if (vk5_eA != null) {
                try {
                    vk5_eA.close();
                    return bArr;
                } catch (Throwable th8) {
                    th8.printStackTrace();
                }
            }
            return bArr;
        } catch (Throwable th9) {
            th = th9;
            vk5_eA = null;
        }
    }
}

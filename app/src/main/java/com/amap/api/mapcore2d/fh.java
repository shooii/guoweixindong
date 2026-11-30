package com.amap.api.mapcore2d;

import android.content.Context;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class fh {
    public static byte[] a(em emVar, String str, boolean z) {
        em$b em_bA;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            em_bA = emVar.a(str);
            if (em_bA != null) {
                try {
                    InputStream inputStreamA = em_bA.a(0);
                    if (inputStreamA != null) {
                        bArr = new byte[inputStreamA.available()];
                        inputStreamA.read(bArr);
                        if (z) {
                            emVar.c(str);
                        }
                        try {
                            inputStreamA.close();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        try {
                            em_bA.close();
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
                        em_bA.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        Cdo.c(th, "sui", "rdS");
                        return bArr;
                    } finally {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (Throwable th6) {
                                th6.printStackTrace();
                            }
                        }
                        if (em_bA != null) {
                            try {
                                em_bA.close();
                            } catch (Throwable th7) {
                                th7.printStackTrace();
                            }
                        }
                    }
                }
            } else if (em_bA != null) {
                try {
                    em_bA.close();
                    return bArr;
                } catch (Throwable th8) {
                    th8.printStackTrace();
                    return bArr;
                }
            }
            return bArr;
        } catch (Throwable th9) {
            th = th9;
            em_bA = null;
        }
    }

    public static fa a(WeakReference<fa> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new fa());
        }
        return weakReference.get();
    }

    public static void a(Context context, fa faVar, String str, int i, int i2, String str2) {
        faVar.a = dm.c(context, str);
        faVar.d = i;
        faVar.b = i2;
        faVar.c = str2;
    }

    public static String a() {
        return db.a(System.currentTimeMillis());
    }

    public static String a(Context context, da daVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String strG = cu.g(context);
            sb.append("\"sim\":\"");
            sb.append(strG);
            sb.append("\",\"sdkversion\":\"");
            sb.append(daVar.c());
            sb.append("\",\"product\":\"");
            sb.append(daVar.a());
            sb.append("\",\"ed\":\"");
            sb.append(daVar.e());
            sb.append("\",\"nt\":\"");
            sb.append(cu.e(context));
            sb.append("\",\"np\":\"");
            sb.append(cu.c(context));
            sb.append("\",\"mnc\":\"");
            sb.append(cu.d(context));
            sb.append("\",\"ant\":\"");
            sb.append(cu.f(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public static String a(String str, String str2, String str3, int i, String str4, String str5) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str2);
        stringBuffer.append(",\"timestamp\":\"");
        stringBuffer.append(str3);
        stringBuffer.append("\",\"et\":\"");
        stringBuffer.append(i);
        stringBuffer.append("\",\"classname\":\"");
        stringBuffer.append(str4);
        stringBuffer.append("\",\"detail\":\"");
        stringBuffer.append(str5);
        stringBuffer.append("\"");
        return stringBuffer.toString();
    }
}

package com.amap.api.col.s;

import android.content.Context;
import java.io.InputStream;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class du {
    public static byte[] a(dd ddVar, String str) {
        dd$b dd_bA;
        byte[] bArr = new byte[0];
        InputStream inputStream = null;
        try {
            dd_bA = ddVar.a(str);
            if (dd_bA != null) {
                try {
                    InputStream inputStreamA = dd_bA.a();
                    if (inputStreamA != null) {
                        bArr = new byte[inputStreamA.available()];
                        inputStreamA.read(bArr);
                        try {
                            inputStreamA.close();
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        try {
                            dd_bA.close();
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
                        dd_bA.close();
                    } catch (Throwable th4) {
                        th4.printStackTrace();
                    }
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        cs.c(th, "sui", "rdS");
                        return bArr;
                    } finally {
                        if (0 != 0) {
                            try {
                                inputStream.close();
                            } catch (Throwable th6) {
                                th6.printStackTrace();
                            }
                        }
                        if (dd_bA != null) {
                            try {
                                dd_bA.close();
                            } catch (Throwable th7) {
                                th7.printStackTrace();
                            }
                        }
                    }
                }
            } else if (dd_bA != null) {
                try {
                    dd_bA.close();
                    return bArr;
                } catch (Throwable th8) {
                    th8.printStackTrace();
                }
            }
            return bArr;
        } catch (Throwable th9) {
            th = th9;
            dd_bA = null;
        }
    }

    public static Cdo a(WeakReference<Cdo> weakReference) {
        if (weakReference == null || weakReference.get() == null) {
            weakReference = new WeakReference<>(new Cdo());
        }
        return weakReference.get();
    }

    public static void a(Context context, Cdo cdo, String str, int i, int i2, String str2) {
        cdo.a = cq.c(context, str);
        cdo.d = i;
        cdo.b = i2;
        cdo.c = str2;
    }

    public static String a() {
        return cd.a(System.currentTimeMillis());
    }

    public static String a(Context context, cc ccVar) {
        StringBuilder sb = new StringBuilder();
        try {
            String strF = bv.f(context);
            sb.append("\"sim\":\"");
            sb.append(strF);
            sb.append("\",\"sdkversion\":\"");
            sb.append(ccVar.d());
            sb.append("\",\"product\":\"");
            sb.append(ccVar.b());
            sb.append("\",\"ed\":\"");
            sb.append(ccVar.e());
            sb.append("\",\"nt\":\"");
            sb.append(bv.d(context));
            sb.append("\",\"np\":\"");
            sb.append(bv.b(context));
            sb.append("\",\"mnc\":\"");
            sb.append(bv.c(context));
            sb.append("\",\"ant\":\"");
            sb.append(bv.e(context));
            sb.append("\"");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }

    public static String a(String str, String str2, int i, String str3, String str4) {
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
}

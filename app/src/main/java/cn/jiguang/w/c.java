package cn.jiguang.w;

import android.content.Context;
import android.util.Log;
import cn.jiguang.internal.JConstants;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static String a;

    public static void a(String str, String str2, boolean z, int i, String str3, Throwable th) {
        boolean z2;
        String str4;
        StringBuilder sb;
        try {
            String strA = a(str2);
            if (cn.jiguang.a.a.h) {
                if (i == 2) {
                    str4 = "T";
                    sb = new StringBuilder("JIGUANG-");
                    sb.append(str);
                } else if (i == 3) {
                    str4 = "D";
                    sb = new StringBuilder("JIGUANG-");
                    sb.append(str);
                } else if (i == 4) {
                    str4 = "I";
                    sb = new StringBuilder("JIGUANG-");
                    sb.append(str);
                } else if (i == 5) {
                    str4 = "W";
                    sb = new StringBuilder("JIGUANG-");
                    sb.append(str);
                } else if (i == 6) {
                    str4 = "E";
                    sb = new StringBuilder("JIGUANG-");
                    sb.append(str);
                }
                e.a(str4, sb.toString(), strA, str3, null);
            }
            try {
                z2 = JConstants.CMD_TO_PRINT_ALL_LOG;
            } catch (Throwable unused) {
                z2 = false;
            }
            if (!z2) {
                if (!JConstants.DEBUG_MODE && i < 5) {
                    return;
                }
                if ((z && i < 6) || !a(i)) {
                    return;
                }
            }
            if (i == 2) {
                Log.v("JIGUANG-" + str, "[" + strA + "] " + str3);
                return;
            }
            if (i == 5) {
                Log.w("JIGUANG-" + str, "[" + strA + "] " + str3);
                return;
            }
            if (i != 6) {
                return;
            }
            Log.e("JIGUANG-" + str, "[" + strA + "] " + str3);
        } catch (Throwable unused2) {
        }
    }

    private static String a(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        int iIndexOf = str.indexOf(58);
        if (iIndexOf < 0 || iIndexOf >= str.length() - 1) {
            return (str2 == null || !str2.equals(str)) ? str : "main";
        }
        return str.substring(iIndexOf + 1);
    }

    public static String a(String str) {
        if (a == null) {
            Context appContext = JConstants.getAppContext();
            a = "-" + a(cn.jiguang.av.a.a(appContext), appContext != null ? appContext.getPackageName() : null);
        }
        return str + a;
    }

    private static boolean a(int i) {
        return i >= 2;
    }
}

package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class d {
    private static final boolean a = false;
    private static volatile JSONObject b = null;
    private static boolean c = true;
    private static final d$a d = new d$a(null);

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            MLog.w("[iReferrer] args cannot empty source: " + str + " referrer: " + str2);
            return;
        }
        if (str.length() > 128) {
            MLog.w("[iReferrer] source too long[>128]: ".concat(str));
            return;
        }
        if (str2.length() > 4096) {
            MLog.w("[iReferrer] referrer too long[>4096]: ".concat(str2));
            return;
        }
        if (b == null) {
            b = new JSONObject();
        }
        try {
            b.put("source", str);
            b.put("referrer", str2);
        } catch (Throwable unused) {
        }
        MLog.i("[iReferrer] set: " + b);
    }

    public static JSONObject a() {
        return b;
    }

    public static JSONArray a(Context context) {
        if (c && context != null) {
            return d.a(context);
        }
        return null;
    }

    public static void a(boolean z) {
        c = z;
    }
}

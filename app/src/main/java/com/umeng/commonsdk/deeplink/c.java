package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.ab;
import com.umeng.commonsdk.statistics.SdkVersion;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class c {
    private c() {
    }

    public static boolean a(JSONObject jSONObject, String str, Context context, boolean z) {
        if (jSONObject != null && context != null && !TextUtils.isEmpty(str)) {
            try {
                String strC = ab.c();
                boolean z2 = z && !TextUtils.isEmpty(strC);
                if (!z2) {
                    strC = ab.a().d(context);
                }
                if (!TextUtils.isEmpty(strC)) {
                    jSONObject.put(str, strC);
                }
                if (z2) {
                    jSONObject.put(com.umeng.analytics.pro.g.ap, SdkVersion.MINI_VERSION);
                }
                return z2;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}

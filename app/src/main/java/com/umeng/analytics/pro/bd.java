package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Build;
import android.os.Build$VERSION;
import android.text.TextUtils;
import com.huawei.hms.push.AttributionReporter;
import com.umeng.common.AnalyticsSdkVersion;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.utils.UMUtils;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class bd {
    private static String a;

    public static JSONObject a(Context context) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            if (TextUtils.isEmpty(a)) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("appkey", UMUtils.getAppkey(context));
                jSONObject3.put("channel", UMUtils.getChannel(context));
                jSONObject3.put("brand", Build.BRAND);
                jSONObject3.put("osVersion", Build$VERSION.RELEASE);
                jSONObject3.put(bv.g, UMUtils.getUMId(context));
                jSONObject3.put(bv.af, UMUtils.getZid(context));
                jSONObject3.put("deviceModel", Build.MODEL);
                jSONObject3.put("platform", AnalyticsConstants.SDK_TYPE);
                jSONObject3.put(AttributionReporter.APP_VERSION, DeviceConfig.getAppVersionName(context));
                jSONObject3.put("sdkVersion", AnalyticsSdkVersion.SDK_VERSION);
                a = jSONObject3.toString();
                jSONObject = new JSONObject(a);
            } else {
                try {
                    jSONObject = new JSONObject(a);
                } catch (Exception unused) {
                }
            }
            jSONObject2 = jSONObject;
            jSONObject2.put("sessionid", DeviceConfig.getSid(context));
            jSONObject2.put("ts", System.currentTimeMillis());
        } catch (Throwable unused2) {
        }
        return jSONObject2;
    }

    public static void a(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null) {
            try {
                jSONObject.put("ekverr", jSONObject2);
            } catch (Throwable unused) {
            }
        }
    }
}

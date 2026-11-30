package com.umeng.analytics.pro;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ce implements cd {
    private static final String a = "cache_domain";
    private static final String b = "cache_domain_htls";
    private static volatile String c = "";

    private ce() {
        e();
    }

    public static ce b() {
        return ce$a.a;
    }

    private static String d() {
        return com.umeng.commonsdk.statistics.common.f.a() ? b : a;
    }

    private void e() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
        if (sharedPreferences != null) {
            c = sharedPreferences.getString(d(), "");
        }
    }

    private void f() {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(UMGlobalContext.getAppContext());
            if (sharedPreferences != null) {
                sharedPreferences.edit().putString(d(), c).commit();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.analytics.pro.cd
    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("Status") && jSONObject.getInt("Status") == 0 && jSONObject.has("Answer")) {
                String strOptString = jSONObject.optString("Answer");
                if (TextUtils.isEmpty(strOptString)) {
                    return;
                }
                String strOptString2 = jSONObject.has("ip") ? jSONObject.optString("ip") : "";
                UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> domain下发结果：" + strOptString);
                if (!TextUtils.isEmpty(strOptString2)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>> 对应domain下发请求ip：" + strOptString2);
                }
                c = strOptString;
                f();
            }
        } catch (Throwable unused) {
        }
    }

    public String c() {
        return c;
    }

    public /* synthetic */ ce(ce$1 ce_1) {
        this();
    }

    @Override // com.umeng.analytics.pro.cd
    public void a(Throwable th) {
    }

    @Override // com.umeng.analytics.pro.cd
    public void a() {
    }
}

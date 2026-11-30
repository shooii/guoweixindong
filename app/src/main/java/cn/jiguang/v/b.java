package cn.jiguang.v;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static String a;
    private static String b;

    public static Object a(Context context) {
        if (context == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(a)) {
                try {
                    return new JSONObject(a);
                } catch (Throwable unused) {
                }
            }
            cn.jiguang.ai.a aVarA = cn.jiguang.ai.a.a(context);
            jSONObject.put("android_id", aVarA.i);
            jSONObject.put("manufacturer", aVarA.l);
            jSONObject.put("model", aVarA.c);
            Object objA = cn.jiguang.i.a.a(context, "deviceinfo", null);
            if (objA instanceof JSONObject) {
                cn.jiguang.w.f.c("JAppListProbeHelper", "transfer dev info succeed");
                JSONArray jSONArray = ((JSONObject) objA).getJSONArray("sim_slots");
                String strV = "";
                String strOptString = "";
                String strOptString2 = strOptString;
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                    if (jSONObject2 != null) {
                        if (TextUtils.isEmpty(strOptString)) {
                            strOptString = jSONObject2.optString("imei", "");
                            if (!TextUtils.isEmpty(strOptString)) {
                                jSONObject.put("imei1", strOptString);
                            }
                        } else {
                            strOptString2 = jSONObject2.optString("imei", "");
                            if (!TextUtils.isEmpty(strOptString2)) {
                                jSONObject.put("imei2", strOptString2);
                            }
                        }
                    }
                }
                if (TextUtils.isEmpty(strOptString) && TextUtils.isEmpty(strOptString2)) {
                    jSONObject.put("imei1", aVarA.p);
                }
                jSONObject.put("os_version", ((JSONObject) objA).optString("os_version", ""));
                jSONObject.put("language", ((JSONObject) objA).optString("language", ""));
                try {
                    strV = jSONObject.getJSONObject("ids").optString("joad", "");
                    if (TextUtils.isEmpty(strV) && !TextUtils.isEmpty(b)) {
                        strV = b;
                    }
                } catch (Throwable unused2) {
                }
                if (TextUtils.isEmpty(strV)) {
                    strV = cn.jiguang.f.b.v();
                    b = strV;
                }
                if (!TextUtils.isEmpty(strV)) {
                    jSONObject.put("joad", strV);
                }
            }
            a = jSONObject.toString().equals("{}") ? null : jSONObject.toString();
            cn.jiguang.w.f.c("JAppListProbeHelper", "force dev info " + jSONObject.toString());
        } catch (Throwable unused3) {
        }
        return jSONObject;
    }
}

package cn.jiguang.v;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l {
    public static void a(Context context, JSONObject jSONObject) {
        Context context2;
        if (context == null || jSONObject == null) {
            cn.jiguang.w.f.i("ResetConfigurationHelper", "resetConfiguration failed: context or jsonContent is null");
            return;
        }
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("configs");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                int i = 0;
                while (i < jSONArrayOptJSONArray.length()) {
                    try {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                        String strOptString = jSONObject2.optString("type");
                        if (TextUtils.isEmpty(strOptString)) {
                            cn.jiguang.w.f.i("ResetConfigurationHelper", "Skip config: type is empty");
                        } else {
                            cn.jiguang.w.f.c("ResetConfigurationHelper", "config :" + jSONObject2);
                            l$c l_cA = a(jSONObject2.optString("ver_range"));
                            l$c l_cA2 = a(jSONObject2.optString("sdk_range"));
                            boolean zOptBoolean = jSONObject2.optBoolean("partial_update", false);
                            cn.jiguang.w.f.c("ResetConfigurationHelper", "verRange :" + l_cA);
                            cn.jiguang.w.f.c("ResetConfigurationHelper", "sdkRange :" + l_cA2);
                            cn.jiguang.w.f.c("ResetConfigurationHelper", "partialUpdate :" + zOptBoolean);
                            if (l_cA2 == null || l_cA2.a(cn.jiguang.a.a.d)) {
                                l$a$d l_a_dA = l$a.a(strOptString);
                                context2 = context;
                                if (l_a_dA != null) {
                                    try {
                                        a(context2, jSONObject2, l_cA, zOptBoolean, l_a_dA, strOptString);
                                    } catch (Throwable th) {
                                        th = th;
                                        cn.jiguang.w.f.l("ResetConfigurationHelper", "Process config at index " + i + " failed: " + th.getMessage());
                                    }
                                } else {
                                    cn.jiguang.w.f.i("ResetConfigurationHelper", "Unknown config type: " + strOptString);
                                }
                            } else {
                                StringBuilder sb = new StringBuilder();
                                sb.append("Skip config type: ");
                                sb.append(strOptString);
                                sb.append(", current SDK version ");
                                sb.append(cn.jiguang.a.a.d);
                                sb.append(" not in range [");
                                Object obj = l_cA2.a;
                                if (obj == null) {
                                    obj = "";
                                }
                                sb.append(obj);
                                sb.append(",");
                                Integer num = l_cA2.b;
                                sb.append(num != null ? num : "");
                                sb.append("]");
                                cn.jiguang.w.f.c("ResetConfigurationHelper", sb.toString());
                            }
                            i++;
                            context = context2;
                        }
                        context2 = context;
                    } catch (Throwable th2) {
                        th = th2;
                        context2 = context;
                    }
                    i++;
                    context = context2;
                }
                return;
            }
            cn.jiguang.w.f.i("ResetConfigurationHelper", "resetConfiguration failed: configs is empty");
        } catch (Throwable th3) {
            cn.jiguang.w.f.l("ResetConfigurationHelper", "resetConfiguration failed: " + th3.getMessage());
        }
    }

    private static l$c a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strTrim = str.trim();
            if (strTrim.startsWith("[") && strTrim.endsWith("]")) {
                String[] strArrSplit = strTrim.split(",");
                if (strArrSplit.length != 2) {
                    cn.jiguang.w.f.c("ResetConfigurationHelper", "Failed to parse version range: invalid number of parts, expected 2 parts separated by comma, content: ".concat(strTrim));
                    return null;
                }
                String strTrim2 = strArrSplit[0].trim();
                if (strTrim2.startsWith("[")) {
                    strTrim2 = strTrim2.substring(1).trim();
                }
                Integer numValueOf = !strTrim2.isEmpty() ? Integer.valueOf(Integer.parseInt(strTrim2)) : null;
                String strTrim3 = strArrSplit[1].trim();
                if (strTrim3.endsWith("]")) {
                    strTrim3 = strTrim3.substring(0, strTrim3.length() - 1).trim();
                }
                return new l$c(numValueOf, !strTrim3.isEmpty() ? Integer.valueOf(Integer.parseInt(strTrim3)) : null);
            }
            cn.jiguang.w.f.c("ResetConfigurationHelper", "Parse version range failed: invalid format, should be like [1,5] or [1,] or [,5] or []");
            return null;
        } catch (Exception e) {
            cn.jiguang.w.f.l("ResetConfigurationHelper", "Parse version range failed: " + e.getMessage() + ", input: " + str);
            return null;
        }
    }

    private static void a(Context context, JSONObject jSONObject, l$c l_c, boolean z, l$a$d l_a_d, String str) {
        String str2;
        StringBuilder sb = new StringBuilder("Handle ");
        sb.append(str);
        sb.append(" config: verRange=[");
        if (l_c != null) {
            str2 = l_c.a + "," + l_c.b;
        } else {
            str2 = "null";
        }
        sb.append(str2);
        sb.append("], partialUpdate=");
        sb.append(z);
        cn.jiguang.w.f.c("ResetConfigurationHelper", sb.toString());
        Integer numA = l_a_d.a();
        if (numA == null || l_c == null || l_c.a(numA.intValue())) {
            l_a_d.a(context, jSONObject);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Skip ");
        sb2.append(str);
        sb2.append(" update: current protocol version ");
        sb2.append(numA);
        sb2.append(" not in range [");
        Object obj = l_c.a;
        if (obj == null) {
            obj = "";
        }
        sb2.append(obj);
        sb2.append(",");
        Integer num = l_c.b;
        sb2.append(num != null ? num : "");
        sb2.append("]");
        cn.jiguang.w.f.c("ResetConfigurationHelper", sb2.toString());
    }
}

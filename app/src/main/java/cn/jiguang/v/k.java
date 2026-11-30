package cn.jiguang.v;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.v;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k {
    public static String a = "reg_finger_helper";
    public static String b = "dId";
    public static String c = "ud";
    public static String d = "j_p_d";
    public static String e = "rd";
    private static long f = 86400000;
    private static Integer g;

    public static void a(Context context, String str, long j, String str2, String str3) {
        cn.jiguang.w.f.c("RegFingerHelper", "sendDataMain:" + j + ",isNewFingerprint:" + g);
        if (a(context) == 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(b, str);
            jSONObject.put(c, j);
            jSONObject.put(d, str2);
            jSONObject.put(e, str3);
        } catch (JSONException e2) {
            cn.jiguang.w.f.l("RegFingerHelper", "sendDataMain Fail: " + e2);
        }
        cn.jiguang.w.f.c("RegFingerHelper", "sendDataMain:" + j + ",jsonObject:" + jSONObject);
        cn.jiguang.av.a.b(context, a, jSONObject.toString());
    }

    public static void b(Context context) {
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.X().a(0)});
        g = 0;
    }

    public static void c(Context context) {
        try {
            boolean zA = h.a();
            cn.jiguang.w.f.c("RegFingerHelper", "regFinger is:" + zA);
            if (zA) {
                String str = (String) cn.jiguang.e.b.a(context, cn.jiguang.e.a.W());
                String strK = v.k(cn.jiguang.av.a.a().p(context) + cn.jiguang.av.a.a().q(context));
                StringBuilder sb = new StringBuilder("regFinger oldRule:");
                sb.append(str);
                cn.jiguang.w.f.c("RegFingerHelper", sb.toString());
                cn.jiguang.w.f.c("RegFingerHelper", "regFinger newRule:" + strK);
                if (TextUtils.isEmpty(str)) {
                    if (TextUtils.isEmpty(strK)) {
                        return;
                    }
                    cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.W().a(strK)});
                    return;
                }
                if (TextUtils.isEmpty(strK) || str.equals(strK)) {
                    return;
                }
                cn.jiguang.w.f.c("RegFingerHelper", "regFinger is re");
                cn.jiguang.e.b.a(context, "cn.jiguang.sdk.user.profile");
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.X().a(1)});
                g = 1;
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.W().a(strK)});
                cn.jiguang.h.b.a(context);
                cn.jiguang.av.a.b();
                cn.jiguang.av.i.d("bal.catch");
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.b().a((String) null)});
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.au().a((String) null)});
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.av().a((String) null)});
                cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aK().a((String) null)});
                cn.jiguang.ai.a.b(context);
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.l("RegFingerHelper", "reg Fail: " + th);
        }
    }

    public static void a(Context context, String str) {
        try {
            cn.jiguang.w.f.c("RegFingerHelper", "saveDataMain:" + str);
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(b);
            long jOptLong = jSONObject.optLong(c);
            String strOptString2 = jSONObject.optString(d);
            String strOptString3 = jSONObject.optString(e);
            cn.jiguang.z.b.a(context, strOptString);
            cn.jiguang.z.b.a(context, jOptLong, strOptString2, strOptString3);
            cn.jiguang.w.f.c("RegFingerHelper", "saveDataMain end:" + str);
        } catch (JSONException e2) {
            cn.jiguang.w.f.l("RegFingerHelper", "saveDataMain Fail: " + e2);
        }
    }

    public static int a(Context context) {
        Integer num = g;
        if (num == null) {
            num = (Integer) cn.jiguang.e.b.a(context, cn.jiguang.e.a.X());
            g = num;
        }
        return num.intValue();
    }
}

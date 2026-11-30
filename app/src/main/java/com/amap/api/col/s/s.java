package com.amap.api.col.s;

import android.content.Context;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s {
    public static cc a;
    private static s b;
    private static Context c;
    private s$a d;
    private HandlerThread e = new s$1(this, "manifestThread");

    private s(Context context) {
        c = context;
        a = i.a(false);
        try {
            b();
            this.d = new s$a(this, Looper.getMainLooper());
            this.e.start();
        } catch (Throwable th) {
            j.a(th, "ManifestConfig", "ManifestConfig");
        }
    }

    private static ai$a a(JSONObject jSONObject, boolean z, ai$a ai_a) {
        boolean zOptBoolean;
        ai$a ai_a2 = null;
        if (jSONObject != null) {
            try {
                ai$a ai_a3 = new ai$a();
                boolean z2 = true;
                try {
                    if (z) {
                        String strOptString = jSONObject.optString("able");
                        if (ai_a != null && !ai_a.a()) {
                            z2 = false;
                        }
                        zOptBoolean = bs.a(strOptString, z2);
                    } else {
                        if (ai_a != null && !ai_a.a()) {
                            z2 = false;
                        }
                        zOptBoolean = jSONObject.optBoolean("able", z2);
                    }
                    int iOptInt = jSONObject.optInt("timeoffset", ai_a != null ? (int) ai_a.b() : 86400);
                    int iOptInt2 = jSONObject.optInt("num", ai_a != null ? ai_a.c() : 10);
                    double dOptDouble = jSONObject.optDouble("limitDistance", ai_a != null ? ai_a.d() : 0.0d);
                    ai_a3.a(zOptBoolean);
                    ai_a3.a(iOptInt);
                    ai_a3.a(iOptInt2);
                    ai_a3.a(dOptDouble);
                    return ai_a3;
                } catch (Throwable th) {
                    th = th;
                    ai_a2 = ai_a3;
                    th.printStackTrace();
                    return ai_a2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return ai_a2;
    }

    public static /* synthetic */ void b(Context context) {
        c(context);
    }

    private static void c(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                boolean zA = bs.a(jSONObject.optString("passAreaAble"), true);
                boolean zA2 = bs.a(jSONObject.optString("truckAble"), true);
                boolean zA3 = bs.a(jSONObject.optString("poiPageAble"), true);
                boolean zA4 = bs.a(jSONObject.optString("rideAble"), true);
                boolean zA5 = bs.a(jSONObject.optString("walkAble"), true);
                boolean zA6 = bs.a(jSONObject.optString("passPointAble"), true);
                boolean zA7 = bs.a(jSONObject.optString("keyWordLenAble"), true);
                int iOptInt = jSONObject.optInt("poiPageMaxSize", 25);
                int iOptInt2 = jSONObject.optInt("passAreaMaxCount", 100);
                int iOptInt3 = jSONObject.optInt("walkMaxLength", 100);
                int iOptInt4 = jSONObject.optInt("passPointMaxCount", 6);
                int iOptInt5 = jSONObject.optInt("poiPageMaxNum", 100);
                int iOptInt6 = jSONObject.optInt("truckMaxLength", 5000);
                int iOptInt7 = jSONObject.optInt("rideMaxLength", AMapException.CODE_AMAP_SERVICE_INVALID_PARAMS);
                int iOptInt8 = jSONObject.optInt("passAreaMaxArea", 100000000);
                int iOptInt9 = jSONObject.optInt("passAreaPointCount", 16);
                int iOptInt10 = jSONObject.optInt("keyWordLenMaxNum", 100);
                al.a().a(zA);
                al.a().c(iOptInt2);
                al.a().i(iOptInt8);
                al.a().j(iOptInt9);
                al.a().b(zA2);
                al.a().g(iOptInt6);
                al.a().c(zA3);
                al.a().f(iOptInt5);
                al.a().a(iOptInt);
                al.a().b(iOptInt10);
                al.a().g(zA7);
                al.a().d(zA4);
                al.a().h(iOptInt7);
                al.a().e(zA5);
                al.a().d(iOptInt3);
                al.a().f(zA6);
                al.a().e(iOptInt4);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private static void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.has("able")) {
                    ai$a ai_aA = a(jSONObject, true, (ai$a) null);
                    ai.a().a(ai_aA);
                    if (ai_aA.a()) {
                        a("regeo", jSONObject, ai_aA);
                        a("geo", jSONObject, ai_aA);
                        a("placeText", jSONObject, ai_aA);
                        a("placeAround", jSONObject, ai_aA);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public static /* synthetic */ void b(JSONObject jSONObject) {
        c(jSONObject);
    }

    private static void b() {
        ah.a();
    }

    public static /* synthetic */ s$a a(s sVar) {
        return sVar.d;
    }

    public static /* synthetic */ void a(JSONObject jSONObject) {
        d(jSONObject);
    }

    public static s a(Context context) {
        s sVar = b;
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s(context);
        b = sVar2;
        return sVar2;
    }

    private static void a(String str, JSONObject jSONObject, ai$a ai_a) {
        if (jSONObject != null && jSONObject.has(str)) {
            ai.a().a(str, a(jSONObject.optJSONObject(str), false, ai_a));
        }
    }

    public static /* synthetic */ Context a() {
        return c;
    }

    private static void c(Context context) {
        try {
            String str = (String) ar.b(context, "amap_search", "cache_control", "");
            if (!TextUtils.isEmpty(str)) {
                d(new JSONObject(str));
            }
            String str2 = (String) ar.b(context, "amap_search", "parm_control", "");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            c(new JSONObject(str2));
        } catch (Throwable th) {
            j.a(th, "ManifestConfig", "ManifestConfig-readAuthFromCache");
        }
    }
}

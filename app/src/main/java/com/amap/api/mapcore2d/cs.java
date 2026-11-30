package com.amap.api.mapcore2d;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
public class cs {
    public static int a = -1;
    public static String b = "";
    private static da c = null;
    private static String d = "http://apiinit.amap.com/v3/log/init";
    private static String e;

    private static boolean a(Context context, da daVar, boolean z) {
        c = daVar;
        try {
            String strA = a();
            HashMap map = new HashMap();
            map.put("Content-Type", "application/x-www-form-urlencoded");
            map.put("Accept-Encoding", "gzip");
            map.put("Connection", "Keep-Alive");
            map.put("User-Agent", c.d());
            map.put("X-INFO", ct.b(context));
            map.put("logversion", "2.1");
            map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", c.b(), c.a()));
            er erVarA = er.a();
            dc dcVar = new dc();
            dcVar.a(cy.a(context));
            dcVar.a(map);
            dcVar.b(a(context));
            dcVar.a(strA);
            return a(erVarA.b(dcVar));
        } catch (Throwable th) {
            dl.a(th, "Auth", "getAuth");
            return true;
        }
    }

    @Deprecated
    public static synchronized boolean a(Context context, da daVar) {
        return a(context, daVar, false);
    }

    public static void a(String str) {
        cq.a(str);
    }

    private static String a() {
        return d;
    }

    private static boolean a(byte[] bArr) {
        if (bArr == null) {
            return true;
        }
        try {
            JSONObject jSONObject = new JSONObject(db.a(bArr));
            if (jSONObject.has("status")) {
                int i = jSONObject.getInt("status");
                if (i == 1) {
                    a = 1;
                } else if (i == 0) {
                    a = 0;
                }
            }
            if (jSONObject.has("info")) {
                b = jSONObject.getString("info");
            }
            return a == 1;
        } catch (JSONException e2) {
            dl.a(e2, "Auth", "lData");
            return false;
        } catch (Throwable th) {
            dl.a(th, "Auth", "lData");
            return false;
        }
    }

    private static Map<String, String> a(Context context) {
        HashMap map = new HashMap();
        try {
            map.put("resType", "json");
            map.put("encode", "UTF-8");
            String strA = ct.a();
            map.put("ts", strA);
            map.put("key", cq.f(context));
            map.put("scode", ct.a(context, strA, db.d("resType=json&encode=UTF-8&key=" + cq.f(context))));
            return map;
        } catch (Throwable th) {
            dl.a(th, "Auth", "gParams");
            return map;
        }
    }
}

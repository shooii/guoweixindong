package cn.jiguang.av;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private static String a = "";
    private static String b = "";

    public static JSONObject a(Context context) {
        StringBuilder sb;
        if (context == null) {
            cn.jiguang.w.f.i("JDeviceHelper", "when getDInfo, context can't be null");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            String strJ = a.a().j(context);
            String strD = cn.jiguang.f.b.d();
            if (TextUtils.isEmpty(strJ)) {
                strJ = "";
            }
            jSONObject.put("resolution", strJ);
            if (TextUtils.isEmpty(strD)) {
                strD = "";
            }
            jSONObject.put("screensize", strD);
            jSONObject.put("os_version", a.a().w(context));
            jSONObject.put("model", a.a().r(context));
            jSONObject.put("brand", a.a().s(context));
            jSONObject.put("product", a.a().n(context));
            jSONObject.put("language", a.a().t(context));
            jSONObject.put("manufacturer", a.a().u(context));
            jSONObject.put("timezone", a.a().v(context));
            return jSONObject;
        } catch (JSONException e) {
            e = e;
            sb = new StringBuilder("package json exception: ");
            sb.append(e.getMessage());
            cn.jiguang.w.f.i("JDeviceHelper", sb.toString());
            return null;
        } catch (Throwable th) {
            e = th;
            sb = new StringBuilder("getDInfo exception: ");
            sb.append(e.getMessage());
            cn.jiguang.w.f.i("JDeviceHelper", sb.toString());
            return null;
        }
    }
}

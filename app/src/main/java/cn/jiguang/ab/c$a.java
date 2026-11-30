package cn.jiguang.ab;

import android.content.Context;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$a {
    public static void a(Context context, int i, String str) {
        if (context == null) {
            context = cn.jiguang.av.c.a();
        }
        if (context == null) {
            cn.jiguang.w.f.i("ConnectingHelper", "report failed: context is null");
        } else if (((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.q())).booleanValue()) {
            try {
                cn.jiguang.z.b.a(context, a(i, str), "tcp_exception");
            } catch (Throwable th) {
                cn.jiguang.w.f.d("ConnectingHelper", "Failed to report TCP exception", th);
            }
        }
    }

    private static JSONObject a(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("e_code", i);
        if (str == null) {
            str = "";
        }
        jSONObject.put("e_msg", str);
        return jSONObject;
    }
}

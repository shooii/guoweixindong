package cn.jiguang.u;

import android.content.Context;
import cn.jiguang.internal.JConstants;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static JSONObject a(Context context) {
        try {
            Object objA = f.a(context, JConstants.SDK_TYPE, 101, null, null, new Object[0]);
            if (objA instanceof JSONObject) {
                return (JSONObject) objA;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.t.b.e("JDeviceHelper", "getDInfo exception: " + th.getMessage());
            return null;
        }
    }
}

package cn.jpush.android.d;

import android.os.Build;
import cn.jpush.android.helper.Logger;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d$b {
    private static final Map<String, String> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("google", "fc");
        map.put("huawei", "hw");
        map.put("honor", "hn");
        map.put("meizu", "mz");
        map.put("vivo", "vi");
        map.put("oppo", "op");
        map.put("realme", "op");
        map.put("oneplus", "op");
        map.put("xiaomi", "xm");
        map.put("blackshark", "xm");
    }

    public static int a(JSONObject jSONObject) {
        int iB;
        int iOptInt = jSONObject.optInt("n_priority", 0);
        int iC = c(jSONObject);
        return (-1 != iC && iOptInt > (iB = cn.jpush.android.x.a.b(iC))) ? iB : iOptInt;
    }

    public static /* synthetic */ int b(JSONObject jSONObject) {
        return c(jSONObject);
    }

    private static int c(JSONObject jSONObject) {
        String str;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("n_importance");
        if (jSONObjectOptJSONObject == null || (str = Build.MANUFACTURER) == null) {
            return -1;
        }
        String str2 = a.get(str.toLowerCase());
        if (str2 != null) {
            int iOptInt = jSONObjectOptJSONObject.optInt(str2, -1);
            Logger.d("PushEntity", "im_v:" + iOptInt);
            return iOptInt;
        }
        return -1;
    }
}

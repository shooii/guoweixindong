package com.amap.api.col.s;

import android.content.Context;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class f<T, V> extends b<T, V> {
    public f(Context context, T t) {
        super(context, t);
        ((a) this).a = false;
    }

    public static void a(CloudItem cloudItem, JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        HashMap<String, String> map = new HashMap<>();
        if (itKeys == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                map.put(next.toString(), jSONObject.optString(next.toString()));
            }
        }
        cloudItem.setCustomfield(map);
    }

    public static int b(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(JThirdPlatFormInterface.KEY_DATA);
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("info")) == null) {
            return 0;
        }
        return jSONObjectOptJSONObject.optInt("count");
    }

    public static CloudItemDetail c(JSONObject jSONObject) throws JSONException {
        CloudItemDetail cloudItemDetail = new CloudItemDetail(r.a(jSONObject, "id"), new LatLonPoint(jSONObject.optDouble("point_y"), jSONObject.optDouble("point_x")), r.a(jSONObject, "title"), r.a(jSONObject, "address"));
        cloudItemDetail.setCreatetime(r.a(jSONObject, "gmt_create"));
        cloudItemDetail.setUpdatetime(r.a(jSONObject, "gmt_modified"));
        if (jSONObject.has("_distance")) {
            String strOptString = jSONObject.optString("_distance");
            if (!c(strOptString)) {
                cloudItemDetail.setDistance(Integer.parseInt(strOptString));
            }
        }
        return cloudItemDetail;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a, com.amap.api.col.s.dm
    public final Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android Search 9.4.0");
        map.put("X-INFO", bu.a(((a) this).e));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "9.4.0", "cloud"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.dm
    public final byte[] g() {
        return null;
    }

    public static JSONArray a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(JThirdPlatFormInterface.KEY_DATA);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optJSONArray("list");
        }
        return null;
    }

    @Override // com.amap.api.col.s.a
    public final V a(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, DataUtil.UTF8);
        } catch (Exception e) {
            j.a(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        j.c(str);
        return a(str);
    }

    private static boolean c(String str) {
        return str == null || str.equals("") || str.equals("[]");
    }
}

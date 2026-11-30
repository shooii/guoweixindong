package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.core.AMapException;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g extends f<ae, CloudItemDetail> {
    public g(Context context, ae aeVar) {
        super(context, aeVar);
    }

    private static CloudItemDetail c(String str) throws AMapException {
        if (str != null && !str.equals("")) {
            try {
                return d(new JSONObject(str));
            } catch (JSONException e) {
                e.printStackTrace();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    private static CloudItemDetail d(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayA = f.a(jSONObject);
        if (jSONArrayA == null || jSONArrayA.length() <= 0) {
            return null;
        }
        JSONObject jSONObject2 = jSONArrayA.getJSONObject(0);
        CloudItemDetail cloudItemDetailC = f.c(jSONObject2);
        f.a(cloudItemDetailC, jSONObject2);
        return cloudItemDetailC;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a, com.amap.api.col.s.dm
    public final Map<String, String> e() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", br.f(((a) this).e));
        hashtable.put("layerId", ((ae) ((a) this).b).a);
        hashtable.put("output", "json");
        hashtable.put("id", ((ae) ((a) this).b).b);
        String strA = bu.a();
        String strA2 = bu.a(((a) this).e, strA, cd.b(hashtable));
        hashtable.put("ts", strA);
        hashtable.put("scode", strA2);
        return hashtable;
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.e() + "/datasearch/id";
    }
}

package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.poisearch.PoiSearchV2$Query;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class aa extends y<String, PoiItemV2> {
    private PoiSearchV2$Query k;

    public aa(Context context, String str, PoiSearchV2$Query poiSearchV2$Query) {
        super(context, str);
        this.k = poiSearchV2$Query;
    }

    private static PoiItemV2 a(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pois");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
            return null;
        }
        return r.f(jSONObjectOptJSONObject);
    }

    private static PoiItemV2 e(String str) throws AMapException {
        try {
            return a(new JSONObject(str));
        } catch (JSONException e) {
            j.a(e, "PoiSearchIdHandlerV2", "paseJSONJSONException");
            return null;
        } catch (Exception e2) {
            j.a(e2, "PoiSearchIdHandlerV2", "paseJSONException");
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String j() {
        StringBuilder sb = new StringBuilder("id=");
        sb.append((String) ((a) this).b);
        sb.append("&output=json");
        PoiSearchV2$Query poiSearchV2$Query = this.k;
        String strA = (poiSearchV2$Query == null || poiSearchV2$Query.getShowFields() == null) ? null : y.a(this.k.getShowFields());
        if (strA != null) {
            sb.append("&show_fields=");
            sb.append(strA);
        }
        sb.append("&key=" + br.f(((a) this).e));
        return sb.toString();
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        return j();
    }

    @Override // com.amap.api.col.s.a
    public final ai$b d() {
        ai$b ai_b = new ai$b();
        ai_b.a = h() + a_() + "language=" + ServiceSettings.getInstance().getLanguage();
        return ai_b;
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.c() + "/place/detail?";
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) throws AMapException {
        return e(str);
    }
}

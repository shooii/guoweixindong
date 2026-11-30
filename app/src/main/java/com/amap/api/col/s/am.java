package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.geocoder.RegeocodeAddress;
import com.amap.api.services.geocoder.RegeocodeQuery;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class am extends b<RegeocodeQuery, RegeocodeAddress> {
    public am(Context context, RegeocodeQuery regeocodeQuery) {
        super(context, regeocodeQuery);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String a(boolean z) {
        StringBuilder sb = new StringBuilder("output=json&location=");
        if (z) {
            sb.append(j.a(((RegeocodeQuery) ((a) this).b).getPoint().getLongitude()));
            sb.append(",");
            sb.append(j.a(((RegeocodeQuery) ((a) this).b).getPoint().getLatitude()));
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((a) this).b).getPoiType())) {
            sb.append("&poitype=");
            sb.append(((RegeocodeQuery) ((a) this).b).getPoiType());
        }
        if (!TextUtils.isEmpty(((RegeocodeQuery) ((a) this).b).getMode())) {
            sb.append("&mode=");
            sb.append(((RegeocodeQuery) ((a) this).b).getMode());
        }
        if (TextUtils.isEmpty(((RegeocodeQuery) ((a) this).b).getExtensions())) {
            sb.append("&extensions=base");
        } else {
            sb.append("&extensions=");
            sb.append(((RegeocodeQuery) ((a) this).b).getExtensions());
        }
        sb.append("&radius=");
        sb.append((int) ((RegeocodeQuery) ((a) this).b).getRadius());
        sb.append("&coordsys=");
        sb.append(((RegeocodeQuery) ((a) this).b).getLatLonType());
        sb.append("&key=");
        sb.append(br.f(((a) this).e));
        return sb.toString();
    }

    private static RegeocodeAddress c(String str) throws AMapException {
        RegeocodeAddress regeocodeAddress = new RegeocodeAddress();
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("regeocode");
            if (jSONObjectOptJSONObject != null) {
                regeocodeAddress.setFormatAddress(r.a(jSONObjectOptJSONObject, "formatted_address"));
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("addressComponent");
                if (jSONObjectOptJSONObject2 != null) {
                    r.a(jSONObjectOptJSONObject2, regeocodeAddress);
                }
                regeocodeAddress.setPois(r.c(jSONObjectOptJSONObject));
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("roads");
                if (jSONArrayOptJSONArray != null) {
                    r.b(jSONArrayOptJSONArray, regeocodeAddress);
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("roadinters");
                if (jSONArrayOptJSONArray2 != null) {
                    r.a(jSONArrayOptJSONArray2, regeocodeAddress);
                }
                JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("aois");
                if (jSONArrayOptJSONArray3 != null) {
                    r.c(jSONArrayOptJSONArray3, regeocodeAddress);
                }
            }
            return regeocodeAddress;
        } catch (JSONException e) {
            j.a(e, "ReverseGeocodingHandler", "paseJSON");
            return regeocodeAddress;
        }
    }

    private static ak j() {
        aj ajVarA = ai.a().a("regeo");
        if (ajVarA == null) {
            return null;
        }
        return (ak) ajVarA;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        return a(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.a
    public final ai$b d() {
        ak akVarJ = j();
        double dA = akVarJ != null ? akVarJ.a() : 0.0d;
        ai$b ai_b = new ai$b();
        ai_b.a = h() + a(false) + "language=" + ServiceSettings.getInstance().getLanguage();
        T t = ((a) this).b;
        if (t != 0 && ((RegeocodeQuery) t).getPoint() != null) {
            ai_b.b = new ak$a(((RegeocodeQuery) ((a) this).b).getPoint().getLatitude(), ((RegeocodeQuery) ((a) this).b).getPoint().getLongitude(), dA);
        }
        return ai_b;
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.a() + "/geocode/regeo?";
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }
}

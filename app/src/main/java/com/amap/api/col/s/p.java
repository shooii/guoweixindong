package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.geocoder.GeocodeAddress;
import com.amap.api.services.geocoder.GeocodeQuery;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p extends b<GeocodeQuery, ArrayList<GeocodeAddress>> {
    public p(Context context, GeocodeQuery geocodeQuery) {
        super(context, geocodeQuery);
    }

    private static ArrayList<GeocodeAddress> c(String str) throws AMapException {
        ArrayList<GeocodeAddress> arrayList = new ArrayList<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("count") && jSONObject.getInt("count") > 0) {
                return r.i(jSONObject);
            }
        } catch (JSONException e) {
            j.a(e, "GeocodingHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            j.a(e2, "GeocodingHandler", "paseJSONException");
        }
        return arrayList;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuffer stringBuffer = new StringBuffer("output=json&address=");
        stringBuffer.append(b.b(((GeocodeQuery) ((a) this).b).getLocationName()));
        String city = ((GeocodeQuery) ((a) this).b).getCity();
        if (!r.i(city)) {
            String strB = b.b(city);
            stringBuffer.append("&city=");
            stringBuffer.append(strB);
        }
        if (!r.i(((GeocodeQuery) ((a) this).b).getCountry())) {
            stringBuffer.append("&country=");
            stringBuffer.append(b.b(((GeocodeQuery) ((a) this).b).getCountry()));
        }
        stringBuffer.append("&key=" + br.f(((a) this).e));
        return stringBuffer.toString();
    }

    @Override // com.amap.api.col.s.a
    public final ai$b d() {
        ai$b ai_b = new ai$b();
        ai_b.a = h() + a_() + "language=" + ServiceSettings.getInstance().getLanguage();
        return ai_b;
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        return i.a() + "/geocode/geo?";
    }
}

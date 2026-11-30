package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItemV2;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.poisearch.PoiResultV2;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ac extends y<ag, PoiResultV2> {
    private int k;
    private boolean l;

    public ac(Context context, ag agVar) {
        super(context, agVar);
        this.k = 0;
        this.l = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String a(boolean z) {
        List<LatLonPoint> polyGonList;
        StringBuilder sb = new StringBuilder("output=json");
        T t = ((a) this).b;
        if (((ag) t).b != null) {
            if (((ag) t).b.getShape().equals("Bound")) {
                if (z) {
                    double dA = j.a(((ag) ((a) this).b).b.getCenter().getLongitude());
                    double dA2 = j.a(((ag) ((a) this).b).b.getCenter().getLatitude());
                    sb.append("&location=");
                    sb.append(dA + "," + dA2);
                }
                sb.append("&radius=");
                sb.append(((ag) ((a) this).b).b.getRange());
                sb.append("&sortrule=");
                sb.append(b(((ag) ((a) this).b).b.isDistanceSort()));
            } else {
                boolean zEquals = ((ag) ((a) this).b).b.getShape().equals("Rectangle");
                T t2 = ((a) this).b;
                if (zEquals) {
                    LatLonPoint lowerLeft = ((ag) t2).b.getLowerLeft();
                    LatLonPoint upperRight = ((ag) ((a) this).b).b.getUpperRight();
                    double dA3 = j.a(lowerLeft.getLatitude());
                    double dA4 = j.a(lowerLeft.getLongitude());
                    double dA5 = j.a(upperRight.getLatitude());
                    sb.append("&polygon=" + dA4 + "," + dA3 + ";" + j.a(upperRight.getLongitude()) + "," + dA5);
                } else if (((ag) t2).b.getShape().equals("Polygon") && (polyGonList = ((ag) ((a) this).b).b.getPolyGonList()) != null && polyGonList.size() > 0) {
                    sb.append("&polygon=" + j.a(polyGonList));
                }
            }
        }
        String city = ((ag) ((a) this).b).a.getCity();
        if (!y.c(city)) {
            String strB = b.b(city);
            sb.append("&region=");
            sb.append(strB);
        }
        String strB2 = b.b(((ag) ((a) this).b).a.getQueryString());
        if (!y.c(strB2)) {
            sb.append("&keywords=");
            sb.append(strB2);
        }
        sb.append("&page_size=");
        sb.append(((ag) ((a) this).b).a.getPageSize());
        sb.append("&page_num=");
        sb.append(((ag) ((a) this).b).a.getPageNum());
        String building = ((ag) ((a) this).b).a.getBuilding();
        if (building != null && building.trim().length() > 0) {
            sb.append("&building=");
            sb.append(((ag) ((a) this).b).a.getBuilding());
        }
        String strB3 = b.b(((ag) ((a) this).b).a.getCategory());
        if (!y.c(strB3)) {
            sb.append("&types=");
            sb.append(strB3);
        }
        String strA = y.a(((ag) ((a) this).b).a.getShowFields());
        if (strA != null) {
            sb.append("&show_fields=");
            sb.append(strA);
        }
        sb.append("&key=");
        sb.append(br.f(((a) this).e));
        if (((ag) ((a) this).b).a.getCityLimit()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        if (this.l) {
            if (((ag) ((a) this).b).a.isSpecial()) {
                sb.append("&special=1");
            } else {
                sb.append("&special=0");
            }
        }
        T t3 = ((a) this).b;
        if (((ag) t3).b == null && ((ag) t3).a.getLocation() != null) {
            sb.append("&sortrule=");
            sb.append(b(((ag) ((a) this).b).a.isDistanceSort()));
            double dA6 = j.a(((ag) ((a) this).b).a.getLocation().getLongitude());
            double dA7 = j.a(((ag) ((a) this).b).a.getLocation().getLatitude());
            sb.append("&location=");
            sb.append(dA6 + "," + dA7);
        }
        return sb.toString();
    }

    private static String b(boolean z) {
        return z ? "distance" : "weight";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PoiResultV2 e(String str) throws AMapException {
        ArrayList<PoiItemV2> arrayList = new ArrayList<>();
        if (str == null) {
            T t = ((a) this).b;
            return PoiResultV2.createPagedResult(((ag) t).a, ((ag) t).b, this.k, arrayList);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.k = jSONObject.optInt("count");
            arrayList = r.d(jSONObject);
        } catch (JSONException e) {
            j.a(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
        } catch (Exception e2) {
            j.a(e2, "PoiSearchKeywordHandler", "paseJSONException");
        }
        T t2 = ((a) this).b;
        return PoiResultV2.createPagedResult(((ag) t2).a, ((ag) t2).b, this.k, arrayList);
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
        ai$b ai_b = new ai$b();
        if (!this.l) {
            ai_b.a = h() + a_() + "language=" + ServiceSettings.getInstance().getLanguage();
            return ai_b;
        }
        ak akVarJ = j();
        double dA = akVarJ != null ? akVarJ.a() : 0.0d;
        ai_b.a = h() + a(false) + "language=" + ServiceSettings.getInstance().getLanguage();
        if (((ag) ((a) this).b).b.getShape().equals("Bound")) {
            ai_b.b = new ak$a(j.a(((ag) ((a) this).b).b.getCenter().getLatitude()), j.a(((ag) ((a) this).b).b.getCenter().getLongitude()), dA);
        }
        return ai_b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.dm
    public final String h() {
        String str = i.c() + "/place";
        T t = ((a) this).b;
        if (((ag) t).b == null) {
            return str.concat("/text?");
        }
        if (!((ag) t).b.getShape().equals("Bound")) {
            return (((ag) ((a) this).b).b.getShape().equals("Rectangle") || ((ag) ((a) this).b).b.getShape().equals("Polygon")) ? str.concat("/polygon?") : str;
        }
        String strConcat = str.concat("/around?");
        this.l = true;
        return strConcat;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) throws AMapException {
        return e(str);
    }
}

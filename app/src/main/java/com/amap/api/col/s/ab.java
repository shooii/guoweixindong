package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.core.PoiItem;
import com.amap.api.services.core.ServiceSettings;
import com.amap.api.services.core.SuggestionCity;
import com.amap.api.services.poisearch.PoiResult;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ab extends y<af, PoiResult> {
    private int k;
    private boolean l;
    private List<String> m;
    private List<SuggestionCity> n;

    public ab(Context context, af afVar) {
        super(context, afVar);
        this.k = 0;
        this.l = false;
        this.m = new ArrayList();
        this.n = new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String a(boolean z) {
        List<LatLonPoint> polyGonList;
        StringBuilder sb = new StringBuilder("output=json");
        T t = ((a) this).b;
        if (((af) t).b != null) {
            if (((af) t).b.getShape().equals("Bound")) {
                if (z) {
                    double dA = j.a(((af) ((a) this).b).b.getCenter().getLongitude());
                    double dA2 = j.a(((af) ((a) this).b).b.getCenter().getLatitude());
                    sb.append("&location=");
                    sb.append(dA + "," + dA2);
                }
                sb.append("&radius=");
                sb.append(((af) ((a) this).b).b.getRange());
                sb.append("&sortrule=");
                sb.append(b(((af) ((a) this).b).b.isDistanceSort()));
            } else {
                boolean zEquals = ((af) ((a) this).b).b.getShape().equals("Rectangle");
                T t2 = ((a) this).b;
                if (zEquals) {
                    LatLonPoint lowerLeft = ((af) t2).b.getLowerLeft();
                    LatLonPoint upperRight = ((af) ((a) this).b).b.getUpperRight();
                    double dA3 = j.a(lowerLeft.getLatitude());
                    double dA4 = j.a(lowerLeft.getLongitude());
                    double dA5 = j.a(upperRight.getLatitude());
                    sb.append("&polygon=" + dA4 + "," + dA3 + ";" + j.a(upperRight.getLongitude()) + "," + dA5);
                } else if (((af) t2).b.getShape().equals("Polygon") && (polyGonList = ((af) ((a) this).b).b.getPolyGonList()) != null && polyGonList.size() > 0) {
                    sb.append("&polygon=" + j.a(polyGonList));
                }
            }
        }
        String city = ((af) ((a) this).b).a.getCity();
        if (!y.c(city)) {
            String strB = b.b(city);
            sb.append("&city=");
            sb.append(strB);
        }
        String strB2 = b.b(((af) ((a) this).b).a.getQueryString());
        if (!y.c(strB2)) {
            sb.append("&keywords=");
            sb.append(strB2);
        }
        sb.append("&offset=");
        sb.append(((af) ((a) this).b).a.getPageSize());
        sb.append("&page=");
        sb.append(((af) ((a) this).b).a.getPageNum());
        String building = ((af) ((a) this).b).a.getBuilding();
        if (building != null && building.trim().length() > 0) {
            sb.append("&building=");
            sb.append(((af) ((a) this).b).a.getBuilding());
        }
        String strB3 = b.b(((af) ((a) this).b).a.getCategory());
        if (!y.c(strB3)) {
            sb.append("&types=");
            sb.append(strB3);
        }
        if (y.c(((af) ((a) this).b).a.getExtensions())) {
            sb.append("&extensions=base");
        } else {
            sb.append("&extensions=");
            sb.append(((af) ((a) this).b).a.getExtensions());
        }
        sb.append("&key=");
        sb.append(br.f(((a) this).e));
        if (((af) ((a) this).b).a.getCityLimit()) {
            sb.append("&citylimit=true");
        } else {
            sb.append("&citylimit=false");
        }
        if (((af) ((a) this).b).a.isRequireSubPois()) {
            sb.append("&children=1");
        } else {
            sb.append("&children=0");
        }
        if (this.l) {
            if (((af) ((a) this).b).a.isSpecial()) {
                sb.append("&special=1");
            } else {
                sb.append("&special=0");
            }
        }
        T t3 = ((a) this).b;
        if (((af) t3).b == null && ((af) t3).a.getLocation() != null) {
            sb.append("&sortrule=");
            sb.append(b(((af) ((a) this).b).a.isDistanceSort()));
            double dA6 = j.a(((af) ((a) this).b).a.getLocation().getLongitude());
            double dA7 = j.a(((af) ((a) this).b).a.getLocation().getLatitude());
            sb.append("&location=");
            sb.append(dA6 + "," + dA7);
        }
        return sb.toString();
    }

    private static String b(boolean z) {
        return z ? "distance" : "weight";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private PoiResult e(String str) throws AMapException {
        ArrayList<PoiItem> arrayList = new ArrayList<>();
        if (str == null) {
            T t = ((a) this).b;
            return PoiResult.createPagedResult(((af) t).a, ((af) t).b, this.m, this.n, ((af) t).a.getPageSize(), this.k, arrayList);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.k = jSONObject.optInt("count");
            ArrayList<PoiItem> arrayListC = r.c(jSONObject);
            try {
                if (!jSONObject.has("suggestion")) {
                    T t2 = ((a) this).b;
                    return PoiResult.createPagedResult(((af) t2).a, ((af) t2).b, this.m, this.n, ((af) t2).a.getPageSize(), this.k, arrayListC);
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suggestion");
                if (jSONObjectOptJSONObject == null) {
                    T t3 = ((a) this).b;
                    return PoiResult.createPagedResult(((af) t3).a, ((af) t3).b, this.m, this.n, ((af) t3).a.getPageSize(), this.k, arrayListC);
                }
                this.n = r.a(jSONObjectOptJSONObject);
                this.m = r.b(jSONObjectOptJSONObject);
                T t4 = ((a) this).b;
                return PoiResult.createPagedResult(((af) t4).a, ((af) t4).b, this.m, this.n, ((af) t4).a.getPageSize(), this.k, arrayListC);
            } catch (JSONException e) {
                e = e;
                arrayList = arrayListC;
                j.a(e, "PoiSearchKeywordHandler", "paseJSONJSONException");
                arrayListC = arrayList;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayListC;
                j.a(e, "PoiSearchKeywordHandler", "paseJSONException");
                arrayListC = arrayList;
            }
        } catch (JSONException e3) {
            e = e3;
        } catch (Exception e4) {
            e = e4;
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
        ai$b ai_b = new ai$b();
        if (!this.l) {
            ai_b.a = h() + a_() + "language=" + ServiceSettings.getInstance().getLanguage();
            return ai_b;
        }
        ak akVarJ = j();
        double dA = akVarJ != null ? akVarJ.a() : 0.0d;
        ai_b.a = h() + a(false) + "language=" + ServiceSettings.getInstance().getLanguage();
        if (((af) ((a) this).b).b.getShape().equals("Bound")) {
            ai_b.b = new ak$a(j.a(((af) ((a) this).b).b.getCenter().getLatitude()), j.a(((af) ((a) this).b).b.getCenter().getLongitude()), dA);
        }
        return ai_b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.dm
    public final String h() {
        String str = i.a() + "/place";
        T t = ((a) this).b;
        if (((af) t).b == null) {
            return str.concat("/text?");
        }
        if (!((af) t).b.getShape().equals("Bound")) {
            return (((af) ((a) this).b).b.getShape().equals("Rectangle") || ((af) ((a) this).b).b.getShape().equals("Polygon")) ? str.concat("/polygon?") : str;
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

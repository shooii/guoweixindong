package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.busline.BusLineQuery;
import com.amap.api.services.busline.BusLineQuery$SearchType;
import com.amap.api.services.busline.BusLineResult;
import com.amap.api.services.busline.BusStationQuery;
import com.amap.api.services.busline.BusStationResult;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.SuggestionCity;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e<T> extends b<T, Object> {
    private int k;
    private List<String> l;
    private List<SuggestionCity> m;

    public e(Context context, T t) {
        super(context, t);
        this.k = 0;
        this.l = new ArrayList();
        this.m = new ArrayList();
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final Object a(String str) throws AMapException {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("suggestion");
            if (jSONObjectOptJSONObject != null) {
                this.m = r.a(jSONObjectOptJSONObject);
                this.l = r.b(jSONObjectOptJSONObject);
            }
            this.k = jSONObject.optInt("count");
            if (((a) this).b instanceof BusLineQuery) {
                return BusLineResult.createPagedResult((BusLineQuery) ((a) this).b, this.k, this.m, this.l, r.h(jSONObject));
            }
            return BusStationResult.createPagedResult((BusStationQuery) ((a) this).b, this.k, this.m, this.l, r.g(jSONObject));
        } catch (Exception e) {
            j.a(e, "BusSearchServerHandler", "paseJSON");
            return null;
        }
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        StringBuilder sb = new StringBuilder("output=json");
        T t = ((a) this).b;
        if (t instanceof BusLineQuery) {
            BusLineQuery busLineQuery = (BusLineQuery) t;
            if (TextUtils.isEmpty(busLineQuery.getExtensions())) {
                sb.append("&extensions=base");
            } else {
                sb.append("&extensions=");
                sb.append(busLineQuery.getExtensions());
            }
            if (busLineQuery.getCategory() == BusLineQuery$SearchType.BY_LINE_ID) {
                sb.append("&id=");
                sb.append(b.b(((BusLineQuery) ((a) this).b).getQueryString()));
            } else {
                String city = busLineQuery.getCity();
                if (!r.i(city)) {
                    String strB = b.b(city);
                    sb.append("&city=");
                    sb.append(strB);
                }
                sb.append("&keywords=" + b.b(busLineQuery.getQueryString()));
                sb.append("&offset=" + busLineQuery.getPageSize());
                sb.append("&page=" + busLineQuery.getPageNumber());
            }
        } else {
            BusStationQuery busStationQuery = (BusStationQuery) t;
            String city2 = busStationQuery.getCity();
            if (!r.i(city2)) {
                String strB2 = b.b(city2);
                sb.append("&city=");
                sb.append(strB2);
            }
            sb.append("&keywords=" + b.b(busStationQuery.getQueryString()));
            sb.append("&offset=" + busStationQuery.getPageSize());
            sb.append("&page=" + busStationQuery.getPageNumber());
        }
        sb.append("&key=" + br.f(((a) this).e));
        return sb.toString();
    }

    @Override // com.amap.api.col.s.dm
    public final String h() {
        String str;
        T t = ((a) this).b;
        if (!(t instanceof BusLineQuery)) {
            str = "stopname";
        } else if (((BusLineQuery) t).getCategory() == BusLineQuery$SearchType.BY_LINE_ID) {
            str = "lineid";
        } else {
            str = ((BusLineQuery) ((a) this).b).getCategory() == BusLineQuery$SearchType.BY_LINE_NAME ? "linename" : "";
        }
        return i.a() + "/bus/" + str + "?";
    }
}

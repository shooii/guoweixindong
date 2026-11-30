package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.cloud.CloudResult;
import com.amap.api.services.cloud.CloudSearch$Query;
import com.amap.api.services.cloud.CloudSearch$SearchBound;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.amap.api.services.district.DistrictSearchQuery;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h extends f<CloudSearch$Query, CloudResult> {
    private int k;

    public h(Context context, CloudSearch$Query cloudSearch$Query) {
        super(context, cloudSearch$Query);
        this.k = 0;
    }

    private static String a(Map<String, String> map) {
        return g(b(map));
    }

    private static String b(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (Map$Entry<String, String> map$Entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(map$Entry.getKey());
            sb.append("=");
            sb.append(map$Entry.getValue());
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private CloudResult c(String str) throws AMapException {
        ArrayList<CloudItem> arrayListD = null;
        if (str == null || str.equals("")) {
            T t = ((a) this).b;
            return CloudResult.createPagedResult((CloudSearch$Query) t, this.k, ((CloudSearch$Query) t).getBound(), ((CloudSearch$Query) ((a) this).b).getPageSize(), null);
        }
        try {
            arrayListD = d(new JSONObject(str));
        } catch (JSONException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        T t2 = ((a) this).b;
        return CloudResult.createPagedResult((CloudSearch$Query) t2, this.k, ((CloudSearch$Query) t2).getBound(), ((CloudSearch$Query) ((a) this).b).getPageSize(), arrayListD);
    }

    private ArrayList<CloudItem> d(JSONObject jSONObject) throws JSONException {
        ArrayList<CloudItem> arrayList = new ArrayList<>();
        JSONArray jSONArrayA = f.a(jSONObject);
        if (jSONArrayA != null) {
            this.k = f.b(jSONObject);
            for (int i = 0; i < jSONArrayA.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayA.optJSONObject(i);
                CloudItemDetail cloudItemDetailC = f.c(jSONObjectOptJSONObject);
                f.a(cloudItemDetailC, jSONObjectOptJSONObject);
                arrayList.add(cloudItemDetailC);
            }
        }
        return arrayList;
    }

    private static String f(String str) {
        return str != null ? str.replace("%26%26", "&&") : str;
    }

    private static String g(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            str = e(str);
            String[] strArrSplit = str.split("&");
            Arrays.sort(strArrSplit);
            StringBuffer stringBuffer = new StringBuffer();
            for (String str2 : strArrSplit) {
                stringBuffer.append(str2);
                stringBuffer.append("&");
            }
            String strF = f(stringBuffer.toString());
            return strF.length() > 1 ? (String) strF.subSequence(0, strF.length() - 1) : str;
        } catch (Throwable th) {
            cp.a(th, "ut", "sPa");
            return str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String j() {
        return ((CloudSearch$Query) ((a) this).b).getSortingrules() != null ? ((CloudSearch$Query) ((a) this).b).getSortingrules().toString() : "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String z() {
        StringBuffer stringBuffer = new StringBuffer();
        String filterString = ((CloudSearch$Query) ((a) this).b).getFilterString();
        String filterNumString = ((CloudSearch$Query) ((a) this).b).getFilterNumString();
        stringBuffer.append(filterString);
        if (!j.a(filterString) && !j.a(filterNumString)) {
            stringBuffer.append("&&");
        }
        stringBuffer.append(filterNumString);
        return stringBuffer.toString();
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
        hashtable.put("output", "json");
        if (((CloudSearch$Query) ((a) this).b).getBound() != null) {
            boolean zEquals = ((CloudSearch$Query) ((a) this).b).getBound().getShape().equals("Bound");
            T t = ((a) this).b;
            if (zEquals) {
                hashtable.put("center", j.a(((CloudSearch$Query) t).getBound().getCenter().getLongitude()) + "," + j.a(((CloudSearch$Query) ((a) this).b).getBound().getCenter().getLatitude()));
                StringBuilder sb = new StringBuilder();
                sb.append(((CloudSearch$Query) ((a) this).b).getBound().getRange());
                hashtable.put("radius", sb.toString());
            } else {
                boolean zEquals2 = ((CloudSearch$Query) t).getBound().getShape().equals("Rectangle");
                T t2 = ((a) this).b;
                if (zEquals2) {
                    LatLonPoint lowerLeft = ((CloudSearch$Query) t2).getBound().getLowerLeft();
                    LatLonPoint upperRight = ((CloudSearch$Query) ((a) this).b).getBound().getUpperRight();
                    double dA = j.a(lowerLeft.getLatitude());
                    double dA2 = j.a(lowerLeft.getLongitude());
                    double dA3 = j.a(upperRight.getLatitude());
                    hashtable.put("polygon", dA2 + "," + dA + ";" + j.a(upperRight.getLongitude()) + "," + dA3);
                } else {
                    boolean zEquals3 = ((CloudSearch$Query) t2).getBound().getShape().equals("Polygon");
                    T t3 = ((a) this).b;
                    if (zEquals3) {
                        List<LatLonPoint> polyGonList = ((CloudSearch$Query) t3).getBound().getPolyGonList();
                        if (polyGonList != null && polyGonList.size() > 0) {
                            hashtable.put("polygon", j.a(polyGonList, ";"));
                        }
                    } else if (((CloudSearch$Query) t3).getBound().getShape().equals(CloudSearch$SearchBound.LOCAL_SHAPE)) {
                        hashtable.put(DistrictSearchQuery.KEYWORDS_CITY, ((CloudSearch$Query) ((a) this).b).getBound().getCity());
                    }
                }
            }
        }
        hashtable.put("layerId", ((CloudSearch$Query) ((a) this).b).getTableID());
        if (!j.a(j())) {
            hashtable.put("sortrule", j());
        }
        String strZ = z();
        if (!j.a(strZ)) {
            hashtable.put("filter", strZ);
        }
        String queryString = ((CloudSearch$Query) ((a) this).b).getQueryString();
        if (queryString == null || "".equals(queryString)) {
            hashtable.put("keywords", "");
        } else {
            hashtable.put("keywords", queryString);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(((CloudSearch$Query) ((a) this).b).getPageSize());
        hashtable.put("pageSize", sb2.toString());
        StringBuilder sb3 = new StringBuilder();
        sb3.append(((CloudSearch$Query) ((a) this).b).getPageNum());
        hashtable.put("pageNum", sb3.toString());
        String strA = bu.a();
        String strA2 = bu.a(((a) this).e, strA, a(hashtable));
        hashtable.put("ts", strA);
        hashtable.put("scode", strA2);
        return hashtable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.dm
    public final String h() {
        String str = i.e() + "/datasearch";
        String shape = ((CloudSearch$Query) ((a) this).b).getBound().getShape();
        if (shape.equals("Bound")) {
            return str.concat("/around");
        }
        if (shape.equals("Polygon") || shape.equals("Rectangle")) {
            return str.concat("/polygon");
        }
        return shape.equals(CloudSearch$SearchBound.LOCAL_SHAPE) ? str.concat("/local") : str;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) throws AMapException {
        return c(str);
    }

    private static String e(String str) {
        return str != null ? str.replace("&&", "%26%26") : str;
    }
}

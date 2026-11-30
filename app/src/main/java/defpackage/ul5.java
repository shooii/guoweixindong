package defpackage;

import android.os.Bundle;
import com.amap.api.fence.DistrictItem;
import com.amap.api.fence.GeoFence;
import com.amap.api.fence.PoiItem;
import com.amap.api.location.DPoint;
import com.umeng.analytics.pro.cl;
import com.umeng.analytics.pro.g;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ul5 {
    public static long a;

    public static double a(DPoint dPoint, DPoint dPoint2, DPoint dPoint3) {
        double longitude;
        double latitude;
        double longitude2 = dPoint.getLongitude() - dPoint2.getLongitude();
        double latitude2 = dPoint.getLatitude() - dPoint2.getLatitude();
        double longitude3 = dPoint3.getLongitude() - dPoint2.getLongitude();
        double latitude3 = dPoint3.getLatitude() - dPoint2.getLatitude();
        double d = ((longitude2 * longitude3) + (latitude2 * latitude3)) / ((longitude3 * longitude3) + (latitude3 * latitude3));
        boolean z = dPoint2.getLongitude() == dPoint3.getLongitude() && dPoint2.getLatitude() == dPoint3.getLatitude();
        if (d < 0.0d || z) {
            longitude = dPoint2.getLongitude();
            latitude = dPoint2.getLatitude();
        } else if (d > 1.0d) {
            longitude = dPoint3.getLongitude();
            latitude = dPoint3.getLatitude();
        } else {
            double longitude4 = dPoint2.getLongitude() + (longitude3 * d);
            latitude = dPoint2.getLatitude() + (d * latitude3);
            longitude = longitude4;
        }
        return gq5.d(new DPoint(dPoint.getLatitude(), dPoint.getLongitude()), new DPoint(latitude, longitude));
    }

    public static int b(String str, List list, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObject = new JSONObject(str);
            char c = 0;
            int iOptInt = jSONObject.optInt(cl.i, 0);
            int iOptInt2 = jSONObject.optInt("infocode", 0);
            if (iOptInt == 1 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("pois")) != null) {
                int i = 0;
                while (i < jSONArrayOptJSONArray.length()) {
                    GeoFence geoFence = new GeoFence();
                    PoiItem poiItem = new PoiItem();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    poiItem.setPoiId(jSONObject2.optString("id"));
                    poiItem.setPoiName(jSONObject2.optString("name"));
                    poiItem.setPoiType(jSONObject2.optString(g.y));
                    poiItem.setTypeCode(jSONObject2.optString("typecode"));
                    poiItem.setAddress(jSONObject2.optString("address"));
                    String strOptString = jSONObject2.optString("location");
                    if (strOptString != null) {
                        String[] strArrSplit = strOptString.split(",");
                        poiItem.setLongitude(Double.parseDouble(strArrSplit[c]));
                        poiItem.setLatitude(Double.parseDouble(strArrSplit[1]));
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        DPoint dPoint = new DPoint(poiItem.getLatitude(), poiItem.getLongitude());
                        arrayList2.add(dPoint);
                        arrayList.add(arrayList2);
                        geoFence.setPointList(arrayList);
                        geoFence.setCenter(dPoint);
                    }
                    poiItem.setTel(jSONObject2.optString("tel"));
                    poiItem.setProvince(jSONObject2.optString("pname"));
                    poiItem.setCity(jSONObject2.optString("cityname"));
                    poiItem.setAdname(jSONObject2.optString("adname"));
                    geoFence.setPoiItem(poiItem);
                    StringBuilder sb = new StringBuilder();
                    sb.append(c());
                    geoFence.setFenceId(sb.toString());
                    if (bundle != null) {
                        geoFence.setCustomId(bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID));
                        geoFence.setPendingIntentAction(bundle.getString("pendingIntentAction"));
                        geoFence.setType(2);
                        geoFence.setRadius(bundle.getFloat("fenceRadius"));
                        geoFence.setExpiration(bundle.getLong("expiration"));
                        geoFence.setActivatesAction(bundle.getInt("activatesAction", 1));
                    }
                    if (list != null) {
                        list.add(geoFence);
                    }
                    i++;
                    iOptInt2 = iOptInt2;
                    c = 0;
                }
            }
            return iOptInt2;
        } catch (Throwable unused) {
            return 5;
        }
    }

    public static synchronized long c() {
        long jB;
        try {
            jB = gq5.B();
            long j = a;
            if (jB > j) {
                a = jB;
            } else {
                jB = 1 + j;
                a = jB;
            }
        } catch (Throwable th) {
            throw th;
        }
        return jB;
    }

    public static int e(String str, List list, Bundle bundle) {
        return b(str, list, bundle);
    }

    public final List d(List list, float f) {
        if (list == null) {
            return null;
        }
        if (list.size() <= 2) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        DPoint dPoint = (DPoint) list.get(0);
        DPoint dPoint2 = (DPoint) list.get(list.size() - 1);
        double d = 0.0d;
        int i = 0;
        for (int i2 = 1; i2 < list.size() - 1; i2++) {
            double dA = a((DPoint) list.get(i2), dPoint, dPoint2);
            if (dA > d) {
                i = i2;
                d = dA;
            }
        }
        if (d < f) {
            arrayList.add(dPoint);
            arrayList.add(dPoint2);
            return arrayList;
        }
        List listD = d(list.subList(0, i + 1), f);
        List listD2 = d(list.subList(i, list.size()), f);
        arrayList.addAll(listD);
        arrayList.remove(arrayList.size() - 1);
        arrayList.addAll(listD2);
        return arrayList;
    }

    public final int f(String str, List list, Bundle bundle) {
        JSONArray jSONArrayOptJSONArray;
        String str2;
        String str3;
        float f;
        long j;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = 0;
            int iOptInt = jSONObject.optInt(cl.i, 0);
            int iOptInt2 = jSONObject.optInt("infocode", 0);
            String string = bundle.getString(GeoFence.BUNDLE_KEY_CUSTOMID);
            String string2 = bundle.getString("pendingIntentAction");
            float f2 = bundle.getFloat("fenceRadius");
            long j2 = bundle.getLong("expiration");
            int i2 = 1;
            int i3 = bundle.getInt("activatesAction", 1);
            if (iOptInt == 1 && (jSONArrayOptJSONArray = jSONObject.optJSONArray("districts")) != null) {
                int i4 = 0;
                while (i4 < jSONArrayOptJSONArray.length()) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    GeoFence geoFence = new GeoFence();
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i4);
                    String strOptString = jSONObject2.optString("citycode");
                    int i5 = i;
                    String strOptString2 = jSONObject2.optString("adcode");
                    int i6 = i2;
                    String strOptString3 = jSONObject2.optString("name");
                    JSONArray jSONArray = jSONArrayOptJSONArray;
                    String string3 = jSONObject2.getString("center");
                    int i7 = i4;
                    DPoint dPoint = new DPoint();
                    int i8 = iOptInt2;
                    if (string3 != null) {
                        String[] strArrSplit = string3.split(",");
                        dPoint.setLatitude(Double.parseDouble(strArrSplit[i6]));
                        dPoint.setLongitude(Double.parseDouble(strArrSplit[i5]));
                        geoFence.setCenter(dPoint);
                    }
                    geoFence.setCustomId(string);
                    geoFence.setPendingIntentAction(string2);
                    geoFence.setType(3);
                    geoFence.setRadius(f2);
                    geoFence.setExpiration(j2);
                    geoFence.setActivatesAction(i3);
                    StringBuilder sb = new StringBuilder();
                    sb.append(c());
                    geoFence.setFenceId(sb.toString());
                    String strOptString4 = jSONObject2.optString("polyline");
                    if (strOptString4 != null) {
                        String[] strArrSplit2 = strOptString4.split("\\|");
                        int length = strArrSplit2.length;
                        float fMax = Float.MIN_VALUE;
                        float fMin = Float.MAX_VALUE;
                        int i9 = i5;
                        while (i9 < length) {
                            int i10 = i9;
                            String str4 = strArrSplit2[i10];
                            String[] strArr = strArrSplit2;
                            DistrictItem districtItem = new DistrictItem();
                            String str5 = string;
                            List<DPoint> arrayList3 = new ArrayList<>();
                            districtItem.setCitycode(strOptString);
                            districtItem.setAdcode(strOptString2);
                            String str6 = strOptString2;
                            String str7 = strOptString3;
                            districtItem.setDistrictName(str7);
                            strOptString3 = str7;
                            String[] strArrSplit3 = str4.split(";");
                            int i11 = i5;
                            String str8 = string2;
                            while (i11 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i11].split(",");
                                String[] strArr2 = strArrSplit3;
                                int i12 = i11;
                                int i13 = i6;
                                if (strArrSplit4.length > i13) {
                                    arrayList3.add(new DPoint(Double.parseDouble(strArrSplit4[i13]), Double.parseDouble(strArrSplit4[i5])));
                                }
                                i11 = i12 + 1;
                                strArrSplit3 = strArr2;
                                f2 = f2;
                                j2 = j2;
                                i6 = 1;
                            }
                            float f3 = f2;
                            long j3 = j2;
                            if (arrayList3.size() > 100.0f) {
                                arrayList3 = d(arrayList3, 100.0f);
                            }
                            arrayList2.add(arrayList3);
                            districtItem.setPolyline(arrayList3);
                            ArrayList arrayList4 = arrayList;
                            arrayList4.add(districtItem);
                            fMax = Math.max(fMax, aj5.A(dPoint, arrayList3));
                            fMin = Math.min(fMin, aj5.b(dPoint, arrayList3));
                            i9 = i10 + 1;
                            arrayList = arrayList4;
                            strArrSplit2 = strArr;
                            string = str5;
                            strOptString2 = str6;
                            string2 = str8;
                            f2 = f3;
                            j2 = j3;
                            i6 = 1;
                        }
                        str2 = string;
                        str3 = string2;
                        f = f2;
                        j = j2;
                        geoFence.setMaxDis2Center(fMax);
                        geoFence.setMinDis2Center(fMin);
                        geoFence.setDistrictItemList(arrayList);
                        geoFence.setPointList(arrayList2);
                        list.add(geoFence);
                    } else {
                        str2 = string;
                        str3 = string2;
                        f = f2;
                        j = j2;
                    }
                    i4 = i7 + 1;
                    i = i5;
                    jSONArrayOptJSONArray = jSONArray;
                    iOptInt2 = i8;
                    i3 = i3;
                    string = str2;
                    string2 = str3;
                    f2 = f;
                    j2 = j;
                    i2 = 1;
                }
            }
            return iOptInt2;
        } catch (Throwable unused) {
            return 5;
        }
    }
}

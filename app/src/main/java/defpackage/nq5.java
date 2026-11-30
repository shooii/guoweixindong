package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClient;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationClientOption$AMapLocationMode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.g;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class nq5 {
    public Context b;
    public WebView d;
    public nq5$b h;
    public Object a = new Object();
    public AMapLocationClient c = null;
    public String e = "AMap.Geolocation.cbk";
    public AMapLocationClientOption f = null;
    public volatile boolean g = false;

    public nq5(Context context, WebView webView) {
        this.d = null;
        this.h = null;
        this.b = context.getApplicationContext();
        this.d = webView;
        this.h = new nq5$b(this);
    }

    public static /* synthetic */ String a(AMapLocation aMapLocation) {
        return e(aMapLocation);
    }

    public static /* synthetic */ void c(nq5 nq5Var, String str) {
        nq5Var.g(str);
    }

    public static String e(AMapLocation aMapLocation) {
        String locationDetail;
        JSONObject jSONObject = new JSONObject();
        String str = "errorInfo";
        try {
            if (aMapLocation != null) {
                if (aMapLocation.getErrorCode() == 0) {
                    jSONObject.put("errorCode", 0);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("x", aMapLocation.getLongitude());
                    jSONObject2.put("y", aMapLocation.getLatitude());
                    jSONObject2.put("precision", aMapLocation.getAccuracy());
                    jSONObject2.put(g.y, aMapLocation.getLocationType());
                    jSONObject2.put(bv.O, aMapLocation.getCountry());
                    jSONObject2.put("province", aMapLocation.getProvince());
                    jSONObject2.put("city", aMapLocation.getCity());
                    jSONObject2.put("cityCode", aMapLocation.getCityCode());
                    jSONObject2.put("district", aMapLocation.getDistrict());
                    jSONObject2.put("adCode", aMapLocation.getAdCode());
                    jSONObject2.put("street", aMapLocation.getStreet());
                    jSONObject2.put("streetNum", aMapLocation.getStreetNum());
                    jSONObject2.put("floor", aMapLocation.getFloor());
                    jSONObject2.put("address", aMapLocation.getAddress());
                    jSONObject.put("result", jSONObject2);
                } else {
                    jSONObject.put("errorCode", aMapLocation.getErrorCode());
                    jSONObject.put("errorInfo", aMapLocation.getErrorInfo());
                    str = "locationDetail";
                    locationDetail = aMapLocation.getLocationDetail();
                }
                return jSONObject.toString();
            }
            jSONObject.put("errorCode", -1);
            locationDetail = "unknownError";
            jSONObject.put(str, locationDetail);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public static /* synthetic */ boolean h(nq5 nq5Var) {
        return nq5Var.g;
    }

    public final void b() {
        if (this.d == null || this.b == null || this.g) {
            return;
        }
        try {
            this.d.getSettings().setJavaScriptEnabled(true);
            this.d.addJavascriptInterface(this, "AMapAndroidLoc");
            if (!TextUtils.isEmpty(this.d.getUrl())) {
                this.d.reload();
            }
            if (this.c == null) {
                AMapLocationClient aMapLocationClient = new AMapLocationClient(this.b);
                this.c = aMapLocationClient;
                aMapLocationClient.setLocationListener(this.h);
            }
            this.g = true;
        } catch (Throwable unused) {
        }
    }

    public final void d(String str) {
        boolean z;
        boolean z2;
        if (this.f == null) {
            this.f = new AMapLocationClientOption();
        }
        int iOptInt = 5;
        long jOptLong = 30000;
        boolean z3 = false;
        try {
            JSONObject jSONObject = new JSONObject(str);
            jOptLong = jSONObject.optLong(RemoteMessageConst.TO, 30000L);
            z2 = jSONObject.optInt("useGPS", 1) == 1;
            try {
                z3 = jSONObject.optInt("watch", 0) == 1;
                iOptInt = jSONObject.optInt("interval", 5);
                String strOptString = jSONObject.optString("callback", null);
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = "AMap.Geolocation.cbk";
                }
                this.e = strOptString;
            } catch (Throwable unused) {
                boolean z4 = z3;
                z3 = z2;
                z = z4;
                boolean z5 = z3;
                z3 = z;
                z2 = z5;
            }
        } catch (Throwable unused2) {
            z = false;
        }
        try {
            this.f.setHttpTimeOut(jOptLong);
            this.f.setLocationMode(z2 ? AMapLocationClientOption$AMapLocationMode.Hight_Accuracy : AMapLocationClientOption$AMapLocationMode.Battery_Saving);
            this.f.setOnceLocation(!z3);
            if (z3) {
                this.f.setInterval(iOptInt * 1000);
            }
        } catch (Throwable unused3) {
        }
    }

    public final void f() {
        synchronized (this.a) {
            try {
                this.g = false;
                AMapLocationClient aMapLocationClient = this.c;
                if (aMapLocationClient != null) {
                    aMapLocationClient.unRegisterLocationListener(this.h);
                    this.c.stopLocation();
                    this.c.onDestroy();
                    this.c = null;
                }
                this.f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(String str) {
        try {
            WebView webView = this.d;
            if (webView != null) {
                webView.evaluateJavascript("javascript:" + this.e + "('" + str + "')", new nq5$a(this));
            }
        } catch (Throwable th) {
            xp5.h(th, "H5LocationClient", "callbackJs()");
        }
    }

    @JavascriptInterface
    public final void getLocation(String str) {
        synchronized (this.a) {
            try {
                if (this.g) {
                    d(str);
                    AMapLocationClient aMapLocationClient = this.c;
                    if (aMapLocationClient != null) {
                        aMapLocationClient.setLocationOption(this.f);
                        this.c.stopLocation();
                        this.c.startLocation();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @JavascriptInterface
    public final void stopLocation() {
        AMapLocationClient aMapLocationClient;
        if (this.g && (aMapLocationClient = this.c) != null) {
            aMapLocationClient.stopLocation();
        }
    }
}

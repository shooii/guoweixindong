package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings$Secure;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationClientOption$AMapLocationMode;
import com.amap.api.location.AMapLocationClientOption$GeoLanguage;
import com.amap.api.location.DPoint;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.umeng.analytics.pro.g;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class jq5 {
    public static String r = "CoarseLocation";
    public static long s = 0;
    public static boolean t = false;
    public static boolean u = false;
    public static boolean v = false;
    public static boolean w = false;
    public static volatile AMapLocation x;
    public xo5 d;
    public Handler h;
    public Context i;
    public LocationManager l;
    public AMapLocationClientOption m;
    public long a = 0;
    public boolean b = false;
    public int c = 0;
    public int e = 240;
    public int f = 80;
    public int g = 0;
    public long j = 0;
    public int k = 0;
    public Object n = new Object();
    public boolean o = true;
    public AMapLocationClientOption$GeoLanguage p = AMapLocationClientOption$GeoLanguage.DEFAULT;
    public LocationListener q = null;

    public jq5(Context context, Handler handler) {
        this.d = null;
        this.i = context;
        this.h = handler;
        try {
            this.l = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            xp5.h(th, r, "<init>");
        }
        this.d = new xo5();
    }

    public static void B(AMapLocation aMapLocation) {
        if (gq5.q(aMapLocation) && wp5.J()) {
            long time = aMapLocation.getTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jC = yp5.c(time, jCurrentTimeMillis, wp5.K());
            if (jC != time) {
                aMapLocation.setTime(jC);
                dq5.b(time, jCurrentTimeMillis);
            }
        }
    }

    public static yo5 a(int i, String str) {
        yo5 yo5Var = new yo5("");
        yo5Var.setErrorCode(i);
        yo5Var.setLocationDetail(str);
        return yo5Var;
    }

    public static /* synthetic */ void j(jq5 jq5Var) {
        jq5Var.A();
    }

    public static /* synthetic */ void k(jq5 jq5Var, int i) {
        jq5Var.c(i);
    }

    public static /* synthetic */ void l(jq5 jq5Var, Location location) {
        jq5Var.e(location);
    }

    public static boolean m(LocationManager locationManager) {
        boolean zContains;
        try {
            if (t) {
                return u;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders == null || allProviders.size() <= 0) {
                zContains = false;
                u = false;
            } else {
                zContains = allProviders.contains("gps");
                u = zContains;
            }
            t = true;
            return zContains;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            zp5.a();
            return u;
        }
    }

    public static int o(Location location) {
        Bundle extras = location.getExtras();
        int i = extras != null ? extras.getInt("satellites") : 0;
        zp5.c();
        return i;
    }

    public static boolean r(LocationManager locationManager) {
        try {
            if (v) {
                return w;
            }
            boolean zIsProviderEnabled = locationManager.isProviderEnabled("network");
            w = zIsProviderEnabled;
            v = true;
            return zIsProviderEnabled;
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | hasProvider error: ").append(th.getMessage());
            zp5.a();
            return w;
        }
    }

    public final void A() {
        try {
            zp5.a();
            this.g = 0;
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        zp5.a();
        LocationManager locationManager = this.l;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.q;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((jq5$a) this.q).a();
                this.q = null;
                zp5.a();
            }
        } catch (Throwable th) {
            new StringBuilder("CoarseLocation | removeUpdates error ").append(th.getMessage());
            zp5.a();
        }
        try {
            Handler handler = this.h;
            if (handler != null) {
                handler.removeMessages(100);
            }
        } catch (Throwable unused) {
        }
        this.g = 0;
        this.a = 0L;
        this.j = 0L;
        this.c = 0;
        this.k = 0;
        this.d.c();
    }

    public final void c(int i) {
        if (i == 0) {
            try {
                zp5.a();
                this.g = 0;
            } catch (Throwable unused) {
            }
        }
    }

    public final void d(int i, String str, long j) {
        try {
            if (this.h != null) {
                Message messageObtain = Message.obtain();
                AMapLocation aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(20);
                aMapLocation.setLocationDetail(str);
                aMapLocation.setLocationType(11);
                messageObtain.obj = aMapLocation;
                messageObtain.what = i;
                this.h.sendMessageDelayed(messageObtain, j);
            }
        } catch (Throwable unused) {
            zp5.c();
        }
    }

    public final void e(Location location) {
        Boolean bool;
        Handler handler = this.h;
        if (handler != null) {
            handler.removeMessages(100);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (gq5.q(aMapLocation)) {
                aMapLocation.setProvider("gps".equals(location.getProvider()) ? "gps_coarse" : "network_coarse");
                aMapLocation.setLocationType(11);
                if (!this.b && gq5.q(aMapLocation)) {
                    dq5.v(this.i, gq5.B() - this.a, xp5.i(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.b = true;
                }
                Boolean bool2 = Boolean.FALSE;
                try {
                    bool = (Boolean) bq5.c(location, "isFromMockProvider", new Object[0]);
                    try {
                        "CoarseLocation | isFromMock=".concat(String.valueOf(bool));
                        zp5.a();
                    } catch (Throwable unused) {
                        bool2 = bool;
                        bool = bool2;
                    }
                } catch (Throwable unused2) {
                }
                if (bool.booleanValue()) {
                    aMapLocation.setMock(true);
                    aMapLocation.setTrustedLevel(4);
                    if (!this.m.isMockEnable()) {
                        int i = this.k;
                        if (i <= 3) {
                            this.k = i + 1;
                            return;
                        }
                        dq5.p(null, 2152);
                        aMapLocation.setErrorCode(15);
                        aMapLocation.setLocationDetail("CoarseLocation has been mocked!#2007");
                        aMapLocation.setLatitude(0.0d);
                        aMapLocation.setLongitude(0.0d);
                        aMapLocation.setAltitude(0.0d);
                        aMapLocation.setSpeed(0.0f);
                        aMapLocation.setAccuracy(0.0f);
                        aMapLocation.setBearing(0.0f);
                        aMapLocation.setExtras((Bundle) null);
                        s(aMapLocation);
                        return;
                    }
                } else {
                    this.k = 0;
                }
                int iO = o(location);
                this.g = iO;
                aMapLocation.setSatellites(iO);
                x(aMapLocation);
                B(aMapLocation);
                AMapLocation aMapLocationY = y(aMapLocation);
                g(aMapLocationY);
                p(aMapLocationY);
                synchronized (this.n) {
                    h(aMapLocationY, x);
                }
                s(aMapLocationY);
            }
        } catch (Throwable th) {
            xp5.h(th, "CoarseLocation", "onLocationChanged");
        }
    }

    public final void f(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.e = bundle.getInt("I_MAX_GEO_DIS");
                this.f = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation parcelable = bundle.getParcelable("loc");
                if (TextUtils.isEmpty(parcelable.getAdCode())) {
                    return;
                }
                synchronized (this.n) {
                    try {
                        x = parcelable;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                xp5.h(th2, "CoarseLocation", "setLastGeoLocation");
            }
        }
    }

    public final void g(AMapLocation aMapLocation) {
        if (gq5.q(aMapLocation)) {
            this.c++;
        }
    }

    public final void h(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.m.isNeedAddress() || gq5.c(aMapLocation, aMapLocation2) >= this.e) {
            return;
        }
        xp5.b(aMapLocation, aMapLocation2);
    }

    public final void i(AMapLocationClientOption aMapLocationClientOption) {
        this.m = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.m = new AMapLocationClientOption();
        }
        new StringBuilder("option: ").append(this.m.toString());
        zp5.a();
        if (!this.m.isOnceLocation()) {
            w();
        } else if (!t()) {
            u();
        } else {
            try {
                s = eq5.b(this.i, "pref", "lagt", s);
            } catch (Throwable unused) {
            }
            z();
        }
    }

    public final int n() {
        LocationManager locationManager = this.l;
        if (locationManager == null || !m(locationManager)) {
            return 1;
        }
        int i = Settings$Secure.getInt(this.i.getContentResolver(), "location_mode", 0);
        if (i == 0) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return !this.o ? 4 : 0;
    }

    public final void p(AMapLocation aMapLocation) {
        if (gq5.q(aMapLocation) && this.h != null) {
            long jB = gq5.B();
            if (this.m.getInterval() <= 8000 || jB - this.j > this.m.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble(g.C, aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong(CrashHianalyticsData.TIME, aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 102;
                synchronized (this.n) {
                    try {
                        if (x == null || gq5.c(aMapLocation, x) > this.f) {
                            this.h.sendMessage(messageObtain);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void q(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.m = aMapLocationClientOption;
        new StringBuilder("option: ").append(this.m.toString());
        zp5.a();
        this.h.removeMessages(100);
        if (this.p != this.m.getGeoLanguage()) {
            synchronized (this.n) {
                x = null;
            }
        }
        this.p = this.m.getGeoLanguage();
    }

    public final void s(AMapLocation aMapLocation) {
        if (this.m.getLocationMode().equals(AMapLocationClientOption$AMapLocationMode.Device_Sensors) && this.m.getDeviceModeDistanceFilter() > 0.0f) {
            v(aMapLocation);
        } else if (gq5.B() - this.j >= this.m.getInterval() - 200) {
            this.j = gq5.B();
            v(aMapLocation);
        }
    }

    public final boolean t() {
        boolean zBooleanValue = true;
        try {
            if (gq5.K() >= 28) {
                LocationManager locationManager = this.l;
                if (locationManager == null) {
                    locationManager = (LocationManager) this.i.getApplicationContext().getSystemService("location");
                    this.l = locationManager;
                }
                zBooleanValue = ((Boolean) bq5.c(locationManager, "isLocationEnabled", new Object[0])).booleanValue();
            }
            if (gq5.K() < 24 || gq5.K() >= 28 || Settings$Secure.getInt(this.i.getContentResolver(), "location_mode", 0) != 0) {
                return zBooleanValue;
            }
            return false;
        } catch (Throwable unused) {
            zp5.a();
            return zBooleanValue;
        }
    }

    public final void u() {
        s(a(12, "定位服务没有开启，请在设置中打开定位服务开关#1206"));
    }

    public final void v(AMapLocation aMapLocation) {
        if (this.h != null) {
            zp5.a();
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 101;
            this.h.sendMessage(messageObtain);
        }
    }

    public final void w() {
        s(a(20, "模糊权限下不支持连续定位#2006"));
    }

    public final void x(AMapLocation aMapLocation) {
        try {
            if (!xp5.i(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !this.m.isOffset()) {
                aMapLocation.setOffset(false);
                aMapLocation.setCoordType("WGS84");
                return;
            }
            DPoint dPointD = aq5.d(this.i, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(dPointD.getLatitude());
            aMapLocation.setLongitude(dPointD.getLongitude());
            aMapLocation.setOffset(this.m.isOffset());
            aMapLocation.setCoordType("GCJ02");
        } catch (Throwable th) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType("WGS84");
            new StringBuilder("CoarseLocation | offset error: ").append(th.getMessage());
            zp5.a();
        }
    }

    public final AMapLocation y(AMapLocation aMapLocation) {
        if (!gq5.q(aMapLocation) || this.c < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.d.a(aMapLocation);
    }

    public final void z() {
        if (this.l == null) {
            return;
        }
        try {
            this.o = true;
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.i.getMainLooper();
            }
            Looper looper = looperMyLooper;
            this.a = gq5.B();
            if (r(this.l)) {
                if (this.q == null) {
                    this.q = new jq5$a(this);
                }
                this.l.requestLocationUpdates("network", this.m.getInterval(), this.m.getDeviceModeDistanceFilter(), this.q, looper);
            }
            if (m(this.l)) {
                try {
                    if (gq5.g() - s >= 259200000) {
                        if (gq5.N(this.i, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                            this.l.sendExtraCommand("gps", "force_xtra_injection", null);
                            s = gq5.g();
                            SharedPreferences$Editor sharedPreferences$EditorC = eq5.c(this.i, "pref");
                            eq5.i(sharedPreferences$EditorC, "lagt", s);
                            eq5.f(sharedPreferences$EditorC);
                            zp5.a();
                        } else {
                            xp5.h(new Exception("n_alec"), "OPENSDK_CL", "rlu_n_alec");
                        }
                    }
                } catch (Throwable th) {
                    new StringBuilder("CoarseLocation | sendExtraCommand error: ").append(th.getMessage());
                    zp5.a();
                }
                if (this.q == null) {
                    this.q = new jq5$a(this);
                }
                this.l.requestLocationUpdates("gps", this.m.getInterval(), this.m.getDeviceModeDistanceFilter(), this.q, looper);
                zp5.a();
            }
            if (u || w) {
                d(100, "系统返回定位结果超时#2002", this.m.getHttpTimeOut());
            }
            if (u || w) {
                return;
            }
            zp5.a();
            d(100, "系统定位当前不可用#2003", 0L);
        } catch (SecurityException e) {
            zp5.a();
            this.o = false;
            dq5.p(null, 2121);
            d(101, e.getMessage() + "#2004", 0L);
        } catch (Throwable th2) {
            new StringBuilder("CoarseLocation | requestLocationUpdates error: ").append(th2.getMessage());
            zp5.a();
            xp5.h(th2, "CoarseLocation", "requestLocationUpdates part2");
        }
    }
}

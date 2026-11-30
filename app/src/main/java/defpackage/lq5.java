package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.location.GnssStatus;
import android.location.GnssStatus$Callback;
import android.location.GpsStatus;
import android.location.GpsStatus$Listener;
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
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class lq5 {
    public static AMapLocation D = null;
    public static long E = 0;
    public static Object F = new Object();
    public static long G = 0;
    public static boolean H = false;
    public static boolean I = false;
    public static volatile AMapLocation J;
    public Handler a;
    public Context b;
    public LocationManager c;
    public AMapLocationClientOption d;
    public xo5 i;
    public GnssStatus$Callback t;
    public long e = 0;
    public long f = 0;
    public boolean g = false;
    public int h = 0;
    public int j = 240;
    public int k = 80;
    public AMapLocation l = null;
    public long m = 0;
    public float n = 0.0f;
    public Object o = new Object();
    public Object p = new Object();
    public int q = 0;
    public GpsStatus r = null;
    public GpsStatus$Listener s = null;
    public AMapLocationClientOption$GeoLanguage u = AMapLocationClientOption$GeoLanguage.DEFAULT;
    public boolean v = true;
    public long w = 0;
    public int x = 0;
    public LocationListener y = null;
    public String z = null;
    public boolean A = false;
    public int B = 0;
    public boolean C = false;

    public lq5(Context context, Handler handler) {
        this.i = null;
        this.b = context;
        this.a = handler;
        try {
            this.c = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            xp5.h(th, "GpsLocation", "<init>");
        }
        this.i = new xo5();
    }

    public static /* synthetic */ void E() {
        I();
    }

    public static /* synthetic */ void F() {
        K();
    }

    public static void G(AMapLocation aMapLocation) {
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

    public static void I() {
        zp5.a();
    }

    public static void K() {
        zp5.a();
    }

    public static boolean L() {
        try {
            return ((Boolean) bq5.e(fr5.t("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), fr5.t("UaXNOYXZpU3RhcnRlZA=="), null, null)).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static /* synthetic */ void k(lq5 lq5Var) {
        lq5Var.J();
    }

    public static /* synthetic */ void l(lq5 lq5Var, int i) {
        lq5Var.c(i);
    }

    public static /* synthetic */ void m(lq5 lq5Var, GnssStatus gnssStatus) {
        lq5Var.e(gnssStatus);
    }

    public static /* synthetic */ void n(lq5 lq5Var, Location location) {
        lq5Var.f(location);
    }

    public static /* synthetic */ void o(lq5 lq5Var, String str) {
        lq5Var.p(str);
    }

    public static boolean q(LocationManager locationManager) {
        boolean zContains;
        try {
            if (H) {
                return I;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders == null || allProviders.size() <= 0) {
                zContains = false;
                I = false;
            } else {
                zContains = allProviders.contains("gps");
                I = zContains;
            }
            H = true;
            return zContains;
        } catch (Throwable th) {
            new StringBuilder("GpsLocation | hasProvider error: ").append(th.getMessage());
            zp5.a();
            return I;
        }
    }

    public final void A(AMapLocation aMapLocation) {
        try {
            if (!xp5.i(aMapLocation.getLatitude(), aMapLocation.getLongitude()) || !this.d.isOffset()) {
                aMapLocation.setOffset(false);
                aMapLocation.setCoordType("WGS84");
                return;
            }
            DPoint dPointD = aq5.d(this.b, new DPoint(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
            aMapLocation.setLatitude(dPointD.getLatitude());
            aMapLocation.setLongitude(dPointD.getLongitude());
            aMapLocation.setOffset(this.d.isOffset());
            aMapLocation.setCoordType("GCJ02");
        } catch (Throwable unused) {
            aMapLocation.setOffset(false);
            aMapLocation.setCoordType("WGS84");
        }
    }

    public final void B(AMapLocation aMapLocation) {
        try {
            int i = this.q;
            if (i >= 4) {
                aMapLocation.setGpsAccuracyStatus(1);
            } else if (i == 0) {
                aMapLocation.setGpsAccuracyStatus(-1);
            } else {
                aMapLocation.setGpsAccuracyStatus(0);
            }
        } catch (Throwable unused) {
        }
    }

    public final boolean C() {
        AMapLocationClientOption aMapLocationClientOption = this.d;
        return (aMapLocationClientOption == null || aMapLocationClientOption.isOnceLocation() || gq5.B() - this.f <= 300000) ? false : true;
    }

    public final AMapLocation D(AMapLocation aMapLocation) {
        if (!gq5.q(aMapLocation) || this.h < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.i.a(aMapLocation);
    }

    public final void H() {
        lq5 lq5Var;
        if (this.c == null) {
            return;
        }
        try {
            try {
                this.v = true;
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    looperMyLooper = this.b.getMainLooper();
                }
                Looper looper = looperMyLooper;
                this.e = gq5.B();
                if (q(this.c)) {
                    try {
                        if (gq5.g() - G >= 259200000) {
                            if (gq5.N(this.b, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                                this.c.sendExtraCommand("gps", "force_xtra_injection", null);
                                G = gq5.g();
                                SharedPreferences$Editor sharedPreferences$EditorC = eq5.c(this.b, "pref");
                                eq5.i(sharedPreferences$EditorC, "lagt", G);
                                eq5.f(sharedPreferences$EditorC);
                                zp5.a();
                            } else {
                                xp5.h(new Exception("n_alec"), "OPENSDK_GL", "rlu_n_alec");
                            }
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                        zp5.a();
                    }
                    if (this.y == null) {
                        this.y = new lq5$b(this);
                    }
                    if (!this.d.getLocationMode().equals(AMapLocationClientOption$AMapLocationMode.Device_Sensors) || this.d.getDeviceModeDistanceFilter() <= 0.0f) {
                        this.c.requestLocationUpdates("gps", 900L, 0.0f, this.y, looper);
                    } else {
                        this.c.requestLocationUpdates("gps", this.d.getInterval(), this.d.getDeviceModeDistanceFilter(), this.y, looper);
                    }
                    lq5$a lq5_a = new lq5$a(this);
                    this.t = lq5_a;
                    this.c.registerGnssStatusCallback(lq5_a);
                    try {
                        d(8, 14, "no enough satellites#1401", this.d.getHttpTimeOut());
                        return;
                    } catch (SecurityException e) {
                        e = e;
                        lq5Var = this;
                    }
                } else {
                    lq5Var = this;
                    try {
                        zp5.a();
                        lq5Var.d(8, 14, "no gps provider#1402", 0L);
                        return;
                    } catch (SecurityException e2) {
                        e = e2;
                    }
                }
            } catch (Throwable th2) {
                th2.getMessage();
                zp5.a();
                xp5.h(th2, "GpsLocation", "requestLocationUpdates part2");
                return;
            }
        } catch (SecurityException e3) {
            e = e3;
            lq5Var = this;
        }
        zp5.a();
        lq5Var.v = false;
        dq5.p(null, 2121);
        lq5Var.d(2, 12, e.getMessage() + "#1201", 0L);
    }

    public final void J() {
        zp5.a();
        this.q = 0;
    }

    public final AMapLocation M() {
        float f;
        float f2;
        try {
            if (gq5.q(this.l) && wp5.B() && L()) {
                JSONObject jSONObject = new JSONObject((String) bq5.e(fr5.t("KY29tLmFtYXAuYXBpLm5hdmkuQU1hcE5hdmk="), fr5.t("UZ2V0TmF2aUxvY2F0aW9u"), null, null));
                long jOptLong = jSONObject.optLong(CrashHianalyticsData.TIME);
                if (!this.C) {
                    this.C = true;
                    dq5.q("useNaviLoc", "use NaviLoc");
                }
                if (gq5.g() - jOptLong <= 5500) {
                    double dOptDouble = jSONObject.optDouble(g.C, 0.0d);
                    double dOptDouble2 = jSONObject.optDouble(g.D, 0.0d);
                    float f3 = 0.0f;
                    try {
                        f = Float.parseFloat(jSONObject.optString("accuracy", "0"));
                    } catch (NumberFormatException unused) {
                        f = 0.0f;
                    }
                    double dOptDouble3 = jSONObject.optDouble("altitude", 0.0d);
                    try {
                        f2 = Float.parseFloat(jSONObject.optString("bearing", "0"));
                    } catch (NumberFormatException unused2) {
                        f2 = 0.0f;
                    }
                    try {
                        f3 = (Float.parseFloat(jSONObject.optString("speed", "0")) * 10.0f) / 36.0f;
                    } catch (NumberFormatException unused3) {
                    }
                    AMapLocation aMapLocation = new AMapLocation("lbs");
                    aMapLocation.setLocationType(9);
                    aMapLocation.setLatitude(dOptDouble);
                    aMapLocation.setLongitude(dOptDouble2);
                    aMapLocation.setAccuracy(f);
                    aMapLocation.setAltitude(dOptDouble3);
                    aMapLocation.setBearing(f2);
                    aMapLocation.setSpeed(f3);
                    aMapLocation.setTime(jOptLong);
                    aMapLocation.setCoordType("GCJ02");
                    if (gq5.c(aMapLocation, this.l) <= 300.0f) {
                        synchronized (this.p) {
                            this.l.setLongitude(dOptDouble2);
                            this.l.setLatitude(dOptDouble);
                            this.l.setAccuracy(f);
                            this.l.setBearing(f2);
                            this.l.setSpeed(f3);
                            this.l.setTime(jOptLong);
                            this.l.setCoordType("GCJ02");
                        }
                        return aMapLocation;
                    }
                }
            }
        } catch (Throwable unused4) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    public final AMapLocation a(AMapLocation aMapLocation, String str) {
        long j;
        if (this.l != null && ((this.d.isMockEnable() || !this.l.isMock()) && gq5.q(this.l))) {
            AMapLocation aMapLocationM = M();
            if (aMapLocationM != null && gq5.q(aMapLocationM)) {
                aMapLocationM.setTrustedLevel(2);
                return aMapLocationM;
            }
            float speed = this.l.getSpeed();
            if (speed == 0.0f) {
                long j2 = this.m;
                if (j2 > 0 && j2 < 8) {
                    float f = this.n;
                    if (f > 0.0f) {
                        speed = f / j2;
                    }
                }
            }
            if (aMapLocation == null || !gq5.q(aMapLocation)) {
                j = 30000;
            } else if (aMapLocation.getAccuracy() < 200.0f) {
                int i = this.B + 1;
                this.B = i;
                if (this.z == null && i >= 2) {
                    this.A = true;
                }
                j = speed > 5.0f ? 10000L : 15000L;
            } else {
                if (!TextUtils.isEmpty(this.z)) {
                    this.A = false;
                    this.B = 0;
                }
                if (speed > 5.0f) {
                    j = 20000;
                } else {
                    j = 30000;
                }
            }
            long jB = gq5.B() - this.f;
            if (jB <= 30000) {
                if (jB < j) {
                    if (this.z == null && this.B >= 2) {
                        this.z = str;
                    }
                    AMapLocation aMapLocationClone = this.l.clone();
                    aMapLocationClone.setTrustedLevel(2);
                    return aMapLocationClone;
                }
                if (this.A && u(str)) {
                    AMapLocation aMapLocationClone2 = this.l.clone();
                    aMapLocationClone2.setTrustedLevel(3);
                    return aMapLocationClone2;
                }
                this.z = null;
                this.B = 0;
                synchronized (this.p) {
                    this.l = null;
                }
                this.m = 0L;
                this.n = 0.0f;
                return aMapLocation;
            }
        }
        return aMapLocation;
    }

    public final void b() {
        LocationManager locationManager = this.c;
        if (locationManager == null) {
            return;
        }
        try {
            LocationListener locationListener = this.y;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((lq5$b) this.y).a();
                this.y = null;
            }
        } catch (Throwable unused) {
        }
        try {
            GpsStatus$Listener gpsStatus$Listener = this.s;
            if (gpsStatus$Listener != null) {
                this.c.removeGpsStatusListener(gpsStatus$Listener);
            }
        } catch (Throwable unused2) {
        }
        try {
            GnssStatus$Callback gnssStatus$Callback = this.t;
            if (gnssStatus$Callback != null) {
                this.c.unregisterGnssStatusCallback(gnssStatus$Callback);
            }
        } catch (Throwable unused3) {
        }
        try {
            Handler handler = this.a;
            if (handler != null) {
                handler.removeMessages(8);
            }
        } catch (Throwable unused4) {
        }
        this.q = 0;
        this.e = 0L;
        this.w = 0L;
        this.f = 0L;
        this.h = 0;
        this.x = 0;
        this.i.c();
        this.l = null;
        this.m = 0L;
        this.n = 0.0f;
        this.z = null;
        this.C = false;
    }

    public final void c(int i) {
        if (i == 0) {
            try {
                this.f = 0L;
                this.q = 0;
            } catch (Throwable unused) {
            }
        }
    }

    public final void d(int i, int i2, String str, long j) {
        try {
            if (this.a == null || this.d.getLocationMode() != AMapLocationClientOption$AMapLocationMode.Device_Sensors) {
                return;
            }
            Message messageObtain = Message.obtain();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setProvider("gps");
            aMapLocation.setErrorCode(i2);
            aMapLocation.setLocationDetail(str);
            aMapLocation.setLocationType(1);
            messageObtain.obj = aMapLocation;
            messageObtain.what = i;
            this.a.sendMessageDelayed(messageObtain, j);
        } catch (Throwable unused) {
        }
    }

    public final void e(GnssStatus gnssStatus) {
        int i = 0;
        if (gnssStatus != null) {
            try {
                int satelliteCount = gnssStatus.getSatelliteCount();
                int i2 = 0;
                while (i < satelliteCount) {
                    try {
                        if (gnssStatus.usedInFix(i)) {
                            i2++;
                        }
                        i++;
                    } catch (Throwable th) {
                        th = th;
                        i = i2;
                        xp5.h(th, "GpsLocation_Gnss", "GPS_EVENT_SATELLITE_STATUS");
                        this.q = i;
                    }
                }
                i = i2;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        this.q = i;
    }

    public final void f(Location location) {
        Handler handler = this.a;
        if (handler != null) {
            handler.removeMessages(8);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (gq5.q(aMapLocation)) {
                aMapLocation.setProvider("gps");
                aMapLocation.setLocationType(1);
                if (!this.g && gq5.q(aMapLocation)) {
                    dq5.f(this.b, gq5.B() - this.e, xp5.i(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.g = true;
                }
                if (gq5.p(aMapLocation, this.q)) {
                    aMapLocation.setMock(true);
                    aMapLocation.setTrustedLevel(4);
                    if (!this.d.isMockEnable()) {
                        int i = this.x;
                        if (i <= 3) {
                            this.x = i + 1;
                            return;
                        }
                        dq5.p(null, 2152);
                        aMapLocation.setErrorCode(15);
                        aMapLocation.setLocationDetail("GpsLocation has been mocked!#1501");
                        aMapLocation.setLatitude(0.0d);
                        aMapLocation.setLongitude(0.0d);
                        aMapLocation.setAltitude(0.0d);
                        aMapLocation.setSpeed(0.0f);
                        aMapLocation.setAccuracy(0.0f);
                        aMapLocation.setBearing(0.0f);
                        aMapLocation.setExtras((Bundle) null);
                        w(aMapLocation);
                        return;
                    }
                } else {
                    this.x = 0;
                }
                aMapLocation.setSatellites(this.q);
                A(aMapLocation);
                B(aMapLocation);
                G(aMapLocation);
                AMapLocation aMapLocationD = D(aMapLocation);
                h(aMapLocationD);
                r(aMapLocationD);
                synchronized (this.o) {
                    i(aMapLocationD, J);
                }
                try {
                    if (gq5.q(aMapLocationD)) {
                        if (this.l != null) {
                            this.m = location.getTime() - this.l.getTime();
                            this.n = gq5.c(this.l, aMapLocationD);
                        }
                        synchronized (this.p) {
                            this.l = aMapLocationD.clone();
                        }
                        this.z = null;
                        this.A = false;
                        this.B = 0;
                    }
                } catch (Throwable th) {
                    xp5.h(th, "GpsLocation", "onLocationChangedLast");
                }
                w(aMapLocationD);
            }
        } catch (Throwable th2) {
            xp5.h(th2, "GpsLocation", "onLocationChanged");
        }
    }

    public final void g(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.j = bundle.getInt("I_MAX_GEO_DIS");
                this.k = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation parcelable = bundle.getParcelable("loc");
                if (TextUtils.isEmpty(parcelable.getAdCode())) {
                    return;
                }
                synchronized (this.o) {
                    try {
                        J = parcelable;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                xp5.h(th2, "GpsLocation", "setLastGeoLocation");
            }
        }
    }

    public final void h(AMapLocation aMapLocation) {
        if (gq5.q(aMapLocation)) {
            this.f = gq5.B();
            synchronized (F) {
                E = gq5.B();
                D = aMapLocation.clone();
            }
            this.h++;
        }
    }

    public final void i(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.d.isNeedAddress() || gq5.c(aMapLocation, aMapLocation2) >= this.j) {
            return;
        }
        xp5.b(aMapLocation, aMapLocation2);
    }

    public final void j(AMapLocationClientOption aMapLocationClientOption) {
        this.d = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.d = new AMapLocationClientOption();
        }
        try {
            G = eq5.b(this.b, "pref", "lagt", G);
        } catch (Throwable unused) {
        }
        H();
    }

    public final void p(String str) {
        try {
            if ("gps".equalsIgnoreCase(str)) {
                this.f = 0L;
                this.q = 0;
            }
        } catch (Throwable unused) {
        }
    }

    public final void r(AMapLocation aMapLocation) {
        if (gq5.q(aMapLocation) && this.a != null) {
            long jB = gq5.B();
            if (this.d.getInterval() <= 8000 || jB - this.w > this.d.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble(g.C, aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong(CrashHianalyticsData.TIME, aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 5;
                synchronized (this.o) {
                    try {
                        if (J == null || gq5.c(aMapLocation, J) > this.k) {
                            this.a.sendMessage(messageObtain);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final void s(AMapLocationClientOption aMapLocationClientOption) {
        Handler handler;
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
        }
        this.d = aMapLocationClientOption;
        if (aMapLocationClientOption.getLocationMode() != AMapLocationClientOption$AMapLocationMode.Device_Sensors && (handler = this.a) != null) {
            handler.removeMessages(8);
        }
        if (this.u != this.d.getGeoLanguage()) {
            synchronized (this.o) {
                J = null;
            }
        }
        this.u = this.d.getGeoLanguage();
    }

    public final boolean t() {
        return gq5.B() - this.f <= 2800;
    }

    public final boolean u(String str) {
        try {
            ArrayList arrayListE = gq5.E(str);
            ArrayList arrayListE2 = gq5.E(this.z);
            if (arrayListE.size() < 8 || arrayListE2.size() < 8) {
                return false;
            }
            return gq5.t(this.z, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void v() {
        this.x = 0;
    }

    public final void w(AMapLocation aMapLocation) {
        if (aMapLocation.getErrorCode() != 15 || AMapLocationClientOption$AMapLocationMode.Device_Sensors.equals(this.d.getLocationMode())) {
            if (this.d.getLocationMode().equals(AMapLocationClientOption$AMapLocationMode.Device_Sensors) && this.d.getDeviceModeDistanceFilter() > 0.0f) {
                y(aMapLocation);
            } else if (gq5.B() - this.w >= this.d.getInterval() - 200) {
                this.w = gq5.B();
                y(aMapLocation);
            }
        }
    }

    public final int x() {
        LocationManager locationManager = this.c;
        if (locationManager == null || !q(locationManager)) {
            return 1;
        }
        int i = Settings$Secure.getInt(this.b.getContentResolver(), "location_mode", 0);
        if (i == 0) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        return !this.v ? 4 : 0;
    }

    public final void y(AMapLocation aMapLocation) {
        if (this.a != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 2;
            this.a.sendMessage(messageObtain);
        }
    }

    public final int z() {
        return this.q;
    }
}

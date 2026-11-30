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

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class rq5 {
    public static Object A = new Object();
    public static long B = 0;
    public static boolean C = false;
    public static boolean D = false;
    public static volatile AMapLocation E;
    public static AMapLocation y;
    public static long z;
    public Handler a;
    public Context b;
    public LocationManager c;
    public AMapLocationClientOption d;
    public xo5 l;
    public String e = null;
    public int f = 0;
    public boolean g = false;
    public long h = 0;
    public long i = 0;
    public boolean j = false;
    public int k = 0;
    public int m = 240;
    public int n = 80;
    public AMapLocation o = null;
    public long p = 0;
    public float q = 0.0f;
    public Object r = new Object();
    public Object s = new Object();
    public AMapLocationClientOption$GeoLanguage t = AMapLocationClientOption$GeoLanguage.DEFAULT;
    public boolean u = true;
    public long v = 0;
    public int w = 0;
    public LocationListener x = null;

    public rq5(Context context, Handler handler) {
        this.l = null;
        this.b = context;
        this.a = handler;
        try {
            this.c = (LocationManager) context.getSystemService("location");
        } catch (Throwable th) {
            xp5.h(th, "NetworkLocation", "<init>");
        }
        this.l = new xo5();
    }

    public static /* synthetic */ void k(rq5 rq5Var, int i) {
        rq5Var.c(i);
    }

    public static /* synthetic */ void l(rq5 rq5Var, Location location) {
        rq5Var.e(location);
    }

    public static /* synthetic */ void m(rq5 rq5Var, String str) {
        rq5Var.j(str);
    }

    public static boolean n(LocationManager locationManager) {
        boolean zContains;
        try {
            if (C) {
                return D;
            }
            List<String> allProviders = locationManager.getAllProviders();
            if (allProviders == null || allProviders.size() <= 0) {
                zContains = false;
                D = false;
            } else {
                zContains = allProviders.contains("network");
                D = zContains;
            }
            C = true;
            return zContains;
        } catch (Throwable th) {
            new StringBuilder("NetworkLocation | hasProvider error: ").append(th.getMessage());
            zp5.a();
            return D;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    public final AMapLocation a(AMapLocation aMapLocation, String str) {
        long j;
        if (this.o != null && ((this.d.isMockEnable() || !this.o.isMock()) && gq5.q(this.o))) {
            float speed = this.o.getSpeed();
            if (speed == 0.0f) {
                long j2 = this.p;
                if (j2 > 0 && j2 < 8) {
                    float f = this.q;
                    if (f > 0.0f) {
                        speed = f / j2;
                    }
                }
            }
            if (aMapLocation == null || !gq5.q(aMapLocation)) {
                j = 30000;
            } else if (aMapLocation.getAccuracy() < 200.0f) {
                int i = this.f + 1;
                this.f = i;
                if (this.e == null && i >= 2) {
                    this.g = true;
                }
                j = speed > 5.0f ? 10000L : 15000L;
            } else {
                if (!TextUtils.isEmpty(this.e)) {
                    this.g = false;
                    this.f = 0;
                }
                if (speed > 5.0f) {
                    j = 20000;
                } else {
                    j = 30000;
                }
            }
            long jB = gq5.B() - this.i;
            if (jB <= 30000) {
                if (jB < j) {
                    if (this.e == null && this.f >= 2) {
                        this.e = str;
                    }
                    AMapLocation aMapLocationClone = this.o.clone();
                    aMapLocationClone.setTrustedLevel(2);
                    return aMapLocationClone;
                }
                if (this.g && q(str)) {
                    AMapLocation aMapLocationClone2 = this.o.clone();
                    aMapLocationClone2.setTrustedLevel(3);
                    return aMapLocationClone2;
                }
                this.e = null;
                this.f = 0;
                synchronized (this.s) {
                    this.o = null;
                }
                this.p = 0L;
                this.q = 0.0f;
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
            LocationListener locationListener = this.x;
            if (locationListener != null) {
                locationManager.removeUpdates(locationListener);
                ((rq5$a) this.x).a();
                this.x = null;
            }
        } catch (Throwable unused) {
        }
        try {
            Handler handler = this.a;
            if (handler != null) {
                handler.removeMessages(17);
            }
        } catch (Throwable unused2) {
        }
        this.h = 0L;
        this.v = 0L;
        this.i = 0L;
        this.k = 0;
        this.w = 0;
        this.l.c();
        this.o = null;
        this.p = 0L;
        this.q = 0.0f;
        this.e = null;
    }

    public final void c(int i) {
        if (i == 0) {
            try {
                this.i = 0L;
            } catch (Throwable unused) {
            }
        }
    }

    public final void d(int i, int i2, String str, long j) {
        try {
            if (this.a == null || this.d.getLocationMode() != AMapLocationClientOption$AMapLocationMode.Battery_Saving) {
                return;
            }
            Message messageObtain = Message.obtain();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setProvider("network");
            aMapLocation.setErrorCode(i2);
            aMapLocation.setLocationDetail(str);
            aMapLocation.setLocationType(12);
            messageObtain.obj = aMapLocation;
            messageObtain.what = i;
            this.a.sendMessageDelayed(messageObtain, j);
        } catch (Throwable unused) {
        }
    }

    public final void e(Location location) {
        Handler handler = this.a;
        if (handler != null) {
            handler.removeMessages(17);
        }
        if (location == null) {
            return;
        }
        try {
            AMapLocation aMapLocation = new AMapLocation(location);
            if (gq5.q(aMapLocation)) {
                aMapLocation.setProvider("network");
                aMapLocation.setLocationType(12);
                if (!this.j && gq5.q(aMapLocation)) {
                    dq5.f(this.b, gq5.B() - this.h, xp5.i(aMapLocation.getLatitude(), aMapLocation.getLongitude()));
                    this.j = true;
                }
                v(aMapLocation);
                AMapLocation aMapLocationW = w(aMapLocation);
                g(aMapLocationW);
                o(aMapLocationW);
                synchronized (this.r) {
                    h(aMapLocationW, E);
                }
                try {
                    if (gq5.q(aMapLocationW)) {
                        if (this.o != null) {
                            this.p = location.getTime() - this.o.getTime();
                            this.q = gq5.c(this.o, aMapLocationW);
                        }
                        synchronized (this.s) {
                            this.o = aMapLocationW.clone();
                        }
                        this.e = null;
                        this.g = false;
                        this.f = 0;
                    }
                } catch (Throwable th) {
                    xp5.h(th, "NetworkLocation", "onLocationChangedLast");
                }
                r(aMapLocationW);
            }
        } catch (Throwable th2) {
            xp5.h(th2, "NetworkLocation", "onLocationChanged");
        }
    }

    public final void f(Bundle bundle) {
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                this.m = bundle.getInt("I_MAX_GEO_DIS");
                this.n = bundle.getInt("I_MIN_GEO_DIS");
                AMapLocation parcelable = bundle.getParcelable("loc");
                if (TextUtils.isEmpty(parcelable.getAdCode())) {
                    return;
                }
                synchronized (this.r) {
                    try {
                        E = parcelable;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                xp5.h(th2, "NetworkLocation", "setLastGeoLocation");
            }
        }
    }

    public final void g(AMapLocation aMapLocation) {
        if (gq5.q(aMapLocation)) {
            this.i = gq5.B();
            synchronized (A) {
                z = gq5.B();
                y = aMapLocation.clone();
            }
            this.k++;
        }
    }

    public final void h(AMapLocation aMapLocation, AMapLocation aMapLocation2) {
        if (aMapLocation2 == null || !this.d.isNeedAddress() || gq5.c(aMapLocation, aMapLocation2) >= this.m) {
            return;
        }
        xp5.b(aMapLocation, aMapLocation2);
    }

    public final void i(AMapLocationClientOption aMapLocationClientOption) {
        this.d = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            this.d = new AMapLocationClientOption();
        }
        try {
            B = eq5.b(this.b, "pref", "lagt", B);
        } catch (Throwable unused) {
        }
        t();
    }

    public final void j(String str) {
        try {
            if ("network".equalsIgnoreCase(str)) {
                this.i = 0L;
            }
        } catch (Throwable unused) {
        }
    }

    public final void o(AMapLocation aMapLocation) {
        if (gq5.q(aMapLocation) && this.a != null) {
            long jB = gq5.B();
            if (this.d.getInterval() <= 8000 || jB - this.v > this.d.getInterval() - 8000) {
                Bundle bundle = new Bundle();
                bundle.putDouble(g.C, aMapLocation.getLatitude());
                bundle.putDouble("lon", aMapLocation.getLongitude());
                bundle.putFloat("radius", aMapLocation.getAccuracy());
                bundle.putLong(CrashHianalyticsData.TIME, aMapLocation.getTime());
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = 14;
                synchronized (this.r) {
                    try {
                        if (E == null || gq5.c(aMapLocation, E) > this.n) {
                            this.a.sendMessage(messageObtain);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public final boolean p() {
        AMapLocationClientOption aMapLocationClientOption = this.d;
        return (aMapLocationClientOption == null || aMapLocationClientOption.isOnceLocation() || gq5.B() - this.i <= 300000) ? false : true;
    }

    public final boolean q(String str) {
        try {
            ArrayList arrayListE = gq5.E(str);
            ArrayList arrayListE2 = gq5.E(this.e);
            if (arrayListE.size() < 8 || arrayListE2.size() < 8) {
                return false;
            }
            return gq5.t(this.e, str);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final void r(AMapLocation aMapLocation) {
        if (aMapLocation.getErrorCode() != 15 || AMapLocationClientOption$AMapLocationMode.Battery_Saving.equals(this.d.getLocationMode())) {
            if (this.d.getLocationMode().equals(AMapLocationClientOption$AMapLocationMode.Battery_Saving) && this.d.getDeviceModeDistanceFilter() > 0.0f) {
                u(aMapLocation);
            } else if (gq5.B() - this.v >= this.d.getInterval() - 200) {
                this.v = gq5.B();
                u(aMapLocation);
            }
        }
    }

    public final boolean s() {
        return gq5.B() - this.i <= 2800;
    }

    public final void t() {
        rq5 rq5Var;
        if (this.c == null) {
            return;
        }
        try {
            try {
                this.u = true;
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    looperMyLooper = this.b.getMainLooper();
                }
                Looper looper = looperMyLooper;
                this.h = gq5.B();
                if (n(this.c)) {
                    try {
                        if (gq5.g() - B >= 259200000) {
                            if (gq5.N(this.b, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==")) {
                                this.c.sendExtraCommand("gps", "force_xtra_injection", null);
                                B = gq5.g();
                                SharedPreferences$Editor sharedPreferences$EditorC = eq5.c(this.b, "pref");
                                eq5.i(sharedPreferences$EditorC, "lagt", B);
                                eq5.f(sharedPreferences$EditorC);
                                zp5.a();
                            } else {
                                xp5.h(new Exception("n_alec"), "OPENSDK_GL", "rlu_n_alec");
                            }
                        }
                    } catch (Throwable th) {
                        new StringBuilder("GpsLocation | sendExtraCommand error: ").append(th.getMessage());
                        zp5.a();
                    }
                    if (this.x == null) {
                        this.x = new rq5$a(this);
                    }
                    if (!this.d.getLocationMode().equals(AMapLocationClientOption$AMapLocationMode.Battery_Saving) || this.d.getDeviceModeDistanceFilter() <= 0.0f) {
                        this.c.requestLocationUpdates("network", 900L, 0.0f, this.x, looper);
                    } else {
                        this.c.requestLocationUpdates("network", this.d.getInterval(), this.d.getDeviceModeDistanceFilter(), this.x, looper);
                    }
                    try {
                        d(17, 13, "no enough satellites#1401", this.d.getHttpTimeOut());
                        return;
                    } catch (SecurityException e) {
                        e = e;
                        rq5Var = this;
                    }
                } else {
                    rq5Var = this;
                    try {
                        zp5.a();
                        rq5Var.d(17, 13, "no network provider#1402", 0L);
                        return;
                    } catch (SecurityException e2) {
                        e = e2;
                    }
                }
            } catch (Throwable th2) {
                new StringBuilder("NetworkLocation | requestLocationUpdates error: ").append(th2.getMessage());
                zp5.a();
                xp5.h(th2, "NetworkLocation", "requestLocationUpdates part2");
                return;
            }
        } catch (SecurityException e3) {
            e = e3;
            rq5Var = this;
        }
        zp5.a();
        rq5Var.u = false;
        dq5.p(null, 2121);
        rq5Var.d(15, 12, e.getMessage() + "#1201", 0L);
    }

    public final void u(AMapLocation aMapLocation) {
        if (this.a != null) {
            Message messageObtain = Message.obtain();
            messageObtain.obj = aMapLocation;
            messageObtain.what = 15;
            this.a.sendMessage(messageObtain);
        }
    }

    public final void v(AMapLocation aMapLocation) {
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

    public final AMapLocation w(AMapLocation aMapLocation) {
        if (!gq5.q(aMapLocation) || this.k < 3) {
            return aMapLocation;
        }
        if (aMapLocation.getAccuracy() < 0.0f || aMapLocation.getAccuracy() == Float.MAX_VALUE) {
            aMapLocation.setAccuracy(0.0f);
        }
        if (aMapLocation.getSpeed() < 0.0f || aMapLocation.getSpeed() == Float.MAX_VALUE) {
            aMapLocation.setSpeed(0.0f);
        }
        return this.l.a(aMapLocation);
    }
}

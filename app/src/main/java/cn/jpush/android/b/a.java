package cn.jpush.android.b;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build$VERSION;
import android.os.Handler;
import android.text.TextUtils;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.n.e;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.services.geocoder.GeocodeSearch;
import java.util.Date;
import java.util.Iterator;
import java.util.Map$Entry;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends c {
    private long b;
    private LocationManager c;
    private Handler d;
    private long e;
    private long f;
    private String g;
    private long h;
    private boolean i;
    private LocationListener j;
    private final AtomicBoolean k;

    public a(Context context) {
        super(context);
        this.e = 900000L;
        this.f = 30000L;
        this.h = 0L;
        this.i = false;
        this.j = new a$1(this);
        this.k = new AtomicBoolean();
        this.c = (LocationManager) context.getSystemService("location");
        this.e = cn.jpush.android.cache.a.c(context, 900000L);
        this.b = cn.jpush.android.cache.a.c(context, -1L);
    }

    private void a(Location location) {
        Logger.dd("CustomGeofenAction", "current location:" + location);
        Handler handler = this.d;
        if (handler != null && handler.hasMessages(1001)) {
            this.d.removeMessages(1001);
        }
        if (location != null && e.a().c() > 0) {
            double longitude = location.getLongitude();
            double latitude = location.getLatitude();
            Iterator<Map$Entry<String, b>> it = e.a().b().entrySet().iterator();
            boolean z = false;
            while (it.hasNext()) {
                b value = it.next().getValue();
                if (value.e * 1000 <= System.currentTimeMillis()) {
                    Logger.dd("CustomGeofenAction", "Out of date geofence " + value.a);
                    it.remove();
                    e.a().a(value);
                } else {
                    double dA = p.a(longitude, latitude, value.f, value.g);
                    Logger.dd("CustomGeofenAction", value.a + " distance to center:" + dA);
                    long j = value.b;
                    boolean z2 = z;
                    String str = dA <= ((double) j) ? "in" : "out";
                    if (Math.abs(dA - j) < 1000.0d) {
                        z2 = true;
                    }
                    Logger.d("CustomGeofenAction", "lastStatus:" + value.h + ",currentStatus:" + str);
                    Logger.d("CustomGeofenAction", "geofence status :" + value.h + ",currentStatus:" + str + ",geoStatus:" + str);
                    if ((value.c.equals("inside") || !str.equals(value.h)) && (!value.c.equals("inside") || str != "out")) {
                        if ((value.c.equals("inside") || (value.h != null && str.equals(value.c))) && d(value)) {
                            c(value);
                            a(value, location);
                            double d = longitude;
                            cn.jpush.android.n.a.a(this.a, value.a().toString(), latitude, d);
                            longitude = d;
                            if (!value.d) {
                                Logger.dd("CustomGeofenAction", "No repeat geofence " + value.a);
                                it.remove();
                                e.a().a(value);
                            }
                        }
                        value.h = str;
                        e.a().a(value.a, value.a(), false);
                    }
                    z = z2;
                }
            }
            boolean z3 = z;
            if (this.b == -1) {
                long j2 = z3 ? 180000 : 900000;
                if (this.e != j2) {
                    this.e = j2;
                    Logger.dd("CustomGeofenAction", "need update scan peroid to:" + this.e);
                    b(j2);
                }
            }
        }
    }

    private void c(b bVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        bVar.o = jCurrentTimeMillis;
        Date date = new Date(jCurrentTimeMillis);
        String str = p.a("yyyy-DDD").format(date);
        if (str.equals(bVar.r)) {
            bVar.s++;
        } else {
            bVar.r = str;
            bVar.s = 1;
        }
        String str2 = p.a("yyyy-ww").format(date);
        if (str2.equals(bVar.p)) {
            bVar.q++;
        } else {
            bVar.p = str2;
            bVar.q = 1;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0095  */
    /* JADX WARN: Code duplicated, block: B:35:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b8  */
    private boolean d(b bVar) {
        StringBuilder sb;
        int i;
        String string;
        if (bVar.o <= 0) {
            return true;
        }
        if (bVar.d) {
            if (bVar.n <= 0 && bVar.c.equals("inside")) {
                bVar.n = 3600;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i2 = bVar.n;
            if (i2 > 0) {
                long j = bVar.o;
                if (j <= 0 || jCurrentTimeMillis >= j + ((long) (i2 * 1000))) {
                    if (bVar.m > 0 || TextUtils.isEmpty(bVar.r)) {
                        if (bVar.l > 0 && !TextUtils.isEmpty(bVar.p)) {
                            if (bVar.p.equals(p.a("yyyy-ww").format(new Date(jCurrentTimeMillis))) && bVar.q >= bVar.l) {
                                sb = new StringBuilder("this week already repeat enough:");
                                sb.append(bVar.q);
                                sb.append("/");
                                i = bVar.l;
                            }
                        }
                        return true;
                    }
                    if (!bVar.r.equals(p.a("yyyy-DDD").format(new Date(jCurrentTimeMillis))) || bVar.s < bVar.m) {
                        if (bVar.l > 0) {
                            if (bVar.p.equals(p.a("yyyy-ww").format(new Date(jCurrentTimeMillis)))) {
                                sb = new StringBuilder("this week already repeat enough:");
                                sb.append(bVar.q);
                                sb.append("/");
                                i = bVar.l;
                            }
                        }
                        return true;
                    }
                    sb = new StringBuilder("today already repeat enough:");
                    sb.append(bVar.s);
                    sb.append("/");
                    i = bVar.m;
                    sb.append(i);
                } else {
                    sb = new StringBuilder("in ");
                    sb.append(bVar.n);
                    sb.append("s, can't repeat geofence");
                }
            } else {
                if (bVar.m > 0) {
                    if (bVar.l > 0) {
                        if (bVar.p.equals(p.a("yyyy-ww").format(new Date(jCurrentTimeMillis)))) {
                            sb = new StringBuilder("this week already repeat enough:");
                            sb.append(bVar.q);
                            sb.append("/");
                            i = bVar.l;
                        }
                    }
                    return true;
                }
                if (bVar.l > 0) {
                    if (bVar.p.equals(p.a("yyyy-ww").format(new Date(jCurrentTimeMillis)))) {
                        sb = new StringBuilder("this week already repeat enough:");
                        sb.append(bVar.q);
                        sb.append("/");
                        i = bVar.l;
                    }
                }
                return true;
                sb.append(i);
            }
            string = sb.toString();
        } else {
            string = "can't repeat geofence";
        }
        Logger.dd("CustomGeofenAction", string);
        return false;
    }

    private void e() {
        Logger.d("CustomGeofenAction", "try locate...");
        this.h = System.currentTimeMillis();
        if (!cn.jpush.android.n.c.a(this.a, this.c)) {
            Logger.dd("CustomGeofenAction", "No enabled provider");
            return;
        }
        Logger.d("CustomGeofenAction", "sdk int:" + Build$VERSION.SDK_INT + ",targetSdkVersion:" + this.a.getApplicationInfo().targetSdkVersion);
        if (e.a().c() <= 0) {
            a();
        } else if (this.k.get()) {
            Logger.d("CustomGeofenAction", "isLocating...");
        } else {
            f();
        }
    }

    private void f() {
        String str;
        try {
            LocationManager locationManager = this.c;
            if (locationManager == null) {
                Logger.ww("CustomGeofenAction", "locationManager is null");
                return;
            }
            Location locationA = cn.jpush.android.n.c.a(this.a, locationManager, true);
            if (System.currentTimeMillis() - (locationA != null ? locationA.getTime() : 0L) < 30000) {
                StringBuilder sb = new StringBuilder("need not restart gpslocation,the time with last:");
                sb.append(System.currentTimeMillis() - (locationA != null ? locationA.getTime() : 0L));
                Logger.dd("CustomGeofenAction", sb.toString());
                a(locationA);
                return;
            }
            this.g = null;
            if (this.c.isProviderEnabled(GeocodeSearch.GPS)) {
                this.g = GeocodeSearch.GPS;
            } else if (this.c.isProviderEnabled("network")) {
                this.g = "network";
            }
            Logger.d("CustomGeofenAction", "provider " + this.g);
            if (TextUtils.isEmpty(this.g)) {
                Logger.dd("CustomGeofenAction", "not gps nor network provider,stop scan geofence");
                return;
            }
            this.k.set(true);
            this.c.requestLocationUpdates(this.g, 2000L, BitmapDescriptorFactory.HUE_RED, this.j);
            this.d.sendEmptyMessageDelayed(1001, this.f);
        } catch (SecurityException unused) {
            str = "No suitable permission when get last known location!";
            Logger.ww("CustomGeofenAction", str);
        } catch (Throwable th) {
            str = "The provider is illegal argument!" + th;
            Logger.ww("CustomGeofenAction", str);
        }
    }

    public static /* synthetic */ LocationListener g(a aVar) {
        return aVar.j;
    }

    public static /* synthetic */ long h(a aVar) {
        return aVar.f;
    }

    public static /* synthetic */ Handler i(a aVar) {
        return aVar.d;
    }

    @Override // cn.jpush.android.b.c
    public synchronized void b() {
        boolean zGeoEnable = JCoreHelper.geoEnable(this.a);
        Logger.dd("CustomGeofenAction", "start listen geofence lbsEnable=" + zGeoEnable);
        if (!zGeoEnable) {
            Logger.ww("CustomGeofenAction", "lbs is disable!");
            return;
        }
        if (this.i) {
            Logger.ii("CustomGeofenAction", "geofence is running!");
            return;
        }
        if (e.a().c() == 0) {
            Logger.dd("CustomGeofenAction", "No geofence,not need listen");
            return;
        }
        if (this.d == null) {
            c();
        }
        b(0L);
        this.i = true;
    }

    private void c() {
        try {
            a$2 a_2 = new a$2(this, "jg_cgf_thread");
            a_2.start();
            this.d = new a$3(this, a_2.getLooper());
        } catch (Throwable th) {
            Logger.ww("CustomGeofenAction", "init geofence handler failed:" + th);
        }
    }

    public static /* synthetic */ long c(a aVar) {
        return aVar.e;
    }

    public static /* synthetic */ AtomicBoolean b(a aVar) {
        return aVar.k;
    }

    private void b(long j) {
        Logger.dd("CustomGeofenAction", "Scan geofence after " + j + "ms");
        Handler handler = this.d;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(1000)) {
            this.d.removeMessages(1000);
        }
        this.d.sendEmptyMessageDelayed(1000, j);
    }

    @Override // cn.jpush.android.b.c
    public void b(b bVar) {
        Logger.dd("CustomGeofenAction", "Geofence delete success, id=" + bVar.a);
    }

    public static /* synthetic */ void e(a aVar) {
        aVar.d();
    }

    public static /* synthetic */ String f(a aVar) {
        return aVar.g;
    }

    public static /* synthetic */ void d(a aVar) {
        aVar.e();
    }

    private void d() {
        String str;
        try {
            LocationListener locationListener = this.j;
            if (locationListener != null) {
                LocationManager locationManager = this.c;
                if (locationManager != null) {
                    locationManager.removeUpdates(locationListener);
                    return;
                }
                str = "locationManager is null , do nothing!";
            } else {
                str = "Location listener is null , do nothing!";
            }
            Logger.w("CustomGeofenAction", str);
        } catch (Throwable th) {
            Logger.w("CustomGeofenAction", "remove location listener failed  e:" + th.getMessage());
        }
    }

    public static /* synthetic */ String a(a aVar, String str) {
        aVar.g = str;
        return str;
    }

    @Override // cn.jpush.android.b.c
    public synchronized void a() {
        try {
            Logger.dd("CustomGeofenAction", "geofence size:" + e.a().c());
            Logger.dd("CustomGeofenAction", "stop listen geofence");
            if (this.i) {
                Handler handler = this.d;
                if (handler != null) {
                    handler.removeMessages(1000);
                }
                this.i = false;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // cn.jpush.android.b.c
    public void a(long j) {
        Logger.dd("CustomGeofenAction", "Set geofence interval " + j);
        this.e = j;
        this.b = j;
        cn.jpush.android.cache.a.b(this.a, j);
    }

    public static /* synthetic */ LocationManager a(a aVar) {
        return aVar.c;
    }

    public static /* synthetic */ void a(a aVar, long j) {
        aVar.b(j);
    }

    public static /* synthetic */ void a(a aVar, Location location) {
        aVar.a(location);
    }

    @Override // cn.jpush.android.b.c
    public void a(b bVar) {
        Logger.dd("CustomGeofenAction", "Geofence create success, id=" + bVar.a);
        if (!this.i || this.d == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.h < 3000) {
            Logger.dd("CustomGeofenAction", "Skip locate due to debounce, last locate time: " + (jCurrentTimeMillis - this.h) + "ms ago");
            return;
        }
        if (this.d.hasMessages(1002)) {
            Logger.dd("CustomGeofenAction", "Remove pending locate message");
            this.d.removeMessages(1002);
        }
        this.d.sendEmptyMessage(1002);
        this.h = jCurrentTimeMillis;
    }

    @Override // cn.jpush.android.b.c
    public void a(b bVar, b bVar2) {
        if (bVar != null) {
            Logger.dd("CustomGeofenAction", "Geofence update success, id=" + bVar.a);
        }
        if (!this.i || this.d == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.h < 3000) {
            Logger.dd("CustomGeofenAction", "Skip locate due to debounce, last locate time: " + (jCurrentTimeMillis - this.h) + "ms ago");
            return;
        }
        if (this.d.hasMessages(1002)) {
            Logger.dd("CustomGeofenAction", "Remove pending locate message");
            this.d.removeMessages(1002);
        }
        this.d.sendEmptyMessage(1002);
        this.h = jCurrentTimeMillis;
    }
}

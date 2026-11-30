package cn.jiguang.commons.J;

import android.content.Context;
import android.location.GnssStatus$Callback;
import android.location.GpsStatus$Listener;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import android.os.HandlerThread;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.L.q;
import cn.jiguang.commons.L.u;
import cn.jiguang.commons.p001c.m;
import com.amap.api.services.geocoder.GeocodeSearch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private final AtomicReference a;
    private final AtomicReference c;
    private final AtomicLong d;
    private final AtomicLong e;
    private final AtomicInteger f;
    private final AtomicBoolean g;
    private final AtomicReference h;
    private final HandlerThread i;
    private Handler j;
    private GnssStatus$Callback k;
    private GpsStatus$Listener l;

    private a() {
        this.a = new AtomicReference();
        this.c = new AtomicReference();
        this.d = new AtomicLong(0L);
        this.e = new AtomicLong(0L);
        this.f = new AtomicInteger(0);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicReference();
        HandlerThread handlerThread = new HandlerThread("jg_c_v2", 5);
        this.i = handlerThread;
        handlerThread.start();
        this.j = new Handler(handlerThread.getLooper());
        cn.jiguang.commons.w.a.a("GpsStatusManager", "gps helper init ok");
    }

    private void a(m mVar, a$f a_f) {
        this.f.incrementAndGet();
        this.e.set(System.currentTimeMillis());
        cn.jiguang.commons.w.a.a("GpsStatusManager", "attempt location, count:" + this.f.get());
        Location locationG = g();
        if (!c(locationG)) {
            cn.jiguang.commons.w.a.f("GpsStatusManager", "invalid gps location");
            return;
        }
        Location location = (Location) this.a.get();
        float fC = mVar.c("gps_update_distance");
        if (location == null || locationG.distanceTo(location) >= fC) {
            a(locationG, a_f);
        } else {
            cn.jiguang.commons.w.a.a("GpsStatusManager", "location not updated - distance threshold not met");
        }
    }

    private void d(a$f a_f) {
        if (c((Location) this.a.get())) {
            cn.jiguang.commons.w.a.a("GpsStatusManager", "use cached location on timeout");
            a_f.c(a((Location) this.a.get()));
            return;
        }
        Location locationC = c();
        cn.jiguang.commons.w.a.a("GpsStatusManager", "use coarse location");
        if (c(locationC)) {
            a_f.c(a(locationC));
        } else {
            a_f.a("No valid location available");
        }
    }

    private void e(a$f a_f) {
        if (!c((Location) this.a.get())) {
            a_f.a("Max attempts reached without valid location");
        } else {
            cn.jiguang.commons.w.a.a("GpsStatusManager", "use cached location after max attempts");
            a_f.c(a((Location) this.a.get()));
        }
    }

    private void f(a$f a_f) {
        Location location = (Location) this.a.get();
        if (!c(location)) {
            cn.jiguang.commons.w.a.f("GpsStatusManager", "no valid cached location");
            return;
        }
        cn.jiguang.commons.w.a.a("GpsStatusManager", "use cached location, remaining:" + (a() / 1000) + "s");
        a_f.c(a(location));
        i();
    }

    private void g(a$f a_f) {
        this.k = new a$b(this, a_f);
        if (f().registerGnssStatusCallback(this.k, this.j)) {
            cn.jiguang.commons.w.a.a("GpsStatusManager", "gnss callback registered");
        } else {
            a_f.a("Failed to register GNSS callback");
            i();
        }
    }

    private void h(a$f a_f) {
        this.l = new a$c(this, a_f);
        try {
            f().addGpsStatusListener(this.l);
            cn.jiguang.commons.w.a.a("GpsStatusManager", "gps listener registered");
        } catch (Exception e) {
            a_f.a("Failed to register GPS listener: " + e.getMessage());
            i();
        }
    }

    private void i() {
        try {
            try {
                Handler handlerD = d();
                if (handlerD != null) {
                    handlerD.removeCallbacksAndMessages(null);
                }
                if (h() && this.k != null) {
                    f().unregisterGnssStatusCallback(this.k);
                    this.k = null;
                } else if (this.l != null) {
                    f().removeGpsStatusListener(this.l);
                    this.l = null;
                }
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("GpsStatusManager", "stop gps err:" + e.getMessage());
            }
        } finally {
            this.g.set(false);
        }
    }

    private void j(a$f a_f) {
        Handler handlerD = d();
        if (handlerD == null) {
            a_f.a("Internal error");
        } else {
            handlerD.postDelayed(new a$d(this, a_f), 20000L);
        }
    }

    private boolean k(a$f a_f) {
        if (this.f.get() < 3) {
            return false;
        }
        e(a_f);
        i();
        return true;
    }

    public void c(m mVar, a$f a_f) {
        Handler handlerD = d();
        if (handlerD == null) {
            cn.jiguang.commons.w.a.c("GpsStatusManager", "cannot get gps handler");
            a_f.a("Internal error");
            cn.jiguang.commons.A.a.f().i(3035);
        } else if (!u.k()) {
            cn.jiguang.commons.w.a.f("GpsStatusManager", "location permission denied");
            a_f.a("Location permission not granted");
            cn.jiguang.commons.A.a.f().i(3018);
        } else {
            if (q.g().i()) {
                handlerD.post(new a$a(this, a_f, mVar));
                return;
            }
            cn.jiguang.commons.w.a.f("GpsStatusManager", "gps disabled");
            a_f.a("GPS is disabled");
            cn.jiguang.commons.A.a.f().i(3024);
        }
    }

    private Location g() {
        return a(GeocodeSearch.GPS);
    }

    public static a e() {
        return a$e.a();
    }

    private boolean h() {
        return true;
    }

    private LocationManager f() {
        Context contextA;
        LocationManager locationManager = (LocationManager) this.h.get();
        if (locationManager != null || (contextA = h.a()) == null) {
            return locationManager;
        }
        LocationManager locationManager2 = (LocationManager) contextA.getSystemService("location");
        this.h.set(locationManager2);
        return locationManager2;
    }

    private Handler d() {
        if (!this.i.isAlive()) {
            cn.jiguang.commons.w.a.c("GpsStatusManager", "handler thread not alive");
            return null;
        }
        Handler handler = this.j;
        if (handler != null) {
            return handler;
        }
        Handler handler2 = new Handler(this.i.getLooper());
        this.j = handler2;
        return handler2;
    }

    public static /* synthetic */ void d(a aVar) {
        aVar.i();
    }

    private void d(m mVar, a$f a_f) {
        if (f() == null) {
            a_f.a("LocationManager not available");
            cn.jiguang.commons.A.a.f().i(3019);
        } else {
            if (!this.g.compareAndSet(false, true)) {
                a_f.a("GPS already listening");
                return;
            }
            try {
                a(mVar);
                i(a_f);
                j(a_f);
                cn.jiguang.commons.w.a.a("GpsStatusManager", "gps listening started");
            } catch (Exception e) {
                a(a_f, e);
            }
        }
    }

    public /* synthetic */ a(a$a a_a) {
        this();
    }

    private void i(a$f a_f) {
        if (h()) {
            g(a_f);
        } else {
            h(a_f);
        }
    }

    public static /* synthetic */ Location a(a aVar) {
        return aVar.g();
    }

    private Location a(String str) {
        try {
            Location locationA = q.g().a(f(), str);
            cn.jiguang.commons.w.a.a("GpsStatusManager", "lk from " + str);
            if (!c(locationA)) {
                return null;
            }
            a(str, locationA);
            return locationA;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("GpsStatusManager", "get loc err:" + e.getMessage());
            return null;
        }
    }

    private String a(Location location) {
        if (location == null) {
            return null;
        }
        return String.format("%d|%s|%f|%f|%f|%f|%f", Long.valueOf(System.currentTimeMillis()), location.getProvider(), Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Double.valueOf(location.getAltitude()), Float.valueOf(location.getBearing()), Float.valueOf(location.getAccuracy()));
    }

    private void a(Location location, a$f a_f) {
        this.a.set(new Location(location));
        a_f.c(a(location));
        i();
    }

    private void a(a$f a_f) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m mVar = (m) this.c.get();
        long jC = mVar.c("gps_update_interval");
        cn.jiguang.commons.w.a.a("GpsStatusManager", "attempt location update");
        if (jCurrentTimeMillis - this.d.get() > jC) {
            this.d.set(jCurrentTimeMillis);
            this.f.set(0);
            cn.jiguang.commons.w.a.a("GpsStatusManager", "gps interval reset");
        }
        if (jCurrentTimeMillis - this.e.get() >= 2000) {
            a(mVar, a_f);
        } else {
            f(a_f);
        }
    }

    private void a(a$f a_f, Exception exc) {
        String str = "Error: " + exc.getMessage();
        cn.jiguang.commons.w.a.c("GpsStatusManager", "generic err:" + exc.getMessage());
        a_f.a(str);
        i();
    }

    public static /* synthetic */ void a(a aVar, a$f a_f) {
        aVar.c(a_f);
    }

    public static /* synthetic */ void a(a aVar, m mVar, a$f a_f) {
        aVar.d(mVar, a_f);
    }

    private void a(m mVar) {
        this.c.set(mVar);
        this.d.set(System.currentTimeMillis());
        this.e.set(0L);
        this.f.set(0);
        this.a.set(null);
    }

    private long a() {
        m mVar = (m) this.c.get();
        if (mVar != null) {
            return ((long) mVar.c("gps_update_interval")) - Math.abs(System.currentTimeMillis() - this.e.get());
        }
        return 0L;
    }

    private void a(String str, Location location) {
        cn.jiguang.commons.w.a.a("GpsStatusManager", String.format("%s location - lat: %f, lon: %f, acc: %f, time: %d", str, Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()), Float.valueOf(location.getAccuracy()), Long.valueOf(location.getTime())));
    }

    public static /* synthetic */ boolean a(a aVar, Location location) {
        return aVar.c(location);
    }

    public static /* synthetic */ String c(a aVar, Location location) {
        return aVar.a(location);
    }

    public static /* synthetic */ AtomicBoolean c(a aVar) {
        return aVar.g;
    }

    private void c(a$f a_f) {
        try {
            if (k(a_f)) {
                cn.jiguang.commons.w.a.a("GpsStatusManager", "session terminated - max attempts");
            } else {
                a(a_f);
            }
        } catch (Exception e) {
            c(a_f, e);
        }
    }

    private void c(a$f a_f, Exception exc) {
        cn.jiguang.commons.w.a.f("GpsStatusManager", "location err:" + exc.getMessage());
        a_f.a("Error: " + exc.getMessage());
        i();
    }

    public static /* synthetic */ void c(a aVar, a$f a_f) {
        aVar.d(a_f);
    }

    private Location c() {
        return a("network");
    }

    private boolean c(Location location) {
        return (location == null || location.getLatitude() == 0.0d || location.getLongitude() == 0.0d) ? false : true;
    }
}

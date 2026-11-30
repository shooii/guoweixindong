package cn.jiguang.commons.L;

import android.content.Context;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build$VERSION;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import cn.jiguang.commons.C.a$g;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class q {
    private static final String[] m = {"passive", "network", GeocodeSearch.GPS};
    private final LocationManager a;
    private volatile HandlerThread c;
    private volatile Handler d;
    private final AtomicReference e;
    private final AtomicReference f;
    private final AtomicReference g;
    private final AtomicReference h;
    private final AtomicBoolean i;
    private final AtomicBoolean j;
    private final ConcurrentHashMap k;
    private final Runnable l;

    private q() {
        this.e = new AtomicReference();
        this.f = new AtomicReference();
        this.g = new AtomicReference();
        this.h = new AtomicReference();
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new ConcurrentHashMap();
        this.l = new q$a(this);
        Context contextA = h.a();
        this.a = contextA != null ? (LocationManager) contextA.getSystemService("location") : null;
    }

    private cn.jiguang.commons.p001c.j a(boolean z) {
        String str;
        try {
            boolean z2 = false;
            Location location = null;
            for (String str2 : m) {
                try {
                    if (d(str2)) {
                        Location locationA = a(this.a, str2);
                        if (locationA != null) {
                            cn.jiguang.commons.w.a.a("LocationUtils", "loc:lk:" + str2 + ":ok");
                        }
                        if (a(locationA, location)) {
                            location = locationA;
                        }
                    }
                } catch (Exception e) {
                    cn.jiguang.commons.w.a.f("LocationUtils", "loc:lk:" + str2 + ":err:" + e.getMessage());
                }
            }
            if (location != null) {
                long jAbs = Math.abs(System.currentTimeMillis() - location.getTime());
                boolean z3 = jAbs < 40000;
                if (z && jAbs < 300000) {
                    z2 = true;
                }
                str = (z3 || z2) ? "loc:lk:null" : "loc:lk:old:age=" + jAbs + "ms";
                cn.jiguang.commons.w.a.a("LocationUtils", "loc:lk:valid:age=" + jAbs + "ms,provider=" + location.getProvider());
                return a(location);
            }
            cn.jiguang.commons.w.a.a("LocationUtils", str);
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:lk:err:" + e2.getMessage());
        }
        return null;
    }

    private void c() {
        if (this.c == null || !this.c.isAlive()) {
            synchronized (this) {
                try {
                    if (this.c == null || !this.c.isAlive()) {
                        this.c = new HandlerThread("jg_c_location");
                        this.c.start();
                        this.d = new Handler(this.c.getLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private boolean d(String str) {
        try {
            LocationManager locationManager = this.a;
            return locationManager != null && locationManager.isProviderEnabled(str);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:provider:err:" + e.getMessage());
            return false;
        }
    }

    private cn.jiguang.commons.p001c.j e(String str) {
        cn.jiguang.commons.p001c.j jVarE;
        String strA = a(str);
        if (strA == null) {
            cn.jiguang.commons.p001c.j jVarA = a(true);
            if (jVarA != null) {
                return jVarA;
            }
            cn.jiguang.commons.p001c.j jVarH = h();
            if (jVarH != null) {
                return jVarH;
            }
            return null;
        }
        if (!cn.jiguang.commons.p005g.l.a().a(1502)) {
            return null;
        }
        this.f.set(strA);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.g.set(countDownLatch);
        LocationListener locationListenerA = a(countDownLatch);
        this.h.set(locationListenerA);
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                k();
                boolean zAwait = countDownLatch.await(c(strA), TimeUnit.MILLISECONDS);
                long jAbs = Math.abs(System.currentTimeMillis() - jCurrentTimeMillis) / 1000;
                if (!zAwait) {
                    cn.jiguang.commons.w.a.f("LocationUtils", "loc:req_timeout:" + strA + ":" + jAbs + "s");
                    cn.jiguang.commons.p001c.j jVarA2 = a(true);
                    if (jVarA2 != null) {
                        return jVarA2;
                    }
                    if (str == null) {
                        cn.jiguang.commons.w.a.a("LocationUtils", "loc:req_retry");
                        jVarE = e(strA);
                    }
                    return null;
                }
                cn.jiguang.commons.w.a.a("LocationUtils", "loc:req_ok:time=" + jAbs + "s");
                jVarE = (cn.jiguang.commons.p001c.j) this.e.get();
                return jVarE;
            } catch (InterruptedException e) {
                cn.jiguang.commons.w.a.f("LocationUtils", "loc:err:interrupted:" + e.getMessage());
                Thread.currentThread().interrupt();
            }
        } finally {
            a(locationListenerA);
            a();
        }
    }

    private cn.jiguang.commons.p001c.j f() {
        Integer numValueOf = Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE);
        cn.jiguang.commons.w.a.a("LocationUtils", "loc:start");
        cn.jiguang.commons.p001c.j jVarD = d();
        if (jVarD != null) {
            cn.jiguang.commons.w.a.a("LocationUtils", "loc:cache_hit:lat=" + jVarD.e + ",lng=" + jVarD.f);
            cn.jiguang.commons.A.a.f().h(numValueOf);
        } else {
            cn.jiguang.commons.w.a.a("LocationUtils", "loc:cache_miss");
            jVarD = h();
            if (jVarD == null) {
                cn.jiguang.commons.w.a.a("LocationUtils", "loc:sp_miss");
                cn.jiguang.commons.w.a.a("LocationUtils", "loc:no_data:trigger_bg");
                cn.jiguang.commons.A.a.f().h((Object) 3001);
                l();
                return null;
            }
            cn.jiguang.commons.w.a.a("LocationUtils", "loc:sp_hit:lat=" + jVarD.e + ",lng=" + jVarD.f);
            cn.jiguang.commons.A.a.f().h(numValueOf);
            this.e.set(jVarD);
        }
        l();
        return jVarD;
    }

    public static q g() {
        return q$e.a();
    }

    private boolean j() {
        cn.jiguang.commons.A.a aVarF;
        int i;
        if (this.a == null) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:err:mgr_null");
            aVarF = cn.jiguang.commons.A.a.f();
            i = 3019;
        } else if (!u.k()) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:err:no_perm");
            aVarF = cn.jiguang.commons.A.a.f();
            i = 3018;
        } else {
            if (i()) {
                return true;
            }
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:err:service_disabled");
            aVarF = cn.jiguang.commons.A.a.f();
            i = 3024;
        }
        aVarF.h(Integer.valueOf(i));
        return false;
    }

    private void k() {
        Object obj;
        try {
            c();
            String str = (String) this.f.get();
            LocationListener locationListener = (LocationListener) this.h.get();
            if (this.a == null || str == null || locationListener == null) {
                cn.jiguang.commons.w.a.f("LocationUtils", "loc:req_err:null_param");
                obj = this.g.get();
            } else if (d(str)) {
                this.d.post(new q$c(this, str, locationListener));
                return;
            } else {
                cn.jiguang.commons.w.a.f("LocationUtils", "loc:req_err:provider_disabled:".concat(str));
                obj = this.g.get();
            }
            c((CountDownLatch) obj);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:req_err:" + e.getMessage());
            c((CountDownLatch) this.g.get());
        }
    }

    private void l() {
        if (this.j.compareAndSet(false, true)) {
            cn.jiguang.commons.C.a.c().a(this.l, a$g.LIGHT_TASK);
        } else {
            cn.jiguang.commons.w.a.a("LocationUtils", "loc:bg:skip:running");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.atomic.AtomicBoolean] */
    private void m() {
        try {
            try {
                cn.jiguang.commons.w.a.a("LocationUtils", "loc:bg:start request");
                cn.jiguang.commons.w.a.a("LocationUtils", e(null) != null ? "loc:bg:ok" : "loc:bg:failed");
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("LocationUtils", "loc:bg:err:" + e.getMessage());
            }
        } finally {
            this.j.set(false);
            cn.jiguang.commons.w.a.a("LocationUtils", "loc:bg:done");
        }
    }

    public cn.jiguang.commons.p001c.j h() {
        try {
            String strA = ac.a().a("loc_gps_cache", (String) null);
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strA);
            cn.jiguang.commons.p001c.j jVar = new cn.jiguang.commons.p001c.j();
            jVar.e = jSONObject.optDouble("lat", 0.0d);
            jVar.f = jSONObject.optDouble("lng", 0.0d);
            jVar.i = jSONObject.optDouble("acc", 0.0d);
            jVar.g = jSONObject.optDouble("alt", 0.0d);
            jVar.h = jSONObject.optDouble("bearing", 0.0d);
            jVar.j = jSONObject.optDouble("speed", 0.0d);
            jVar.a = jSONObject.optLong(DeepLinkPresetEvent.UMEventParamTime, 0L);
            jVar.c = jSONObject.optLong("fetch", 0L);
            jVar.k = jSONObject.optString("provider", "");
            jVar.l = jSONObject.optBoolean("mock", false);
            if (jVar.e == 0.0d && jVar.f == 0.0d) {
                return null;
            }
            return jVar;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:sp:err:" + e.getMessage());
            return null;
        }
    }

    public boolean i() {
        try {
            LocationManager locationManager = this.a;
            if (locationManager != null) {
                if (Build$VERSION.SDK_INT >= 31) {
                    return locationManager.isLocationEnabled();
                }
                return locationManager.isProviderEnabled(GeocodeSearch.GPS) || this.a.isProviderEnabled("network") || this.a.isProviderEnabled("passive");
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("LocationUtils", "gps:err:check:" + e.getMessage());
        }
        return false;
    }

    public static /* synthetic */ AtomicReference d(q qVar) {
        return qVar.g;
    }

    private cn.jiguang.commons.p001c.j d() {
        cn.jiguang.commons.p001c.j jVar = (cn.jiguang.commons.p001c.j) this.e.get();
        if (jVar == null || Math.abs(System.currentTimeMillis() - jVar.a) >= 40000) {
            return null;
        }
        return jVar;
    }

    public static /* synthetic */ LocationManager c(q qVar) {
        return qVar.a;
    }

    private long c(String str) {
        if (str == null) {
            return 5000L;
        }
        if (str.equals("passive")) {
            return 2000L;
        }
        return !str.equals(GeocodeSearch.GPS) ? 5000L : 8000L;
    }

    private void c(cn.jiguang.commons.p001c.j jVar) {
        if (jVar == null) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:err:cache_null");
            return;
        }
        cn.jiguang.commons.w.a.a("LocationUtils", "loc:cache:updating");
        this.e.set(jVar);
        this.i.set(true);
        cn.jiguang.commons.p002d.c.a().a(1502, jVar);
        a(jVar);
        cn.jiguang.commons.w.a.a("LocationUtils", "loc:cache:updated");
    }

    private void c(CountDownLatch countDownLatch) {
        if (countDownLatch != null) {
            try {
                if (countDownLatch.getCount() > 0) {
                    countDownLatch.countDown();
                }
            } catch (Exception e) {
                cn.jiguang.commons.w.a.f("LocationUtils", "loc:signal:err:" + e.getMessage());
            }
        }
    }

    public /* synthetic */ q(q$a q_a) {
        this();
    }

    private LocationListener a(CountDownLatch countDownLatch) {
        return new q$b(this, countDownLatch);
    }

    private cn.jiguang.commons.p001c.j a(Location location) {
        if (location == null) {
            return null;
        }
        cn.jiguang.commons.p001c.j jVar = new cn.jiguang.commons.p001c.j();
        jVar.e = location.getLatitude();
        jVar.f = location.getLongitude();
        jVar.i = location.getAccuracy();
        jVar.h = location.getBearing();
        jVar.j = location.getSpeed();
        jVar.g = location.getAltitude();
        jVar.k = location.getProvider();
        jVar.a = location.getTime();
        jVar.c = System.currentTimeMillis();
        jVar.l = location.isFromMockProvider();
        return jVar;
    }

    public static /* synthetic */ cn.jiguang.commons.p001c.j a(q qVar, Location location) {
        return qVar.a(location);
    }

    public cn.jiguang.commons.p001c.j e() {
        if (j()) {
            return f();
        }
        return null;
    }

    public Location a(LocationManager locationManager, String str) {
        StringBuilder sb;
        Location lastKnownLocation = null;
        if (locationManager == null || str == null) {
            cn.jiguang.commons.w.a.f("LocationUtils", "get:null_param");
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        q$d q_d = (q$d) this.k.get(str);
        if (q_d != null && q_d.a(jCurrentTimeMillis)) {
            cn.jiguang.commons.w.a.a("LocationUtils", "hit:".concat(str));
            return q_d.a;
        }
        try {
            lastKnownLocation = cn.jiguang.commons.p005g.l.a().a(1502) ? locationManager.getLastKnownLocation(str) : null;
            StringBuilder sb2 = new StringBuilder("call:");
            sb2.append(str);
            sb2.append(":ret=");
            sb2.append(lastKnownLocation != null);
            cn.jiguang.commons.w.a.a("LocationUtils", sb2.toString());
        } catch (SecurityException e) {
            e = e;
            sb = new StringBuilder("err:perm:");
            sb.append(str);
            sb.append(":");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("LocationUtils", sb.toString());
        } catch (Exception e2) {
            e = e2;
            sb = new StringBuilder("err:");
            sb.append(str);
            sb.append(":");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.f("LocationUtils", sb.toString());
        }
        this.k.put(str, new q$d(lastKnownLocation, jCurrentTimeMillis));
        return lastKnownLocation;
    }

    private String a(String str) {
        boolean z = this.i.get();
        for (String str2 : m) {
            if (!str2.equals(str) && ((z || !"passive".equals(str2)) && d(str2))) {
                cn.jiguang.commons.w.a.a("LocationUtils", "loc:best_provider:".concat(str2));
                return str2;
            }
        }
        cn.jiguang.commons.w.a.f("LocationUtils", "loc:no_provider");
        return null;
    }

    private void a() {
        try {
            a((LocationListener) this.h.get());
            c((CountDownLatch) this.g.get());
            this.g.set(null);
            this.h.set(null);
            this.f.set(null);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:err:cleanup:" + e.getMessage());
        }
    }

    private void a(LocationListener locationListener) {
        try {
            LocationManager locationManager = this.a;
            if (locationManager == null || locationListener == null) {
                return;
            }
            locationManager.removeUpdates(locationListener);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("LocationUtils", "loc:err:remove_updates:" + e.getMessage());
        }
    }

    public static /* synthetic */ void a(q qVar) {
        qVar.m();
    }

    public static /* synthetic */ void a(q qVar, cn.jiguang.commons.p001c.j jVar) {
        qVar.c(jVar);
    }

    public static /* synthetic */ void a(q qVar, CountDownLatch countDownLatch) {
        qVar.c(countDownLatch);
    }

    private void a(cn.jiguang.commons.p001c.j jVar) {
        String str;
        if (jVar == null) {
            str = "loc:sp:save:null";
        } else {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lat", jVar.e);
                jSONObject.put("lng", jVar.f);
                jSONObject.put("acc", jVar.i);
                jSONObject.put("alt", jVar.g);
                jSONObject.put("bearing", jVar.h);
                jSONObject.put("speed", jVar.j);
                jSONObject.put(DeepLinkPresetEvent.UMEventParamTime, jVar.a);
                jSONObject.put("fetch", jVar.c);
                String str2 = jVar.k;
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put("provider", str2);
                jSONObject.put("mock", jVar.l);
                String string = jSONObject.toString();
                cn.jiguang.commons.w.a.a("LocationUtils", "loc:sp:saving:data=" + string);
                ac.a().c("loc_gps_cache", string);
                cn.jiguang.commons.w.a.a("LocationUtils", "loc:sp:saved");
                return;
            } catch (Exception e) {
                str = "loc:sp:save:err:" + e.getMessage();
            }
        }
        cn.jiguang.commons.w.a.f("LocationUtils", str);
    }

    private boolean a(Location location, Location location2) {
        if (location == null) {
            return false;
        }
        if (location2 == null) {
            return true;
        }
        long time = location.getTime() - location2.getTime();
        if (time > 120000) {
            return true;
        }
        if (time < -120000) {
            return false;
        }
        float accuracy = location.getAccuracy() - location2.getAccuracy();
        return accuracy < BitmapDescriptorFactory.HUE_RED || (time > 0 && accuracy <= 200.0f);
    }
}

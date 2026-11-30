package com.amap.api.mapcore2d;

import android.content.Context;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.Looper;
import com.amap.api.maps2d.CoordinateConverter;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ga {
    Context a;
    LocationManager b;
    Object g;
    volatile long c = 0;
    volatile boolean d = false;
    boolean e = false;
    volatile Inner_3dMap_location f = null;
    boolean h = false;
    boolean i = false;
    LocationListener j = new ga$1(this);

    public ga(Context context) {
        this.g = null;
        if (context == null) {
            return;
        }
        this.a = context;
        e();
        try {
            if (this.g == null && !this.i) {
                this.g = this.h ? Class.forName("com.amap.api.maps.CoordinateConverter").getConstructor(Context.class).newInstance(context) : CoordinateConverter.class.getConstructor(null).newInstance(null);
            }
        } catch (Throwable unused) {
        }
        if (this.b == null) {
            this.b = (LocationManager) this.a.getSystemService("location");
        }
    }

    private void e() {
        try {
            Class.forName("com.amap.api.maps.CoordinateConverter");
            this.h = true;
        } catch (Throwable unused) {
        }
    }

    private void f() {
        try {
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = this.a.getMainLooper();
            }
            Looper looper = looperMyLooper;
            try {
                this.b.sendExtraCommand(GeocodeSearch.GPS, "force_xtra_injection", new Bundle());
            } catch (Throwable unused) {
            }
            this.b.requestLocationUpdates(GeocodeSearch.GPS, 800L, BitmapDescriptorFactory.HUE_RED, this.j, looper);
        } catch (SecurityException unused2) {
        } catch (Throwable th) {
            gu.a(th, "MAPGPSLocation", "requestLocationUpdates");
        }
    }

    private void g() {
        this.d = false;
        this.c = 0L;
        this.f = null;
    }

    public final void a() {
        if (this.e) {
            return;
        }
        f();
        this.e = true;
    }

    public final void b() {
        LocationListener locationListener;
        this.e = false;
        g();
        LocationManager locationManager = this.b;
        if (locationManager == null || (locationListener = this.j) == null) {
            return;
        }
        locationManager.removeUpdates(locationListener);
    }

    public final boolean c() {
        if (!this.d) {
            return false;
        }
        if (gy.b() - this.c <= 10000) {
            return true;
        }
        this.f = null;
        return false;
    }

    public final Inner_3dMap_location d() {
        double[] dArrA;
        Object objA;
        Object objNewInstance;
        if (this.f == null) {
            return null;
        }
        Inner_3dMap_location inner_3dMap_locationClone = this.f.clone();
        if (inner_3dMap_locationClone != null && inner_3dMap_locationClone.getErrorCode() == 0) {
            try {
                if (this.g != null) {
                    if (gu.a(inner_3dMap_locationClone.getLatitude(), inner_3dMap_locationClone.getLongitude())) {
                        Object[] objArr = {"GPS"};
                        Class[] clsArr = {String.class};
                        boolean z = this.h;
                        Class cls = Double.TYPE;
                        if (z) {
                            objA = gw.a("com.amap.api.maps.CoordinateConverter$CoordType", "valueOf", objArr, (Class<?>[]) clsArr);
                            objNewInstance = Class.forName("com.amap.api.maps.model.LatLng").getConstructor(cls, cls).newInstance(Double.valueOf(inner_3dMap_locationClone.getLatitude()), Double.valueOf(inner_3dMap_locationClone.getLongitude()));
                        } else {
                            objA = gw.a("com.amap.api.maps2d.CoordinateConverter$CoordType", "valueOf", objArr, (Class<?>[]) clsArr);
                            com.amap.api.maps2d.model.f fVar = LatLng.CREATOR;
                            objNewInstance = LatLng.class.getConstructor(cls, cls).newInstance(Double.valueOf(inner_3dMap_locationClone.getLatitude()), Double.valueOf(inner_3dMap_locationClone.getLongitude()));
                        }
                        gw.a(this.g, "coord", objNewInstance);
                        gw.a(this.g, "from", objA);
                        Object objA2 = gw.a(this.g, "convert", new Object[0]);
                        double dDoubleValue = ((Double) objA2.getClass().getDeclaredField("latitude").get(objA2)).doubleValue();
                        double dDoubleValue2 = ((Double) objA2.getClass().getDeclaredField("longitude").get(objA2)).doubleValue();
                        inner_3dMap_locationClone.setLatitude(dDoubleValue);
                        inner_3dMap_locationClone.setLongitude(dDoubleValue2);
                        return inner_3dMap_locationClone;
                    }
                } else if (this.i && gu.a(inner_3dMap_locationClone.getLatitude(), inner_3dMap_locationClone.getLongitude()) && (dArrA = fy.a(inner_3dMap_locationClone.getLongitude(), inner_3dMap_locationClone.getLatitude())) != null) {
                    inner_3dMap_locationClone.setLatitude(dArrA[1]);
                    inner_3dMap_locationClone.setLongitude(dArrA[0]);
                }
            } catch (Throwable unused) {
            }
        }
        return inner_3dMap_locationClone;
    }
}

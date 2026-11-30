package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.geocoder.GeocodeSearch;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationListener;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationManagerBase;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationOption;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationOption$Inner_3dMap_Enum_LocationMode;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gd implements Inner_3dMap_locationManagerBase {
    Context a;
    ArrayList<Inner_3dMap_locationListener> b = new ArrayList<>();
    Object c = new Object();
    Handler d = null;
    gd$a e = null;
    Handler f = null;
    Inner_3dMap_locationOption g = new Inner_3dMap_locationOption();
    gh h = null;
    Inner_3dMap_locationOption$Inner_3dMap_Enum_LocationMode i = Inner_3dMap_locationOption$Inner_3dMap_Enum_LocationMode.Hight_Accuracy;
    boolean j = false;

    public gd(Context context) {
        this.a = null;
        if (context == null) {
            xm5.a("Context参数不能为null");
            throw null;
        }
        this.a = context.getApplicationContext();
        e();
    }

    private void e() {
        try {
            this.d = Looper.myLooper() == null ? new gf(this.a.getMainLooper(), this) : new gf(this);
        } catch (Throwable th) {
            gu.a(th, "MapLocationManager", "initResultHandler");
        }
        try {
            gd$a gd_a = new gd$a("locaitonClientActionThread", this);
            this.e = gd_a;
            gd_a.setPriority(5);
            this.e.start();
            this.f = a(this.e.getLooper());
        } catch (Throwable th2) {
            gu.a(th2, "MapLocationManager", "initActionThreadAndActionHandler");
        }
    }

    private void f() {
        synchronized (this.c) {
            try {
                Handler handler = this.f;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                this.f = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Inner_3dMap_location inner_3dMap_location) {
        if (inner_3dMap_location != null) {
            try {
                if (gk.a(inner_3dMap_location)) {
                    gb.a = inner_3dMap_location;
                }
            } catch (Throwable th) {
                gu.a(th, "MapLocationManager", "callBackLocation");
                return;
            }
        }
        if (this.j) {
            if (!GeocodeSearch.GPS.equalsIgnoreCase(inner_3dMap_location.getProvider())) {
                inner_3dMap_location.setProvider("lbs");
            }
            inner_3dMap_location.setAltitude(gy.b(inner_3dMap_location.getAltitude()));
            inner_3dMap_location.setBearing(gy.a(inner_3dMap_location.getBearing()));
            inner_3dMap_location.setSpeed(gy.a(inner_3dMap_location.getSpeed()));
            ArrayList<Inner_3dMap_locationListener> arrayList = this.b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Inner_3dMap_locationListener inner_3dMap_locationListener = arrayList.get(i);
                i++;
                inner_3dMap_locationListener.onLocationChanged(inner_3dMap_location);
            }
        }
        if (this.g.isOnceLocation()) {
            c();
        }
    }

    public final void b() {
        long interval = 1000;
        try {
            gh ghVar = this.h;
            if (ghVar != null) {
                ghVar.a();
            }
            if (this.g.isOnceLocation()) {
                return;
            }
            a(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT, null, this.g.getInterval() >= 1000 ? this.g.getInterval() : 1000L);
        } catch (Throwable th) {
            try {
                gu.a(th, "MapLocationManager", "doGetLocation");
            } finally {
                if (!this.g.isOnceLocation()) {
                    a(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT, null, this.g.getInterval() >= 1000 ? this.g.getInterval() : 1000L);
                }
            }
        }
    }

    public final void c() {
        try {
            this.j = false;
            a(1004);
            a(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
            gh ghVar = this.h;
            if (ghVar != null) {
                ghVar.c();
            }
        } catch (Throwable th) {
            gu.a(th, "MapLocationManager", "doStopLocation");
        }
    }

    public final void d() {
        c();
        gh ghVar = this.h;
        if (ghVar != null) {
            ghVar.d();
        }
        ArrayList<Inner_3dMap_locationListener> arrayList = this.b;
        if (arrayList != null) {
            arrayList.clear();
            this.b = null;
        }
        f();
        gd$a gd_a = this.e;
        if (gd_a != null) {
            try {
                gw.a(gd_a, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
            } catch (Throwable unused) {
                this.e.quit();
            }
        }
        this.e = null;
        Handler handler = this.d;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.d = null;
        }
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_locationManagerBase
    public void destroy() {
        try {
            a(AMapException.CODE_AMAP_INVALID_USER_DOMAIN, null, 0L);
        } catch (Throwable th) {
            gu.a(th, "MapLocationManager", "stopLocation");
        }
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_locationManagerBase
    public Inner_3dMap_location getLastKnownLocation() {
        return gb.a;
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_locationManagerBase
    public void setLocationListener(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        try {
            a(1002, inner_3dMap_locationListener, 0L);
        } catch (Throwable th) {
            gu.a(th, "MapLocationManager", "setLocationListener");
        }
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_locationManagerBase
    public void setLocationOption(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        try {
            a(1001, inner_3dMap_locationOption, 0L);
        } catch (Throwable th) {
            gu.a(th, "LocationClientManager", "setLocationOption");
        }
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_locationManagerBase
    public void startLocation() {
        try {
            a(1004, null, 0L);
        } catch (Throwable th) {
            gu.a(th, "MapLocationManager", "startLocation");
        }
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_locationManagerBase
    public void stopLocation() {
        try {
            a(AMapException.CODE_AMAP_INVALID_USER_IP, null, 0L);
        } catch (Throwable th) {
            gu.a(th, "MapLocationManager", "stopLocation");
        }
    }

    @Override // com.autonavi.amap.mapcore2d.Inner_3dMap_locationManagerBase
    public void unRegisterLocationListener(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        try {
            a(1003, inner_3dMap_locationListener, 0L);
        } catch (Throwable th) {
            gu.a(th, "MapLocationManager", "stopLocation");
        }
    }

    public final void a() {
        try {
            if (this.j) {
                return;
            }
            this.j = true;
            a(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT, null, 0L);
        } catch (Throwable th) {
            gu.a(th, "MapLocationManager", "doStartLocation");
        }
    }

    private void a(int i) {
        synchronized (this.c) {
            try {
                Handler handler = this.f;
                if (handler != null) {
                    handler.removeMessages(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void a(int i, Object obj, long j) {
        synchronized (this.c) {
            try {
                if (this.f != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    messageObtain.obj = obj;
                    this.f.sendMessageDelayed(messageObtain, j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private Handler a(Looper looper) {
        ge geVar;
        synchronized (this.c) {
            geVar = new ge(looper, this);
            this.f = geVar;
        }
        return geVar;
    }

    public final void a(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        try {
            if (inner_3dMap_locationListener == null) {
                throw new IllegalArgumentException("listener参数不能为null");
            }
            ArrayList<Inner_3dMap_locationListener> arrayList = this.b;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.b = arrayList;
            }
            if (arrayList.contains(inner_3dMap_locationListener)) {
                return;
            }
            this.b.add(inner_3dMap_locationListener);
        } catch (Throwable th) {
            gu.a(th, "MapLocationManager", "doSetLocationListener");
        }
    }

    public final void b(Inner_3dMap_locationListener inner_3dMap_locationListener) {
        if (inner_3dMap_locationListener != null) {
            try {
                if (!this.b.isEmpty() && this.b.contains(inner_3dMap_locationListener)) {
                    this.b.remove(inner_3dMap_locationListener);
                }
            } catch (Throwable th) {
                gu.a(th, "MapLocationManager", "doUnregisterListener");
                return;
            }
        }
        if (this.b.isEmpty()) {
            c();
        }
    }

    public final void a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        Inner_3dMap_locationOption inner_3dMap_locationOption2;
        this.g = inner_3dMap_locationOption;
        if (inner_3dMap_locationOption == null) {
            inner_3dMap_locationOption2 = new Inner_3dMap_locationOption();
            this.g = inner_3dMap_locationOption2;
        } else {
            inner_3dMap_locationOption2 = inner_3dMap_locationOption;
        }
        gh ghVar = this.h;
        if (ghVar != null) {
            ghVar.a(inner_3dMap_locationOption2);
        }
        if (this.j && !this.i.equals(inner_3dMap_locationOption.getLocationMode())) {
            c();
            a();
        }
        this.i = this.g.getLocationMode();
    }
}

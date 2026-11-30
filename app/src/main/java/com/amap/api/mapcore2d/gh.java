package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationOption;
import com.autonavi.amap.mapcore2d.Inner_3dMap_locationOption$Inner_3dMap_Enum_LocationMode;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gh {
    private static int m = 200;
    private static boolean n = true;
    Context a;
    Handler f;
    Inner_3dMap_locationOption i;
    ga b = null;
    gi c = null;
    gh$b d = null;
    Handler e = null;
    boolean g = false;
    boolean h = false;
    final int j = 500;
    final int k = 30;
    private JSONArray o = null;
    Object l = new Object();

    public gh(Context context, Handler handler) {
        this.a = null;
        this.f = null;
        this.i = null;
        try {
            if (context == null) {
                throw new IllegalArgumentException("Context参数不能为null");
            }
            this.a = context.getApplicationContext();
            this.f = handler;
            this.i = new Inner_3dMap_locationOption();
            f();
            e();
        } catch (Throwable th) {
            gu.a(th, "LocationService", "<init>");
        }
    }

    private void a(Inner_3dMap_location inner_3dMap_location) {
        try {
            if (n && inner_3dMap_location != null && inner_3dMap_location.getErrorCode() == 0 && inner_3dMap_location.getLocationType() == 1) {
                if (this.o == null) {
                    this.o = new JSONArray();
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("lon", inner_3dMap_location.getLongitude());
                jSONObject.put("lat", inner_3dMap_location.getLatitude());
                jSONObject.put("type", 0);
                jSONObject.put("timestamp", gy.a());
                JSONArray jSONArrayPut = this.o.put(jSONObject);
                this.o = jSONArrayPut;
                if (jSONArrayPut.length() >= m) {
                    h();
                }
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "recordOfflineLocLog");
        }
    }

    private void e() {
        gh$b gh_b = new gh$b("locServiceAction");
        this.d = gh_b;
        gh_b.setPriority(5);
        this.d.start();
        this.e = new gh$a(this, this.d.getLooper());
    }

    private void f() {
        try {
            if (this.i == null) {
                this.i = new Inner_3dMap_locationOption();
            }
            if (this.h) {
                return;
            }
            this.b = new ga(this.a);
            gi giVar = new gi(this.a);
            this.c = giVar;
            giVar.a(this.i);
            g();
            this.h = true;
        } catch (Throwable th) {
            gu.a(th, "LocationService", "init");
        }
    }

    private void g() {
        try {
            n = gx.b(this.a, "maploc", "ue");
            int iA = gx.a(this.a, "maploc", "opn");
            m = iA;
            if (iA > 500) {
                m = 500;
                iA = 500;
            }
            if (iA < 30) {
                m = 30;
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "getSPConfig");
        }
    }

    private synchronized void h() {
        try {
            JSONArray jSONArray = this.o;
            if (jSONArray != null && jSONArray.length() > 0) {
                fe.a(new fd(this.a, gu.b(), this.o.toString()), this.a);
                this.o = null;
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "writeOfflineLog");
        }
    }

    private void i() {
        synchronized (this.l) {
            try {
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeCallbacksAndMessages(null);
                }
                this.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void j() {
        synchronized (this.l) {
            try {
                Handler handler = this.e;
                if (handler != null) {
                    handler.removeMessages(1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        Inner_3dMap_location inner_3dMap_locationA;
        try {
            if (this.i.getLocationMode().equals(Inner_3dMap_locationOption$Inner_3dMap_Enum_LocationMode.Battery_Saving) && this.g) {
                this.b.b();
                this.g = false;
            }
            if (this.b.c()) {
                inner_3dMap_locationA = this.b.d();
            } else {
                inner_3dMap_locationA = !this.i.getLocationMode().equals(Inner_3dMap_locationOption$Inner_3dMap_Enum_LocationMode.Device_Sensors) ? this.c.a() : null;
            }
            if (this.f != null && inner_3dMap_locationA != null) {
                Message messageObtain = Message.obtain();
                messageObtain.obj = inner_3dMap_locationA;
                messageObtain.what = 1;
                this.f.sendMessage(messageObtain);
            }
            a(inner_3dMap_locationA);
        } catch (Throwable th) {
            gu.a(th, "LocationService", "doGetLocation");
        }
    }

    public final void c() {
        this.g = false;
        try {
            j();
            ga gaVar = this.b;
            if (gaVar != null) {
                gaVar.b();
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "stopLocation");
        }
    }

    public final void d() {
        try {
            c();
            i();
            gh$b gh_b = this.d;
            if (gh_b != null) {
                try {
                    gw.a(gh_b, (Class<?>) HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                    this.d.quit();
                }
            }
            this.d = null;
            this.c.b();
            this.g = false;
            this.h = false;
            h();
        } catch (Throwable th) {
            gu.a(th, "LocationService", "destroy");
        }
    }

    public final void a() {
        try {
            f();
            if (!this.i.getLocationMode().equals(Inner_3dMap_locationOption$Inner_3dMap_Enum_LocationMode.Battery_Saving) && !this.g) {
                this.g = true;
                this.b.a();
            }
            Handler handler = this.e;
            if (handler != null) {
                handler.sendEmptyMessage(1);
            }
        } catch (Throwable th) {
            gu.a(th, "LocationService", "getLocation");
        }
    }

    public final void a(Inner_3dMap_locationOption inner_3dMap_locationOption) {
        this.i = inner_3dMap_locationOption;
        if (inner_3dMap_locationOption == null) {
            this.i = new Inner_3dMap_locationOption();
        }
        gi giVar = this.c;
        if (giVar != null) {
            giVar.a(inner_3dMap_locationOption);
        }
    }
}

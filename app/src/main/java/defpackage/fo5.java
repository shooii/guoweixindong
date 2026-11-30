package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.DPoint;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.umeng.analytics.pro.bv;
import com.umeng.analytics.pro.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fo5 {
    public static boolean A = false;
    public Context l;
    public List s;
    public boolean a = false;
    public boolean b = false;
    public String c = null;
    public fo5$b d = null;
    public long e = 0;
    public long f = 0;
    public yo5 g = null;
    public AMapLocation h = null;
    public long i = 0;
    public int j = 0;
    public fo5$a k = null;
    public pq5 m = null;
    public so5 n = null;
    public HashMap o = new HashMap();
    public dq5 p = null;
    public long q = 0;
    public long r = 0;
    public long t = 0;
    public HashMap u = new HashMap();
    public String v = null;
    public boolean w = true;
    public String x = "";
    public AMapLocationClientOption y = null;
    public AMapLocationClientOption z = new AMapLocationClientOption();

    public fo5(Context context) {
        this.l = null;
        this.l = context;
    }

    public static /* synthetic */ List A(fo5 fo5Var) {
        return fo5Var.s;
    }

    public static /* synthetic */ void E(fo5 fo5Var) {
        fo5Var.G();
    }

    public static void F() {
        A = false;
    }

    public static yo5 a(int i, String str) {
        try {
            yo5 yo5Var = new yo5("");
            yo5Var.setErrorCode(i);
            yo5Var.setLocationDetail(str);
            return yo5Var;
        } catch (Throwable th) {
            xp5.h(th, "ApsServiceCore", "newInstanceAMapLoc");
            return null;
        }
    }

    public static /* synthetic */ pq5 b(fo5 fo5Var, pq5 pq5Var) {
        fo5Var.m = pq5Var;
        return pq5Var;
    }

    public static void g(Messenger messenger, int i, Bundle bundle) {
        if (messenger != null) {
            try {
                Message messageObtain = Message.obtain();
                messageObtain.setData(bundle);
                messageObtain.what = i;
                messenger.send(messageObtain);
            } catch (Throwable th) {
                xp5.h(th, "ApsServiceCore", "sendMessage");
            }
        }
    }

    public static /* synthetic */ void m(fo5 fo5Var) {
        fo5Var.H();
    }

    public static /* synthetic */ void n(fo5 fo5Var, Bundle bundle) {
        fo5Var.e(bundle);
    }

    public static /* synthetic */ void o(fo5 fo5Var, Messenger messenger) {
        fo5Var.f(messenger);
    }

    public static /* synthetic */ void p(fo5 fo5Var, Messenger messenger, Bundle bundle) {
        fo5Var.y(messenger, bundle);
    }

    public static /* synthetic */ void q(fo5 fo5Var, Messenger messenger, AMapLocation aMapLocation, String str, ro5 ro5Var) {
        fo5Var.j(messenger, aMapLocation, str, ro5Var);
    }

    public static AMapLocationClientOption t(Bundle bundle) {
        AMapLocationClientOption aMapLocationClientOptionC = null;
        try {
            aMapLocationClientOptionC = xp5.c(bundle.getBundle("optBundle"));
            try {
                String string = bundle.getString("d");
                if (!TextUtils.isEmpty(string)) {
                    wq5.q(string);
                }
            } catch (Throwable th) {
                xp5.h(th, "APSManager", "doLocation setUmidToken");
            }
        } catch (Throwable th2) {
            xp5.h(th2, "APSManager", "parseBundle");
        }
        return aMapLocationClientOptionC;
    }

    public static /* synthetic */ yo5 u(String str) {
        return a(10, str);
    }

    public static /* synthetic */ HashMap v(fo5 fo5Var) {
        return fo5Var.u;
    }

    public static /* synthetic */ void z(fo5 fo5Var, Messenger messenger, Bundle bundle) {
        fo5Var.C(messenger, bundle);
    }

    public final void B() {
        HashMap map;
        so5 so5Var;
        boolean z;
        if (this.n == null || (map = this.u) == null || map.isEmpty()) {
            return;
        }
        Iterator it = this.u.values().iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next()).booleanValue()) {
                so5Var = this.n;
                z = true;
                so5Var.n(z);
            }
        }
        so5Var = this.n;
        z = false;
        so5Var.n(z);
    }

    public final void C(Messenger messenger, Bundle bundle) {
        String str;
        pq5 pq5Var;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                ro5 ro5Var = new ro5();
                ro5Var.n("conitue");
                AMapLocationClientOption aMapLocationClientOptionT = t(bundle);
                l(aMapLocationClientOptionT);
                if (this.o.containsKey(messenger) && !aMapLocationClientOptionT.isOnceLocation()) {
                    if (gq5.B() - ((Long) this.o.get(messenger)).longValue() < 800) {
                        return;
                    }
                }
                AMapLocation aMapLocationA = null;
                if (!this.w) {
                    this.g = a(9, "init error : " + this.x + "#0901");
                    ro5Var.p("#0901");
                    yo5 yo5Var = this.g;
                    j(messenger, yo5Var, yo5Var.O(), ro5Var);
                    dq5.p(null, 2091);
                    return;
                }
                long jB = gq5.B();
                if (gq5.r(this.g) && jB - this.f < 600) {
                    yo5 yo5Var2 = this.g;
                    j(messenger, yo5Var2, yo5Var2.O(), ro5Var);
                    this.n.m(this.g, 3);
                    return;
                }
                ro5Var.h(gq5.B());
                try {
                    yo5 yo5VarC = this.n.c(ro5Var);
                    this.g = yo5VarC;
                    if (yo5VarC.getLocationType() == 6 || this.g.getLocationType() == 5) {
                        this.n.m(this.g, 2);
                    } else if (this.g.getLocationType() == 2) {
                        this.n.m(this.g, 3);
                    } else if (this.g.getLocationType() == 4) {
                        this.n.m(this.g, 4);
                    }
                    this.g = this.n.d(this.g);
                } catch (Throwable th) {
                    dq5.p(null, 2081);
                    ro5Var.p("#0801");
                    this.g = a(8, "loc error : " + th.getMessage() + "#0801");
                    xp5.h(th, "ApsServiceCore", "run part2");
                }
                if (gq5.r(this.g)) {
                    this.f = gq5.B();
                }
                if (this.g == null) {
                    this.g = a(8, "loc is null#0801");
                    ro5Var.p("#0801");
                }
                yo5 yo5Var3 = this.g;
                if (yo5Var3 != null) {
                    String strO = yo5Var3.O();
                    aMapLocationA = this.g.clone();
                    str = strO;
                } else {
                    str = null;
                }
                try {
                    if (aMapLocationClientOptionT.isLocationCacheEnable() && (pq5Var = this.m) != null) {
                        aMapLocationA = pq5Var.a(aMapLocationA, str, aMapLocationClientOptionT.getLastLocationLifeCycle());
                    }
                } catch (Throwable th2) {
                    xp5.h(th2, "ApsServiceCore", "fixLastLocation");
                }
                j(messenger, aMapLocationA, str, ro5Var);
            } catch (Throwable th3) {
                xp5.h(th3, "ApsServiceCore", "doLocation");
            }
        }
    }

    public final void D() {
        try {
            HashMap map = this.o;
            if (map != null) {
                map.clear();
                this.o = null;
            }
            try {
                List list = this.s;
                if (list != null) {
                    list.clear();
                }
            } catch (Throwable th) {
                xp5.h(th, "apm", "des1");
            }
            pq5 pq5Var = this.m;
            if (pq5Var != null) {
                pq5Var.e();
                this.m = null;
            }
            this.a = false;
            this.b = false;
            this.n.A();
            fo5$a fo5_a = this.k;
            if (fo5_a != null) {
                fo5_a.removeCallbacksAndMessages(null);
            }
            this.k = null;
            fo5$b fo5_b = this.d;
            if (fo5_b != null) {
                try {
                    bq5.b(fo5_b, HandlerThread.class, "quitSafely", new Object[0]);
                } catch (Throwable unused) {
                    this.d.quit();
                }
            }
            this.d = null;
            if (this.p != null && this.q != 0 && this.r != 0) {
                long jB = gq5.B() - this.q;
                dq5.e(this.l, this.p.w(this.l), this.p.x(this.l), this.r, jB);
                this.p.y(this.l);
            }
            HashMap map2 = this.u;
            if (map2 != null) {
                map2.clear();
                this.u = null;
            }
            dq5.c(this.l);
            ak5.k();
            if (A) {
                Process.killProcess(Process.myPid());
            }
        } catch (Throwable th2) {
            xp5.h(th2, "apm", "tdest");
        }
    }

    public final void G() {
        if (gq5.f0(this.l)) {
            zp5.a();
            return;
        }
        try {
            so5 so5Var = this.n;
            if (so5Var == null || so5Var == null) {
                return;
            }
            so5Var.j(this.k);
            this.n.C();
        } catch (Throwable th) {
            xp5.h(th, "ApsServiceCore", "startColl");
        }
    }

    public final void H() {
        try {
            wp5.m(this.l);
        } catch (Throwable th) {
            xp5.h(th, "ApsServiceCore", "doCallOtherSer");
        }
    }

    public final void c() {
        try {
            this.p = new dq5();
            fo5$b fo5_b = new fo5$b(this, "amapLocCoreThread");
            this.d = fo5_b;
            fo5_b.setPriority(5);
            this.d.start();
            this.k = new fo5$a(this, this.d.getLooper());
            this.s = new ArrayList();
        } catch (Throwable th) {
            xp5.h(th, "ApsServiceCore", "onCreate");
        }
    }

    public final void d(Intent intent) {
        fo5$a fo5_a;
        if (!"true".equals(intent.getStringExtra("as")) || (fo5_a = this.k) == null) {
            return;
        }
        fo5_a.sendEmptyMessageDelayed(9, 100L);
    }

    public final void e(Bundle bundle) {
        try {
            if (this.a) {
                so5 so5Var = this.n;
                if (so5Var != null) {
                    so5Var.h();
                    return;
                }
                return;
            }
            xp5.e(this.l);
            if (bundle != null) {
                this.z = xp5.c(bundle.getBundle("optBundle"));
            }
            this.n.i(this.l);
            this.n.r();
            l(this.z);
            this.n.w();
            this.a = true;
            this.w = true;
            this.x = "";
            List list = this.s;
            if (list == null || list.size() <= 0) {
                return;
            }
            G();
        } catch (Throwable th) {
            this.w = false;
            th.printStackTrace();
            this.x = th.getMessage();
            xp5.h(th, "ApsServiceCore", "init");
        }
    }

    public final void f(Messenger messenger) {
        this.o.remove(messenger);
    }

    public final void h(Messenger messenger, Bundle bundle) {
        AMapLocation parcelable;
        if (bundle == null || bundle.isEmpty() || (parcelable = bundle.getParcelable("loc")) == null) {
            return;
        }
        double latitude = parcelable.getLatitude();
        double longitude = parcelable.getLongitude();
        if (!parcelable.isOffset()) {
            DPoint dPointD = aq5.d(this.l, new DPoint(latitude, longitude));
            double latitude2 = dPointD.getLatitude();
            double longitude2 = dPointD.getLongitude();
            latitude = latitude2;
            longitude = longitude2;
        }
        yo5 yo5VarA = this.n.a(latitude, longitude);
        this.h = yo5VarA;
        xp5.b(parcelable, yo5VarA);
        g(messenger, 19, bundle);
    }

    public final void i(Messenger messenger, Bundle bundle, String str, int i) {
        AMapLocationClientOption aMapLocationClientOptionT;
        float fE;
        AMapLocation aMapLocation;
        if (bundle != null) {
            try {
                if (bundle.isEmpty()) {
                    return;
                }
                double d = bundle.getDouble(g.C);
                double d2 = bundle.getDouble("lon");
                float f = bundle.getFloat("radius");
                long j = bundle.getLong(CrashHianalyticsData.TIME);
                if ("FINE_LOC".equals(str)) {
                    if (i == 1) {
                        aMapLocation = new AMapLocation("gps");
                        aMapLocation.setLocationType(1);
                    } else if (i == 12) {
                        AMapLocation aMapLocation2 = new AMapLocation("network");
                        aMapLocation2.setLocationType(12);
                        aMapLocation = aMapLocation2;
                    } else {
                        aMapLocation = null;
                    }
                    aMapLocation.setLatitude(d);
                    aMapLocation.setLongitude(d2);
                    aMapLocation.setAccuracy(f);
                    aMapLocation.setTime(j);
                    this.n.k(aMapLocation);
                }
                if (wp5.x() && (aMapLocationClientOptionT = t(bundle)) != null && aMapLocationClientOptionT.isNeedAddress()) {
                    l(aMapLocationClientOptionT);
                    AMapLocation aMapLocation3 = this.h;
                    if (aMapLocation3 != null) {
                        fE = gq5.e(new double[]{d, d2, aMapLocation3.getLatitude(), this.h.getLongitude()});
                        if (fE < wp5.y() * 3) {
                            k(messenger, str, i);
                        }
                    } else {
                        fE = -1.0f;
                    }
                    if (fE == -1.0f || (fE > wp5.y() && gq5.B() - this.t > wp5.A() * 1000)) {
                        e(bundle);
                        this.h = this.n.a(d, d2);
                        this.t = gq5.B();
                        AMapLocation aMapLocation4 = this.h;
                        if (aMapLocation4 == null || TextUtils.isEmpty(aMapLocation4.getAdCode())) {
                            return;
                        }
                        k(messenger, str, i);
                    }
                }
            } catch (Throwable th) {
                xp5.h(th, "ApsServiceCore", "doLocationGeo");
            }
        }
    }

    public final void j(Messenger messenger, AMapLocation aMapLocation, String str, ro5 ro5Var) {
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("nb", str);
        bundle.putParcelable("statics", ro5Var);
        this.o.put(messenger, Long.valueOf(gq5.B()));
        g(messenger, 1, bundle);
    }

    public final void k(Messenger messenger, String str, int i) {
        int i2;
        Bundle bundle = new Bundle();
        bundle.setClassLoader(AMapLocation.class.getClassLoader());
        bundle.putInt("I_MAX_GEO_DIS", wp5.y() * 3);
        bundle.putInt("I_MIN_GEO_DIS", wp5.y());
        bundle.putParcelable("loc", this.h);
        if ("COARSE_LOC".equals(str)) {
            i2 = 103;
        } else if (i == 1) {
            i2 = 6;
        } else if (i != 12) {
            return;
        } else {
            i2 = 18;
        }
        g(messenger, i2, bundle);
    }

    public final void l(AMapLocationClientOption aMapLocationClientOption) {
        try {
            so5 so5Var = this.n;
            if (so5Var != null) {
                so5Var.l(aMapLocationClientOption);
            }
            if (aMapLocationClientOption != null) {
                A = aMapLocationClientOption.isKillProcess();
                if (this.y != null) {
                    if (aMapLocationClientOption.isOffset() != this.y.isOffset() || aMapLocationClientOption.isNeedAddress() != this.y.isNeedAddress() || aMapLocationClientOption.isLocationCacheEnable() != this.y.isLocationCacheEnable() || this.y.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.f = 0L;
                    }
                    if (aMapLocationClientOption.isOffset() != this.y.isOffset() || this.y.getGeoLanguage() != aMapLocationClientOption.getGeoLanguage()) {
                        this.h = null;
                    }
                }
                this.y = aMapLocationClientOption;
            }
        } catch (Throwable th) {
            xp5.h(th, "ApsServiceCore", "setExtra");
        }
    }

    public final boolean r(String str) {
        if (TextUtils.isEmpty(this.v)) {
            this.v = xp5.o(this.l);
        }
        return !TextUtils.isEmpty(str) && str.equals(this.v);
    }

    public final Handler s() {
        return this.k;
    }

    public final void w(Intent intent) {
        String stringExtra = intent.getStringExtra(bv.av);
        if (!TextUtils.isEmpty(stringExtra)) {
            uq5.f(this.l, stringExtra);
        }
        String stringExtra2 = intent.getStringExtra("b");
        this.c = stringExtra2;
        tq5.c(stringExtra2);
        String stringExtra3 = intent.getStringExtra("d");
        if (TextUtils.isEmpty(stringExtra3)) {
            return;
        }
        wq5.q(stringExtra3);
    }

    public final void x(Messenger messenger) {
        try {
            this.n.B();
            if (wp5.C()) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("installMockApp", true);
                g(messenger, 9, bundle);
            }
        } catch (Throwable th) {
            xp5.h(th, "ApsServiceCore", "initAuth");
        }
    }

    public final void y(Messenger messenger, Bundle bundle) {
        if (bundle != null) {
            try {
                if (!bundle.isEmpty() && !this.b) {
                    this.b = true;
                    x(messenger);
                }
            } catch (Throwable th) {
                xp5.h(th, "ApsServiceCore", "doInitAuth");
            }
        }
    }
}

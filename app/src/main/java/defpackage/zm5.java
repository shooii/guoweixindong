package defpackage;

import android.app.Application;
import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationClientOption$AMapLocationMode;
import com.amap.api.location.AMapLocationListener;
import com.amap.api.location.AMapLocationQualityReport;
import com.amap.api.location.APSService;
import com.amap.api.location.IReGeoLocationCallback;
import com.amap.api.location.UmidtokenInfo;
import com.iflytek.sparkchain.utils.Encrypter;
import com.tencent.rtmp.TXLiveConstants;
import com.umeng.analytics.pro.bv;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zm5 {
    public static boolean P = true;
    public static volatile boolean Q = false;
    public static boolean R = false;
    public static AtomicBoolean S = new AtomicBoolean(false);
    public IReGeoLocationCallback D;
    public yo5 a;
    public Context b;
    public zm5$f d;
    public jq5 g;
    public pq5 p;
    public Intent s;
    public AMapLocationClientOption c = new AMapLocationClientOption();
    public lq5 e = null;
    public rq5 f = null;
    public boolean h = false;
    public volatile boolean i = false;
    public ArrayList j = new ArrayList();
    public boolean k = false;
    public boolean l = true;
    public boolean m = true;
    public boolean n = true;
    public boolean o = true;
    public Messenger q = null;
    public Messenger r = null;
    public int t = 0;
    public boolean u = true;
    public zm5$e v = null;
    public boolean w = false;
    public AMapLocationClientOption$AMapLocationMode x = AMapLocationClientOption$AMapLocationMode.Hight_Accuracy;
    public Object y = new Object();
    public dq5 z = null;
    public boolean A = false;
    public fo5 B = null;
    public boolean C = false;
    public AMapLocationClientOption E = new AMapLocationClientOption();
    public nq5 F = null;
    public String G = null;
    public ServiceConnection H = new zm5$b(this);
    public AMapLocationQualityReport I = null;
    public boolean J = false;
    public boolean K = false;
    public volatile boolean L = false;
    public zm5$d M = null;
    public String N = null;
    public boolean O = false;

    public zm5(Context context, Intent intent, Looper looper) {
        this.s = null;
        this.b = context;
        this.s = intent;
        K(looper);
    }

    public static /* synthetic */ void A(zm5 zm5Var, AMapLocationListener aMapLocationListener) {
        zm5Var.X(aMapLocationListener);
    }

    public static void B(so5 so5Var) {
        try {
            so5Var.y();
            so5Var.l(new AMapLocationClientOption().setNeedAddress(false));
            so5Var.f(true, new ro5());
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "apsLocation:doFirstNetLocate 2");
        }
    }

    public static void D(so5 so5Var, yo5 yo5Var) {
        if (yo5Var != null) {
            try {
                if (yo5Var.getErrorCode() == 0) {
                    so5Var.u(yo5Var);
                }
            } catch (Throwable th) {
                xp5.h(th, "ALManager", "apsLocation:doFirstAddCache");
            }
        }
    }

    public static /* synthetic */ boolean G(zm5 zm5Var, boolean z) {
        zm5Var.h = z;
        return z;
    }

    public static /* synthetic */ rq5 I(zm5 zm5Var) {
        return zm5Var.f;
    }

    public static /* synthetic */ void O(zm5 zm5Var, Message message) {
        zm5Var.V(message);
    }

    public static /* synthetic */ void P(zm5 zm5Var, AMapLocation aMapLocation) {
        zm5Var.r0(aMapLocation);
    }

    public static /* synthetic */ void Q(zm5 zm5Var, AMapLocationListener aMapLocationListener) {
        zm5Var.d0(aMapLocationListener);
    }

    public static /* synthetic */ boolean R(zm5 zm5Var, boolean z) {
        zm5Var.u = z;
        return z;
    }

    public static /* synthetic */ boolean S(boolean z) {
        R = z;
        return z;
    }

    public static /* synthetic */ jq5 T(zm5 zm5Var) {
        return zm5Var.g;
    }

    public static void W(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        try {
            if (2 == aMapLocation.getLocationType() || 4 == aMapLocation.getLocationType()) {
                long time = aMapLocation.getTime();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis > time) {
                    aMapLocation.setTime(jCurrentTimeMillis);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ void Y(zm5 zm5Var, Message message) {
        zm5Var.l(message);
    }

    public static /* synthetic */ IReGeoLocationCallback Z(zm5 zm5Var) {
        return zm5Var.D;
    }

    public static /* synthetic */ AMapLocationClientOption a(zm5 zm5Var) {
        return zm5Var.E;
    }

    public static /* synthetic */ void e0(zm5 zm5Var, Message message) {
        zm5Var.b0(message);
    }

    public static /* synthetic */ Context f0(zm5 zm5Var) {
        return zm5Var.b;
    }

    public static void h(Context context) {
        if (S.compareAndSet(false, true)) {
            jm5.f().d(new zm5$a(context));
        }
    }

    public static /* synthetic */ void j0(zm5 zm5Var, Message message) {
        zm5Var.h0(message);
    }

    public static /* synthetic */ void m0(zm5 zm5Var) {
        zm5Var.D0();
    }

    public static /* synthetic */ void p0(zm5 zm5Var) {
        zm5Var.v0();
    }

    public static /* synthetic */ void s0(zm5 zm5Var) {
        zm5Var.z0();
    }

    public static /* synthetic */ void t(zm5 zm5Var, int i) {
        zm5Var.d(i);
    }

    public static /* synthetic */ void t0(zm5 zm5Var) {
        zm5Var.F0();
    }

    public static /* synthetic */ void u(zm5 zm5Var, int i, long j) {
        zm5Var.g(i, null, j);
    }

    public static /* synthetic */ void v(zm5 zm5Var, int i, Bundle bundle) {
        zm5Var.f(i, bundle);
    }

    public static /* synthetic */ void w(zm5 zm5Var, Bundle bundle) {
        zm5Var.k(bundle);
    }

    public static /* synthetic */ void w0(zm5 zm5Var) {
        zm5Var.B0();
    }

    public static /* synthetic */ void x(zm5 zm5Var, Message message) {
        zm5Var.L(message);
    }

    public static /* synthetic */ void y(zm5 zm5Var, AMapLocation aMapLocation) {
        zm5Var.M(aMapLocation);
    }

    public static /* synthetic */ void y0(zm5 zm5Var) {
        zm5Var.G0();
    }

    public static /* synthetic */ void z(zm5 zm5Var, AMapLocation aMapLocation, ro5 ro5Var) {
        zm5Var.o(aMapLocation, ro5Var);
    }

    public final void A0() {
        yo5 yo5VarH = H(new so5(true));
        if (u0()) {
            Bundle bundle = new Bundle();
            String str = (yo5VarH == null || !(yo5VarH.getLocationType() == 2 || yo5VarH.getLocationType() == 4)) ? "0" : SdkVersion.MINI_VERSION;
            bundle.putBundle("optBundle", xp5.a(this.c));
            bundle.putString("isCacheLoc", str);
            f(0, bundle);
            if (this.i) {
                f(13, null);
            }
        }
    }

    public final void B0() {
        if (this.c.isLBSLocationEnable()) {
            try {
                try {
                    if (P || !(this.A || this.L)) {
                        P = false;
                        this.L = true;
                        A0();
                    } else {
                        try {
                            if (this.A && !F() && !this.K) {
                                this.K = true;
                                D0();
                            }
                        } catch (Throwable th) {
                            this.K = true;
                            xp5.h(th, "ALManager", "doLBSLocation reStartService");
                        }
                        if (u0()) {
                            this.K = false;
                            Bundle bundle = new Bundle();
                            bundle.putBundle("optBundle", xp5.a(this.c));
                            bundle.putString("d", UmidtokenInfo.getUmidtoken());
                            if (!this.e.t()) {
                                f(1, bundle);
                            }
                        }
                    }
                    if (this.c.isOnceLocation()) {
                        return;
                    }
                } catch (Throwable unused) {
                    return;
                }
            } catch (Throwable th2) {
                try {
                    xp5.h(th2, "ALManager", "doLBSLocation");
                    if (this.c.isOnceLocation()) {
                        return;
                    }
                } catch (Throwable th3) {
                    try {
                        if (!this.c.isOnceLocation()) {
                            C0();
                        }
                    } catch (Throwable unused2) {
                    }
                    throw th3;
                }
            }
            C0();
        }
    }

    public final void C(so5 so5Var, ro5 ro5Var) {
        try {
            so5Var.i(this.b);
            so5Var.l(this.c);
            so5Var.t(ro5Var);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "initApsBase");
        }
    }

    public final void C0() {
        if (this.c.getLocationMode() != AMapLocationClientOption$AMapLocationMode.Device_Sensors) {
            g(1016, null, this.c.getInterval() >= 1000 ? this.c.getInterval() : 1000L);
        }
    }

    public final void D0() {
        try {
            if (this.r == null) {
                this.r = new Messenger(this.d);
            }
            i(E0());
        } catch (Throwable unused) {
        }
    }

    public final void E(boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean("j", z);
            g(Encrypter.BUFFER_SIZE, bundle, 0L);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "disableBackgroundLocation");
        }
    }

    public final Intent E0() {
        String apikey;
        if (this.s == null) {
            this.s = new Intent(this.b, (Class<?>) APSService.class);
        }
        try {
            apikey = !TextUtils.isEmpty(AMapLocationClientOption.getAPIKEY()) ? AMapLocationClientOption.getAPIKEY() : tq5.j(this.b);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "startServiceImpl p2");
            apikey = "";
        }
        this.s.putExtra(bv.av, apikey);
        this.s.putExtra("b", tq5.g(this.b));
        this.s.putExtra("d", UmidtokenInfo.getUmidtoken());
        return this.s;
    }

    public final boolean F() {
        return this.h;
    }

    public final void F0() {
        try {
            new ro5().p("#2001");
            dq5.p(null, 2153);
            yo5 yo5Var = new yo5("");
            yo5Var.setErrorCode(20);
            yo5Var.setLocationDetail("模糊权限下不支持低功耗定位#2001");
            r0(yo5Var);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "apsLocation:callback");
        }
    }

    public final void G0() {
        Context context;
        int i;
        this.e.s(this.c);
        this.g.q(this.c);
        if (this.i && !this.c.getLocationMode().equals(this.x)) {
            z0();
            v0();
        }
        this.x = this.c.getLocationMode();
        if (this.z != null) {
            boolean zIsOnceLocation = this.c.isOnceLocation();
            dq5 dq5Var = this.z;
            if (zIsOnceLocation) {
                context = this.b;
                i = 0;
            } else {
                context = this.b;
                i = 1;
            }
            dq5Var.d(context, i);
            this.z.j(this.b, this.c);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v14, types: [android.location.Location, yo5] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.amap.api.location.AMapLocation, yo5] */
    /* JADX WARN: Type inference failed for: r7v0, types: [yo5] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [com.amap.api.location.AMapLocation, yo5] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final yo5 H(so5 so5Var) {
        ?? F;
        ?? r7;
        boolean z;
        String strO;
        zm5$f zm5_f;
        pq5 pq5Var;
        ?? r5;
        ?? r1 = 0;
        AMapLocation aMapLocationClone = null;
        this.a = null;
        ro5 ro5Var = new ro5();
        try {
            ro5Var.h(gq5.B());
            try {
                String apikey = AMapLocationClientOption.getAPIKEY();
                if (!TextUtils.isEmpty(apikey)) {
                    uq5.f(this.b, apikey);
                }
            } catch (Throwable th) {
                xp5.h(th, "ALManager", "apsLocation setAuthKey");
            }
            try {
                String umidtoken = UmidtokenInfo.getUmidtoken();
                if (!TextUtils.isEmpty(umidtoken)) {
                    wq5.q(umidtoken);
                }
            } catch (Throwable th2) {
                xp5.h(th2, "ALManager", "apsLocation setUmidToken");
            }
            C(so5Var, ro5Var);
            boolean zD = wp5.D();
            boolean z2 = false;
            try {
                if (this.E.getCacheCallBack()) {
                    ?? C = c(so5Var, this.E.getCacheCallBack());
                    if (C == 0) {
                        F = 0;
                    } else if (wp5.f(C.getTime())) {
                        F = C;
                    } else {
                        if (this.E.getCacheCallBack()) {
                            int cacheTimeOut = this.E.getCacheTimeOut();
                            long jG = gq5.g() - C.getTime();
                            if (jG > 0 && jG < cacheTimeOut) {
                                this.a = C;
                                C.setLocationType(10);
                            }
                        }
                        F = 0;
                    }
                } else {
                    F = c(so5Var, false);
                }
            } catch (Throwable th3) {
                xp5.h(th3, "ALManager", "apscach");
            }
            if (F == 0) {
                try {
                    F = so5Var.f(!zD, ro5Var);
                    r5 = F;
                    if (F != 0) {
                        int errorCode = F.getErrorCode();
                        r5 = F;
                        if (errorCode == 0) {
                            z2 = true;
                            r5 = F;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        xp5.h(th4, "ALManager", "apsLocation:doFirstNetLocate");
                        r5 = F;
                    } catch (Throwable th5) {
                        th = th5;
                        r1 = F;
                        try {
                            xp5.h(th, "ALManager", "apsLocation");
                            return r1;
                        } finally {
                            try {
                                so5Var.A();
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
                r7 = r5;
                z = z2;
                z2 = true;
            } else {
                r7 = F;
                z = false;
            }
            if (r7 != 0) {
                try {
                    strO = r7.O();
                    aMapLocationClone = r7.clone();
                } catch (Throwable th6) {
                    th = th6;
                    r1 = r7;
                    xp5.h(th, "ALManager", "apsLocation");
                    return r1;
                }
            } else {
                strO = null;
            }
            try {
                if (this.c.isLocationCacheEnable() && (pq5Var = this.p) != null) {
                    aMapLocationClone = pq5Var.a(aMapLocationClone, strO, this.c.getLastLocationLifeCycle());
                }
            } catch (Throwable th7) {
                xp5.h(th7, "ALManager", "fixLastLocation");
            }
            try {
                if (this.E.getCacheCallBack() && (zm5_f = this.d) != null) {
                    zm5_f.removeMessages(13);
                }
            } catch (Throwable unused2) {
            }
            try {
                Bundle bundle = new Bundle();
                if (aMapLocationClone != null) {
                    bundle.putParcelable("loc", aMapLocationClone);
                    bundle.putString("nb", r7.O());
                    bundle.putParcelable("statics", ro5Var);
                }
                k(bundle);
                if (z) {
                    D(so5Var, r7);
                }
            } catch (Throwable th8) {
                xp5.h(th8, "ALManager", "apsLocation:callback");
            }
            if (z2 && zD && !Q) {
                Q = true;
                B(so5Var);
            }
            try {
                so5Var.A();
                return r7;
            } catch (Throwable unused3) {
                return r7;
            }
        } catch (Throwable th9) {
            th = th9;
            xp5.h(th, "ALManager", "apsLocation");
            return r1;
        }
    }

    public final boolean H0() {
        int iF;
        if (!gq5.c0(this.b)) {
            return true;
        }
        try {
            iF = bq5.f(((Application) this.b.getApplicationContext()).getBaseContext(), "checkSelfPermission", "android.permission.FOREGROUND_SERVICE");
        } catch (Throwable unused) {
            iF = -1;
        }
        return iF == 0;
    }

    public final void J() {
        zm5$f zm5_f;
        try {
            if (this.E.getCacheCallBack() && (zm5_f = this.d) != null) {
                zm5_f.sendEmptyMessageDelayed(13, this.E.getCacheCallBackTime());
            }
        } catch (Throwable unused) {
        }
        try {
            g(1003, null, 0L);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "startLocation");
        }
    }

    public final void K(Looper looper) {
        try {
            if (looper == null) {
                this.d = Looper.myLooper() == null ? new zm5$f(this, this.b.getMainLooper()) : new zm5$f(this);
            } else {
                this.d = new zm5$f(this, looper);
            }
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "init 1");
        }
        try {
            try {
                this.p = new pq5(this.b);
            } catch (Throwable th2) {
                xp5.h(th2, "ALManager", "init 2");
            }
            zm5$e zm5_e = new zm5$e("amapLocManagerThread", this);
            this.v = zm5_e;
            zm5_e.setPriority(5);
            this.v.start();
            this.M = b(this.v.getLooper());
        } catch (Throwable th3) {
            xp5.h(th3, "ALManager", "init 5");
        }
        try {
            this.e = new lq5(this.b, this.d);
            this.f = new rq5(this.b, this.d);
            this.g = new jq5(this.b, this.d);
        } catch (Throwable th4) {
            xp5.h(th4, "ALManager", "init 3");
        }
        if (this.z == null) {
            this.z = new dq5();
        }
        h(this.b);
    }

    public final void L(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            aMapLocation.getLongitude();
            aMapLocation.getLatitude();
            zp5.d();
            if (this.l && this.q != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", xp5.a(this.c));
                f(0, bundle);
                if (this.i) {
                    f(13, null);
                }
                this.l = false;
            }
            o(aMapLocation, null);
            d(1025);
            g(1025, null, 300000L);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    public final void M(AMapLocation aMapLocation) {
        try {
            int i = 0;
            if (aMapLocation.getErrorCode() != 0) {
                aMapLocation.setLocationType(0);
            }
            if (aMapLocation.getErrorCode() == 0) {
                double latitude = aMapLocation.getLatitude();
                double longitude = aMapLocation.getLongitude();
                if ((latitude == 0.0d && longitude == 0.0d) || latitude < -90.0d || latitude > 90.0d || longitude < -180.0d || longitude > 180.0d) {
                    dq5.q("errorLatLng", aMapLocation.toStr());
                    aMapLocation.setLocationType(0);
                    aMapLocation.setErrorCode(8);
                    aMapLocation.setLocationDetail("LatLng is error#0802");
                }
            }
            if ("gps".equalsIgnoreCase(aMapLocation.getProvider()) || !this.e.t() || "network".equalsIgnoreCase(aMapLocation.getProvider()) || !this.f.s()) {
                aMapLocation.setAltitude(gq5.I(aMapLocation.getAltitude()));
                aMapLocation.setBearing(gq5.b(aMapLocation.getBearing()));
                aMapLocation.setSpeed(gq5.b(aMapLocation.getSpeed()));
                c0(aMapLocation);
                W(aMapLocation);
                aMapLocation.getProvider();
                aMapLocation.getLongitude();
                aMapLocation.getLatitude();
                zp5.d();
                ArrayList arrayList = this.j;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    try {
                        ((AMapLocationListener) obj).onLocationChanged(aMapLocation);
                    } catch (Throwable unused) {
                    }
                }
            }
        } catch (Throwable unused2) {
        }
    }

    public final void N(AMapLocationListener aMapLocationListener) {
        try {
            g(TXLiveConstants.PUSH_EVT_CHANGE_RESOLUTION, aMapLocationListener, 0L);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "unRegisterLocationListener");
        }
    }

    public final void U() {
        try {
            g(1004, null, 0L);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "stopLocation");
        }
    }

    public final void V(Message message) {
        try {
            AMapLocation aMapLocation = (AMapLocation) message.obj;
            aMapLocation.getLongitude();
            aMapLocation.getLatitude();
            zp5.d();
            if (this.n && this.q != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", xp5.a(this.c));
                f(0, bundle);
                if (this.i) {
                    f(13, null);
                }
                this.n = false;
            }
            if (!this.c.isLBSLocationEnable() || this.C) {
                d(TXLiveConstants.PUSH_EVT_ROOM_USER_AUDIO_STATE);
                o(aMapLocation, null);
            }
            d(TXLiveConstants.PUSH_EVT_ROOM_USER_VIDEO_STATE);
            g(TXLiveConstants.PUSH_EVT_ROOM_USER_VIDEO_STATE, null, 300000L);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "resultNetworkLocationSuccess");
        }
    }

    public final void X(AMapLocationListener aMapLocationListener) {
        if (aMapLocationListener == null) {
            xm5.a("listener参数不能为null");
            return;
        }
        ArrayList arrayList = this.j;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.j = arrayList;
        }
        if (arrayList.contains(aMapLocationListener)) {
            return;
        }
        this.j.add(aMapLocationListener);
    }

    public final void a0() {
        try {
            nq5 nq5Var = this.F;
            if (nq5Var != null) {
                nq5Var.f();
                this.F = null;
            }
            g(1011, null, 0L);
            this.w = true;
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "onDestroy");
        }
    }

    public final zm5$d b(Looper looper) {
        zm5$d zm5_d;
        synchronized (this.y) {
            zm5_d = new zm5$d(this, looper);
            this.M = zm5_d;
        }
        return zm5_d;
    }

    public final void b0(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            int i = data.getInt(bv.aC, 0);
            Notification notification = (Notification) data.getParcelable(bv.aG);
            Intent intentE0 = E0();
            intentE0.putExtra(bv.aC, i);
            intentE0.putExtra(bv.aG, notification);
            intentE0.putExtra("g", 1);
            j(intentE0, true);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "doEnableBackgroundLocation");
        }
    }

    public final yo5 c(so5 so5Var, boolean z) {
        if (!this.c.isLocationCacheEnable()) {
            return null;
        }
        try {
            return so5Var.p(z);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "doFirstCacheLoc");
            return null;
        }
    }

    public final void c0(AMapLocation aMapLocation) {
        if (aMapLocation != null) {
            try {
                String locationDetail = aMapLocation.getLocationDetail();
                StringBuilder sb = TextUtils.isEmpty(locationDetail) ? new StringBuilder() : new StringBuilder(locationDetail);
                boolean zN = gq5.N(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19XSUZJX1NUQVRF");
                boolean zN2 = gq5.N(this.b, "WYW5kcm9pZC5wZXJtaXNzaW9uLkNIQU5HRV9XSUZJX1NUQVRF");
                boolean zN3 = gq5.N(this.b, "WYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19MT0NBVElPTl9FWFRSQV9DT01NQU5EUw==");
                boolean zN4 = gq5.N(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLlJFQURfUEhPTkVfU1RBVEU=");
                boolean zN5 = gq5.N(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O");
                boolean zN6 = gq5.N(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=");
                sb.append(zN ? "#pm1" : "#pm0");
                sb.append(zN2 ? SdkVersion.MINI_VERSION : "0");
                sb.append(zN3 ? SdkVersion.MINI_VERSION : "0");
                sb.append(zN4 ? SdkVersion.MINI_VERSION : "0");
                sb.append(zN5 ? SdkVersion.MINI_VERSION : "0");
                sb.append(zN6 ? SdkVersion.MINI_VERSION : "0");
                aMapLocation.setLocationDetail(sb.toString());
            } catch (Throwable unused) {
                zp5.c();
            }
        }
    }

    public final void d(int i) {
        synchronized (this.y) {
            try {
                zm5$d zm5_d = this.M;
                if (zm5_d != null) {
                    zm5_d.removeMessages(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d0(AMapLocationListener aMapLocationListener) {
        if (!this.j.isEmpty() && this.j.contains(aMapLocationListener)) {
            this.j.remove(aMapLocationListener);
        }
        if (this.j.isEmpty()) {
            z0();
        }
    }

    public final void e(int i, Notification notification) {
        if (i == 0 || notification == null) {
            return;
        }
        try {
            if (this.o && this.q != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", xp5.a(this.c));
                f(0, bundle);
                this.o = false;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putInt(bv.aC, i);
            bundle2.putParcelable(bv.aG, notification);
            g(1023, bundle2, 0L);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "disableBackgroundLocation");
        }
    }

    public final void f(int i, Bundle bundle) {
        if (bundle == null) {
            try {
                bundle = new Bundle();
            } catch (Throwable th) {
                boolean z = (th instanceof IllegalStateException) && th.getMessage().contains("sending message to a Handler on a dead thread");
                if ((th instanceof RemoteException) || z) {
                    this.q = null;
                    this.h = false;
                }
                xp5.h(th, "ALManager", "sendLocMessage");
                return;
            }
        }
        if (TextUtils.isEmpty(this.G)) {
            this.G = xp5.o(this.b);
        }
        bundle.putString(bv.aF, this.G);
        Message messageObtain = Message.obtain();
        messageObtain.what = i;
        messageObtain.setData(bundle);
        messageObtain.replyTo = this.r;
        Messenger messenger = this.q;
        if (messenger != null) {
            messenger.send(messageObtain);
        }
    }

    public final void g(int i, Object obj, long j) {
        synchronized (this.y) {
            try {
                if (this.M != null) {
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    if (obj instanceof Bundle) {
                        messageObtain.setData((Bundle) obj);
                    } else {
                        messageObtain.obj = obj;
                    }
                    this.M.sendMessageDelayed(messageObtain, j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final AMapLocation g0() {
        AMapLocation aMapLocationD = null;
        try {
            pq5 pq5Var = this.p;
            if (pq5Var == null || (aMapLocationD = pq5Var.d()) == null) {
                return aMapLocationD;
            }
            aMapLocationD.setTrustedLevel(3);
            return aMapLocationD;
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "getLastKnownLocation");
            return aMapLocationD;
        }
    }

    public final void h0(Message message) {
        if (message == null) {
            return;
        }
        try {
            Bundle data = message.getData();
            if (data == null) {
                return;
            }
            boolean z = data.getBoolean("j", true);
            Intent intentE0 = E0();
            intentE0.putExtra("j", z);
            intentE0.putExtra("g", 2);
            j(intentE0, false);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "doDisableBackgroundLocation");
        }
    }

    public final void i(Intent intent) {
        try {
            this.b.bindService(intent, this.H, 1);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "startServiceImpl");
        }
    }

    public final void i0(AMapLocation aMapLocation) {
        Message messageObtainMessage = this.d.obtainMessage();
        messageObtainMessage.what = 10;
        messageObtainMessage.obj = aMapLocation;
        this.d.sendMessage(messageObtainMessage);
    }

    public final void j(Intent intent, boolean z) {
        Context context = this.b;
        if (context != null) {
            if (!z) {
                context.startService(intent);
            } else if (!H0()) {
                Log.e("amapapi", "-------------调用后台定位服务，缺少权限：android.permission.FOREGROUND_SERVICE--------------");
                return;
            } else {
                try {
                    this.b.getClass().getMethod("startForegroundService", Intent.class).invoke(this.b, intent);
                } catch (Throwable unused) {
                    this.b.startService(intent);
                }
            }
            this.O = true;
        }
    }

    public final void k(Bundle bundle) {
        ro5 ro5Var;
        AMapLocation parcelable;
        lq5 lq5Var;
        AMapLocation aMapLocation = null;
        if (bundle != null) {
            try {
                bundle.setClassLoader(AMapLocation.class.getClassLoader());
                parcelable = bundle.getParcelable("loc");
                parcelable.getLongitude();
                parcelable.getLatitude();
                zp5.d();
                parcelable.setProvider("lbs");
                this.N = bundle.getString("nb");
                ro5Var = (ro5) bundle.getParcelable("statics");
                try {
                    if (parcelable.getErrorCode() == 0 && (lq5Var = this.e) != null) {
                        lq5Var.v();
                        if (!TextUtils.isEmpty(parcelable.getAdCode())) {
                            lq5.J = parcelable;
                            rq5.E = parcelable;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    xp5.h(th, "AmapLocationManager", "resultLbsLocationSuccess");
                }
            } catch (Throwable th2) {
                th = th2;
                ro5Var = null;
                xp5.h(th, "AmapLocationManager", "resultLbsLocationSuccess");
            }
        } else {
            ro5Var = null;
            parcelable = null;
        }
        lq5 lq5Var2 = this.e;
        if (lq5Var2 != null) {
            parcelable = lq5Var2.a(parcelable, this.N);
        }
        if (this.f != null && (!gq5.q(parcelable) || (this.c.isNeedAddress() && TextUtils.isEmpty(parcelable.getAdCode())))) {
            parcelable = this.f.a(parcelable, this.N);
        }
        AMapLocation aMapLocation2 = parcelable;
        th = null;
        aMapLocation = aMapLocation2;
        if (gq5.q(aMapLocation)) {
            this.C = false;
            o(aMapLocation, ro5Var);
            return;
        }
        this.C = true;
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("mapLoc", aMapLocation);
        bundle2.putParcelable("entity", ro5Var);
        bundle2.putSerializable("ex", th);
        g(TXLiveConstants.PUSH_EVT_ROOM_USER_AUDIO_STATE, bundle2, 10000L);
    }

    public final void k0() {
        try {
            nq5 nq5Var = this.F;
            if (nq5Var != null) {
                nq5Var.f();
                this.F = null;
            }
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "stopAssistantLocation");
        }
    }

    public final void l(Message message) {
        try {
            Bundle data = message.getData();
            AMapLocation aMapLocation = (AMapLocation) data.getParcelable("loc");
            String string = data.getString("lastLocNb");
            o0(aMapLocation);
            if (this.p.c(aMapLocation, string)) {
                this.p.f();
            }
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "doSaveLastLocation");
        }
    }

    public final synchronized void l0(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            try {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("coarse amapLocation is null#2005");
            } catch (Throwable th) {
                xp5.h(th, "ALManager", "handlerCoarseLocation part2");
                return;
            }
        }
        AMapLocationQualityReport aMapLocationQualityReport = this.I;
        if (aMapLocationQualityReport == null) {
            aMapLocationQualityReport = new AMapLocationQualityReport();
            this.I = aMapLocationQualityReport;
        }
        aMapLocationQualityReport.setLocationMode(this.c.getLocationMode());
        if (this.g != null) {
            this.I.setGPSSatellites(aMapLocation.getSatellites());
            this.I.setGpsStatus(this.g.n());
        }
        this.I.setWifiAble(gq5.Y(this.b));
        this.I.setNetworkType(gq5.Z(this.b));
        this.I.setNetUseTime(0L);
        this.I.setInstallHighDangerMockApp(R);
        aMapLocation.setLocationQualityReport(this.I);
        try {
            if (this.i) {
                dq5.h(this.b, aMapLocation);
                i0(aMapLocation.clone());
                cq5.a(this.b).c(aMapLocation);
                cq5.a(this.b).d();
            }
        } catch (Throwable th2) {
            xp5.h(th2, "ALManager", "handlerCoarseLocation part");
        }
        if (this.w) {
            return;
        }
        if (this.g != null) {
            z0();
        }
        f(14, null);
    }

    public final void m(WebView webView) {
        nq5 nq5Var = this.F;
        if (nq5Var == null) {
            nq5Var = new nq5(this.b, webView);
            this.F = nq5Var;
        }
        nq5Var.b();
    }

    public final void n(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putParcelable("loc", aMapLocation);
            f(19, bundle);
        } catch (Throwable th) {
            xp5.h(th, "AMClt", "gReGeoL");
        }
    }

    public final void n0() {
        f(12, null);
        this.l = true;
        this.n = true;
        this.m = true;
        this.o = true;
        this.h = false;
        this.A = false;
        z0();
        dq5 dq5Var = this.z;
        if (dq5Var != null) {
            dq5Var.u(this.b);
        }
        cq5.a(this.b).b();
        dq5.c(this.b);
        fo5 fo5Var = this.B;
        if (fo5Var != null) {
            fo5Var.s().sendEmptyMessage(11);
        } else {
            ServiceConnection serviceConnection = this.H;
            if (serviceConnection != null) {
                this.b.unbindService(serviceConnection);
            }
        }
        try {
            if (this.O) {
                this.b.stopService(E0());
            }
        } catch (Throwable unused) {
        }
        this.O = false;
        ArrayList arrayList = this.j;
        if (arrayList != null) {
            arrayList.clear();
            this.j = null;
        }
        this.H = null;
        q0();
        zm5$e zm5_e = this.v;
        if (zm5_e != null) {
            try {
                bq5.b(zm5_e, HandlerThread.class, "quitSafely", new Object[0]);
            } catch (Throwable unused2) {
                this.v.quit();
            }
        }
        this.v = null;
        zm5$f zm5_f = this.d;
        if (zm5_f != null) {
            zm5_f.removeCallbacksAndMessages(null);
        }
        pq5 pq5Var = this.p;
        if (pq5Var != null) {
            pq5Var.e();
            this.p = null;
        }
    }

    public final synchronized void o(AMapLocation aMapLocation, ro5 ro5Var) {
        try {
            zp5.d();
            if (aMapLocation == null) {
                aMapLocation = new AMapLocation("");
                aMapLocation.setErrorCode(8);
                aMapLocation.setLocationDetail("amapLocation is null#0801");
            }
            AMapLocationQualityReport aMapLocationQualityReport = this.I;
            if (aMapLocationQualityReport == null) {
                aMapLocationQualityReport = new AMapLocationQualityReport();
                this.I = aMapLocationQualityReport;
            }
            aMapLocationQualityReport.setLocationMode(this.c.getLocationMode());
            lq5 lq5Var = this.e;
            if (lq5Var != null) {
                this.I.setGPSSatellites(lq5Var.z());
                this.I.setGpsStatus(this.e.x());
            }
            this.I.setWifiAble(gq5.Y(this.b));
            this.I.setNetworkType(gq5.Z(this.b));
            if (aMapLocation.getLocationType() == 1 || "gps".equalsIgnoreCase(aMapLocation.getProvider())) {
                this.I.setNetUseTime(0L);
            }
            if (ro5Var != null) {
                this.I.setNetUseTime(ro5Var.a());
            }
            this.I.setInstallHighDangerMockApp(R);
            aMapLocation.setLocationQualityReport(this.I);
            try {
                if (this.i) {
                    p(aMapLocation, this.N);
                    if (ro5Var != null) {
                        ro5Var.k(gq5.B());
                    }
                    dq5.i(this.b, aMapLocation, ro5Var);
                    dq5.h(this.b, aMapLocation);
                    i0(aMapLocation.clone());
                    cq5.a(this.b).c(aMapLocation);
                    cq5.a(this.b).d();
                }
            } catch (Throwable th) {
                xp5.h(th, "ALManager", "handlerLocation part2");
            }
            if (this.w) {
                return;
            }
            if (this.c.isOnceLocation()) {
                z0();
                f(14, null);
            }
        } catch (Throwable th2) {
            xp5.h(th2, "ALManager", "handlerLocation part3");
        }
    }

    public final void o0(AMapLocation aMapLocation) {
        AMapLocation aMapLocationA;
        if (aMapLocation == null) {
            return;
        }
        try {
            np5 np5Var = pq5.g;
            if (np5Var == null) {
                pq5 pq5Var = this.p;
                aMapLocationA = pq5Var != null ? pq5Var.d() : null;
            } else {
                aMapLocationA = np5Var.a();
            }
            dq5.o(aMapLocationA, aMapLocation);
        } catch (Throwable unused) {
        }
    }

    public final void p(AMapLocation aMapLocation, String str) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("loc", aMapLocation);
        bundle.putString("lastLocNb", str);
        g(1014, bundle, 0L);
    }

    public final void q(AMapLocationClientOption aMapLocationClientOption) {
        try {
            this.E = aMapLocationClientOption.clone();
            g(TXLiveConstants.PUSH_EVT_ROOM_IN, aMapLocationClientOption.clone(), 0L);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "setLocationOption");
        }
    }

    public final void q0() {
        synchronized (this.y) {
            try {
                zm5$d zm5_d = this.M;
                if (zm5_d != null) {
                    zm5_d.removeCallbacksAndMessages(null);
                }
                this.M = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void r(AMapLocationListener aMapLocationListener) {
        try {
            g(1002, aMapLocationListener, 0L);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "setLocationListener");
        }
    }

    public final void r0(AMapLocation aMapLocation) {
        try {
            if (this.m && this.q != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("optBundle", xp5.a(this.c));
                f(0, bundle);
                if (this.i) {
                    f(13, null);
                }
                this.m = false;
            }
            l0(aMapLocation);
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "resultGpsLocationSuccess");
        }
    }

    public final void s(IReGeoLocationCallback iReGeoLocationCallback) {
        this.D = iReGeoLocationCallback;
    }

    public final boolean u0() {
        boolean z = false;
        int i = 0;
        while (this.q == null) {
            try {
                Thread.sleep(100L);
                i++;
                if (i >= 50) {
                    break;
                }
            } catch (Throwable th) {
                xp5.h(th, "ALManager", "checkAPSManager");
            }
        }
        if (this.q == null) {
            Message messageObtain = Message.obtain();
            Bundle bundle = new Bundle();
            AMapLocation aMapLocation = new AMapLocation("");
            aMapLocation.setErrorCode(10);
            aMapLocation.setLocationDetail(!gq5.d0(this.b.getApplicationContext()) ? "请检查配置文件是否配置服务，并且manifest中service标签是否配置在application标签内#1003" : "启动ApsServcie失败#1001");
            bundle.putParcelable("loc", aMapLocation);
            messageObtain.setData(bundle);
            messageObtain.what = 1;
            this.d.sendMessage(messageObtain);
        } else {
            z = true;
        }
        if (!z) {
            dq5.p(null, !gq5.d0(this.b.getApplicationContext()) ? TXLiveConstants.PLAY_WARNING_RECONNECT : 2101);
        }
        return z;
    }

    public final synchronized void v0() {
        try {
            int i = Build$VERSION.SDK_INT;
            if (i >= 31 || this.b.getApplicationInfo().targetSdkVersion < 29 || gq5.N(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) {
                if ((i >= 31 || this.b.getApplicationInfo().targetSdkVersion >= 29 || gq5.N(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || gq5.N(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O")) && (i < 31 || gq5.N(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19DT0FSU0VfTE9DQVRJT04=") || gq5.N(this.b, "EYW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19GSU5FX0xPQ0FUSU9O"))) {
                    if (this.c == null) {
                        this.c = new AMapLocationClientOption();
                    }
                    if (this.i) {
                        return;
                    }
                    this.i = true;
                    zp5.d();
                    long gpsFirstTimeout = 0;
                    g(1029, null, 0L);
                    int i2 = zm5$c.a[this.c.getLocationMode().ordinal()];
                    if (i2 == 1) {
                        g(1027, null, 0L);
                        g(1017, null, 0L);
                        g(1016, null, 0L);
                        g(TXLiveConstants.PUSH_EVT_ROOM_USER_ENTER, null, 0L);
                        return;
                    }
                    if (i2 == 2) {
                        if (gq5.f0(this.b)) {
                            d(1016);
                            g(1017, null, 0L);
                            g(TXLiveConstants.PUSH_EVT_ROOM_USER_EXIT, null, 0L);
                            g(1026, null, 0L);
                            return;
                        }
                        d(1016);
                        g(1027, null, 0L);
                        g(TXLiveConstants.PUSH_EVT_ROOM_USER_EXIT, null, 0L);
                        g(1015, null, 0L);
                        return;
                    }
                    if (i2 == 3) {
                        if (gq5.f0(this.b)) {
                            d(1016);
                            g(1017, null, 0L);
                            g(TXLiveConstants.PUSH_EVT_ROOM_USER_EXIT, null, 0L);
                            g(1026, null, 0L);
                            return;
                        }
                        g(1027, null, 0L);
                        g(1015, null, 0L);
                        if (this.c.isGpsFirst() && this.c.isOnceLocation()) {
                            gpsFirstTimeout = this.c.getGpsFirstTimeout();
                        }
                        g(1016, null, gpsFirstTimeout);
                        g(TXLiveConstants.PUSH_EVT_ROOM_USER_ENTER, null, gpsFirstTimeout);
                    }
                    return;
                }
            }
            x0();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void x0() {
        AMapLocation aMapLocation = new AMapLocation("");
        aMapLocation.setErrorCode(12);
        aMapLocation.setLocationDetail("定位权限被禁用,请授予应用定位权限 #1201");
        if (this.I == null) {
            this.I = new AMapLocationQualityReport();
        }
        AMapLocationQualityReport aMapLocationQualityReport = new AMapLocationQualityReport();
        this.I = aMapLocationQualityReport;
        aMapLocationQualityReport.setGpsStatus(4);
        this.I.setGPSSatellites(0);
        this.I.setLocationMode(this.c.getLocationMode());
        this.I.setWifiAble(gq5.Y(this.b));
        this.I.setNetworkType(gq5.Z(this.b));
        this.I.setNetUseTime(0L);
        aMapLocation.setLocationQualityReport(this.I);
        dq5.p(null, 2121);
        i0(aMapLocation);
    }

    public final void z0() {
        try {
            zp5.d();
            d(1025);
            d(TXLiveConstants.PUSH_EVT_ROOM_USER_VIDEO_STATE);
            lq5 lq5Var = this.e;
            if (lq5Var != null) {
                lq5Var.b();
            }
            rq5 rq5Var = this.f;
            if (rq5Var != null) {
                rq5Var.b();
            }
            jq5 jq5Var = this.g;
            if (jq5Var != null) {
                jq5Var.b();
            }
            d(1016);
            g(1030, null, 0L);
            this.i = false;
            this.t = 0;
        } catch (Throwable th) {
            xp5.h(th, "ALManager", "stopLocation");
        }
    }
}

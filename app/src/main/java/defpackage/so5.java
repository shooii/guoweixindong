package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.provider.Settings$Secure;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.location.AMapLocationClientOption$AMapLocationProtocol;
import com.amap.api.location.AMapLocationClientOption$GeoLanguage;
import com.tencent.liteav.TXLiteAVCode;
import com.tencent.rtmp.TXLiveConstants;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class so5 {
    public static String[] N = {"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
    public static String O = "android.permission.ACCESS_BACKGROUND_LOCATION";
    public static volatile boolean P = false;
    public Handler G;
    public fp5 H;
    public boolean I;
    public String L;
    public uo5 M;
    public Context a = null;
    public ConnectivityManager b = null;
    public kp5 c = null;
    public dp5 d = null;
    public mp5 e = null;
    public tp5 f = null;
    public ArrayList g = new ArrayList();
    public so5$b h = null;
    public AMapLocationClientOption i = new AMapLocationClientOption();
    public yo5 j = null;
    public long k = 0;
    public int l = 0;
    public up5 m = null;
    public boolean n = false;
    public String o = null;
    public rp5 p = null;
    public StringBuilder q = new StringBuilder();
    public boolean r = true;
    public boolean s = true;
    public AMapLocationClientOption$GeoLanguage t = AMapLocationClientOption$GeoLanguage.DEFAULT;
    public boolean u = true;
    public boolean v = false;
    public String w = null;
    public StringBuilder x = null;
    public boolean y = false;
    public boolean z = false;
    public int A = 12;
    public boolean B = true;
    public ap5 C = null;
    public boolean D = false;
    public xo5 E = null;
    public String F = null;
    public IntentFilter J = null;
    public LocationManager K = null;

    public so5(boolean z) {
        this.I = z;
    }

    public static yo5 b(int i, String str) {
        yo5 yo5Var = new yo5("");
        yo5Var.setErrorCode(i);
        yo5Var.setLocationDetail(str);
        if (i == 15) {
            dq5.p(null, 2151);
        }
        return yo5Var;
    }

    public static void x(yo5 yo5Var) {
        if (yo5Var.getErrorCode() == 0 && yo5Var.getLocationType() == 0) {
            yo5Var.setLocationType(("-5".equals(yo5Var.A()) || SdkVersion.MINI_VERSION.equals(yo5Var.A()) || "2".equals(yo5Var.A()) || "14".equals(yo5Var.A()) || "24".equals(yo5Var.A()) || "-1".equals(yo5Var.A())) ? 5 : 6);
        }
    }

    public final void A() {
        this.F = null;
        this.y = false;
        this.z = false;
        mp5 mp5Var = this.e;
        if (mp5Var != null) {
            mp5Var.t(this.a);
        }
        xo5 xo5Var = this.E;
        if (xo5Var != null) {
            xo5Var.c();
        }
        if (this.f != null) {
            this.f = null;
        }
        fp5 fp5Var = this.H;
        if (fp5Var != null) {
            fp5Var.e(this.I);
        }
        H();
        ArrayList arrayList = this.g;
        if (arrayList != null) {
            arrayList.clear();
        }
        ap5 ap5Var = this.C;
        if (ap5Var != null) {
            ap5Var.i();
        }
        this.j = null;
        this.a = null;
        this.x = null;
        this.K = null;
    }

    public final void B() {
        uo5 uo5Var = this.M;
        if (uo5Var != null) {
            uo5Var.s();
        }
    }

    public final void C() {
        kp5 kp5Var;
        try {
            if (this.a == null) {
                return;
            }
            uo5 uo5Var = this.M;
            if (uo5Var == null) {
                uo5Var = new uo5(this.a);
                this.M = uo5Var;
            }
            dp5 dp5Var = this.d;
            if (dp5Var == null || (kp5Var = this.c) == null) {
                return;
            }
            uo5Var.h(dp5Var, kp5Var, this.G);
        } catch (Throwable th) {
            ak5.l(th, "as", "stc");
        }
    }

    public final void D() {
        uo5 uo5Var = this.M;
        if (uo5Var != null) {
            uo5Var.e();
        }
    }

    public final void E() {
        if (this.p != null) {
            try {
                if (this.i == null) {
                    this.i = new AMapLocationClientOption();
                }
                this.p.e(this.i.getHttpTimeOut(), this.i.getLocationProtocol().equals(AMapLocationClientOption$AMapLocationProtocol.HTTPS), F());
            } catch (Throwable unused) {
            }
        }
    }

    public final int F() {
        int i;
        if (this.i.getGeoLanguage() == null || (i = so5$a.a[this.i.getGeoLanguage().ordinal()]) == 1) {
            return 0;
        }
        if (i != 2) {
            return i != 3 ? 0 : 2;
        }
        return 1;
    }

    public final void G() {
        boolean zIsNeedAddress;
        boolean z;
        boolean zIsOffset;
        AMapLocationClientOption$GeoLanguage geoLanguage = AMapLocationClientOption$GeoLanguage.DEFAULT;
        boolean zIsLocationCacheEnable = true;
        try {
            geoLanguage = this.i.getGeoLanguage();
            zIsNeedAddress = this.i.isNeedAddress();
            try {
                zIsOffset = this.i.isOffset();
                try {
                    zIsLocationCacheEnable = this.i.isLocationCacheEnable();
                    this.v = this.i.isOnceLocationLatest();
                    this.D = this.i.isSensorEnable();
                    if (zIsOffset != this.s || zIsNeedAddress != this.r || zIsLocationCacheEnable != this.u || geoLanguage != this.t) {
                        O();
                    }
                } catch (Throwable unused) {
                    z = zIsLocationCacheEnable;
                    zIsLocationCacheEnable = zIsOffset;
                    boolean z2 = z;
                    zIsOffset = zIsLocationCacheEnable;
                    zIsLocationCacheEnable = z2;
                }
            } catch (Throwable unused2) {
                z = true;
            }
        } catch (Throwable unused3) {
            zIsNeedAddress = true;
            z = true;
        }
        this.s = zIsOffset;
        this.r = zIsNeedAddress;
        this.u = zIsLocationCacheEnable;
        this.t = geoLanguage;
    }

    public final void H() {
        so5$b so5_b;
        try {
            Context context = this.a;
            if (context != null && (so5_b = this.h) != null) {
                context.unregisterReceiver(so5_b);
            }
        } catch (Throwable th) {
            try {
                xp5.h(th, "Aps", "destroy");
            } catch (Throwable th2) {
                this.h = null;
                throw th2;
            }
        }
        this.h = null;
        dp5 dp5Var = this.d;
        if (dp5Var != null) {
            dp5Var.m(this.I);
        }
        kp5 kp5Var = this.c;
        if (kp5Var != null) {
            kp5Var.n(this.I);
        }
    }

    public final void I() {
        try {
            if (this.h == null) {
                this.h = new so5$b(this);
            }
            if (this.J == null) {
                IntentFilter intentFilter = new IntentFilter();
                this.J = intentFilter;
                intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
                this.J.addAction("android.net.wifi.SCAN_RESULTS");
                this.J.addAction("android.net.wifi.STATE_CHANGE");
            }
            this.a.registerReceiver(this.h, this.J);
        } catch (Throwable th) {
            xp5.h(th, "Aps", "initBroadcastListener");
        }
    }

    public final byte[] J() {
        if (this.m == null) {
            this.m = new up5();
        }
        AMapLocationClientOption aMapLocationClientOption = this.i;
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption = new AMapLocationClientOption();
            this.i = aMapLocationClientOption;
        }
        if (this.d != null && this.c != null) {
            this.m.b(this.a, aMapLocationClientOption.isNeedAddress(), this.i.isOffset(), this.d, this.c, this.b, this.F, this.H);
        }
        return this.m.e();
    }

    public final boolean K() {
        return this.k == 0 || gq5.B() - this.k > 20000;
    }

    public final void L() {
        kp5 kp5Var = this.c;
        if (kp5Var == null) {
            return;
        }
        kp5Var.f(this.n);
    }

    public final boolean M() {
        kp5 kp5Var = this.c;
        if (kp5Var != null) {
            this.g = kp5Var.q();
        }
        ArrayList arrayList = this.g;
        return arrayList == null || arrayList.size() <= 0;
    }

    public final void N() {
        if (this.w != null) {
            this.w = null;
        }
        StringBuilder sb = this.x;
        if (sb != null) {
            sb.delete(0, sb.length());
        }
    }

    public final void O() {
        try {
            mp5 mp5Var = this.e;
            if (mp5Var != null) {
                mp5Var.f();
            }
            z(null);
            this.B = false;
            xo5 xo5Var = this.E;
            if (xo5Var != null) {
                xo5Var.c();
            }
        } catch (Throwable th) {
            xp5.h(th, "Aps", "cleanCache");
        }
    }

    public final yo5 a(double d, double d2) {
        try {
            String strD = this.p.d(this.a, d, d2);
            if (!strD.contains("\"status\":\"1\"")) {
                return null;
            }
            yo5 yo5VarB = this.f.b(strD);
            yo5VarB.setLatitude(d);
            yo5VarB.setLongitude(d2);
            return yo5VarB;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:86:0x0179 A[Catch: all -> 0x0195, TryCatch #2 {all -> 0x0195, blocks: (B:81:0x0169, B:84:0x016f, B:86:0x0179, B:89:0x0183, B:92:0x018d, B:93:0x0192), top: B:110:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x017d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0183 A[Catch: all -> 0x0195, TryCatch #2 {all -> 0x0195, blocks: (B:81:0x0169, B:84:0x016f, B:86:0x0179, B:89:0x0183, B:92:0x018d, B:93:0x0192), top: B:110:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0187  */
    /* JADX WARN: Code duplicated, block: B:92:0x018d A[Catch: all -> 0x0195, TryCatch #2 {all -> 0x0195, blocks: (B:81:0x0169, B:84:0x016f, B:86:0x0179, B:89:0x0183, B:92:0x018d, B:93:0x0192), top: B:110:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0192 A[Catch: all -> 0x0195, TRY_LEAVE, TryCatch #2 {all -> 0x0195, blocks: (B:81:0x0169, B:84:0x016f, B:86:0x0179, B:89:0x0183, B:92:0x018d, B:93:0x0192), top: B:110:0x0169 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01af  */
    public final yo5 c(ro5 ro5Var) {
        yo5 yo5Var;
        kp5 kp5Var;
        float fH;
        ap5 ap5Var;
        long jK;
        kp5 kp5Var2;
        y();
        ro5Var.n("conitue");
        if (this.a == null) {
            ro5Var.p("#0101");
            this.q.append("context is null#0101");
            return b(1, this.q.toString());
        }
        int i = this.l + 1;
        this.l = i;
        if (i == 1) {
            L();
        }
        if (o(this.k) && gq5.r(this.j)) {
            if (this.u && wp5.f(this.j.getTime())) {
                this.j.setLocationType(2);
            }
            return this.j;
        }
        ap5 ap5Var2 = this.C;
        if (ap5Var2 != null) {
            if (this.D) {
                ap5Var2.a();
            } else {
                ap5Var2.c();
            }
        }
        try {
            boolean z = this.i.isOnceLocationLatest() || !this.i.isOnceLocation();
            kp5 kp5Var3 = this.c;
            if (kp5Var3 != null) {
                kp5Var3.l(z);
                this.g = this.c.q();
            }
        } catch (Throwable th) {
            xp5.h(th, "Aps", "getLocation getScanResultsParam");
        }
        try {
            dp5 dp5Var = this.d;
            if (dp5Var != null) {
                dp5Var.n(false, M());
            }
        } catch (Throwable th2) {
            xp5.h(th2, "Aps", "getLocation getCgiListParam");
        }
        String strV = v(ro5Var);
        this.w = strV;
        if (TextUtils.isEmpty(strV)) {
            return b(this.A, this.q.toString());
        }
        this.x = g(this.x);
        kp5 kp5Var4 = this.c;
        if (kp5Var4 != null && kp5Var4.A()) {
            yo5 yo5VarB = b(15, "networkLocation has been mocked!#1502");
            ro5Var.p("#1502");
            yo5VarB.setMock(true);
            yo5VarB.setTrustedLevel(4);
            return yo5VarB;
        }
        boolean zK = K();
        dp5 dp5Var2 = this.d;
        yo5 yo5VarB2 = null;
        yo5 yo5VarB3 = (dp5Var2 == null || (kp5Var2 = this.c) == null) ? null : this.e.b(dp5Var2, zK, this.j, kp5Var2, this.x, this.w, this.a, false);
        try {
            if (!gq5.r(yo5VarB3)) {
                yo5VarB3 = q(true, ro5Var);
                if (gq5.r(yo5VarB3)) {
                    yo5VarB3.D("new");
                    this.e.k(this.x.toString());
                    dp5 dp5Var3 = this.d;
                    if (dp5Var3 != null) {
                        this.e.j(dp5Var3.B());
                    }
                } else {
                    dp5 dp5Var4 = this.d;
                    if (dp5Var4 != null && (kp5Var = this.c) != null) {
                        yo5VarB2 = this.e.b(dp5Var4, false, this.j, kp5Var, this.x, this.w, this.a, true);
                    }
                    if (gq5.r(yo5VarB2)) {
                        ro5Var.p("#0001");
                        yo5VarB2.setTrustedLevel(2);
                        z(yo5VarB2);
                        yo5Var = yo5VarB2;
                    } else {
                        yo5Var = yo5VarB3;
                    }
                }
                if (this.c != null && yo5Var != null) {
                    jK = kp5.k();
                    if (jK <= 15) {
                        yo5Var.setTrustedLevel(1);
                    } else if (jK <= 120) {
                        yo5Var.setTrustedLevel(2);
                    } else if (jK <= 600) {
                        yo5Var.setTrustedLevel(3);
                    } else {
                        yo5Var.setTrustedLevel(4);
                    }
                }
                this.e.m(this.w, this.x, yo5Var, this.a, true);
                gq5.r(yo5Var);
                StringBuilder sb = this.x;
                sb.delete(0, sb.length());
                if (yo5Var != null) {
                    if (this.D || (ap5Var = this.C) == null) {
                        yo5Var.setAltitude(0.0d);
                        fH = 0.0f;
                        yo5Var.setBearing(0.0f);
                    } else {
                        yo5Var.setAltitude(ap5Var.e());
                        yo5Var.setBearing(this.C.g());
                        fH = (float) this.C.h();
                    }
                    yo5Var.setSpeed(fH);
                }
                z(yo5Var);
                return this.j;
            }
            yo5VarB3.setTrustedLevel(2);
            if (this.c != null) {
                jK = kp5.k();
                if (jK <= 15) {
                    yo5Var.setTrustedLevel(1);
                } else if (jK <= 120) {
                    yo5Var.setTrustedLevel(2);
                } else if (jK <= 600) {
                    yo5Var.setTrustedLevel(3);
                } else {
                    yo5Var.setTrustedLevel(4);
                }
            }
        } catch (Throwable unused) {
        }
        z(yo5VarB3);
        yo5Var = yo5VarB3;
        this.e.m(this.w, this.x, yo5Var, this.a, true);
        gq5.r(yo5Var);
        StringBuilder sb2 = this.x;
        sb2.delete(0, sb2.length());
        if (yo5Var != null) {
            if (this.D) {
                yo5Var.setAltitude(0.0d);
                fH = 0.0f;
                yo5Var.setBearing(0.0f);
            } else {
                yo5Var.setAltitude(0.0d);
                fH = 0.0f;
                yo5Var.setBearing(0.0f);
            }
            yo5Var.setSpeed(fH);
        }
        z(yo5Var);
        return this.j;
    }

    public final yo5 d(yo5 yo5Var) {
        this.E.d(this.u);
        return this.E.b(yo5Var);
    }

    public final yo5 e(yo5 yo5Var, gl5 gl5Var, ro5 ro5Var) {
        if (gl5Var != null) {
            try {
                byte[] bArr = gl5Var.a;
                if (bArr != null && bArr.length != 0) {
                    tp5 tp5Var = new tp5();
                    String str = new String(gl5Var.a, "UTF-8");
                    if (str.contains("\"status\":\"0\"")) {
                        yo5 yo5VarC = tp5Var.c(str, this.a, gl5Var, ro5Var);
                        yo5VarC.J(this.x.toString());
                        return yo5VarC;
                    }
                    if (!str.contains("</body></html>")) {
                        return null;
                    }
                    yo5Var.setErrorCode(5);
                    kp5 kp5Var = this.c;
                    if (kp5Var == null || !kp5Var.i(this.b)) {
                        ro5Var.p("#0502");
                        this.q.append("请求可能被劫持了#0502");
                        dq5.p(null, 2052);
                    } else {
                        ro5Var.p("#0501");
                        this.q.append("您连接的是一个需要登录的网络，请确认已经登入网络#0501");
                        dq5.p(null, 2051);
                    }
                    yo5Var.setLocationDetail(this.q.toString());
                    return yo5Var;
                }
            } catch (Throwable th) {
                yo5Var.setErrorCode(4);
                xp5.h(th, "Aps", "checkResponseEntity");
                ro5Var.p("#0403");
                this.q.append("check response exception ex is" + th.getMessage() + "#0403");
                yo5Var.setLocationDetail(this.q.toString());
                return yo5Var;
            }
        }
        yo5Var.setErrorCode(4);
        this.q.append("网络异常,请求异常#0403");
        ro5Var.p("#0403");
        yo5Var.J(this.x.toString());
        yo5Var.setLocationDetail(this.q.toString());
        if (gl5Var != null) {
            dq5.p(gl5Var.d, 2041);
        }
        return yo5Var;
    }

    public final yo5 f(boolean z, ro5 ro5Var) {
        ro5Var.n(z ? "statics" : "first");
        if (this.a == null) {
            ro5Var.p("#0101");
            this.q.append("context is null#0101");
            dq5.p(null, TXLiveConstants.PLAY_EVT_CHANGE_ROTATION);
            return b(1, this.q.toString());
        }
        kp5 kp5Var = this.c;
        if (kp5Var != null && kp5Var.A()) {
            ro5Var.p("#1502");
            return b(15, "networkLocation has been mocked!#1502");
        }
        r();
        if (TextUtils.isEmpty(this.w)) {
            return b(this.A, this.q.toString());
        }
        yo5 yo5VarQ = q(z, ro5Var);
        if (gq5.r(yo5VarQ) && !P) {
            this.e.k(this.x.toString());
            dp5 dp5Var = this.d;
            if (dp5Var != null) {
                this.e.j(dp5Var.B());
            }
            z(yo5VarQ);
        }
        P = true;
        return yo5VarQ;
    }

    public final StringBuilder g(StringBuilder sb) {
        if (sb == null) {
            sb = new StringBuilder(700);
        } else {
            sb.delete(0, sb.length());
        }
        dp5 dp5Var = this.d;
        if (dp5Var != null && this.c != null) {
            sb.append(dp5Var.L());
            sb.append(this.c.B());
        }
        return sb;
    }

    public final void h() {
        dp5 dp5Var = this.d;
        if (dp5Var != null) {
            dp5Var.r();
        }
    }

    public final void i(Context context) {
        try {
            if (this.a != null) {
                return;
            }
            this.E = new xo5();
            Context applicationContext = context.getApplicationContext();
            this.a = applicationContext;
            gq5.D(applicationContext);
            if (this.c == null) {
                this.c = new kp5(this.a, (WifiManager) gq5.h(this.a, "wifi"), this.G);
            }
            if (this.d == null) {
                this.d = new dp5(this.a, this.G);
            }
            this.H = new fp5(context, this.G);
            if (this.e == null) {
                this.e = new mp5();
            }
            if (this.f == null) {
                this.f = new tp5();
            }
        } catch (Throwable th) {
            th.printStackTrace();
            xp5.h(th, "Aps", "initBase");
        }
    }

    public final void j(Handler handler) {
        this.G = handler;
    }

    public final void k(AMapLocation aMapLocation) {
        if (aMapLocation != null && aMapLocation.getErrorCode() == 0) {
            ep5 ep5Var = new ep5();
            ep5Var.a = aMapLocation.getLocationType();
            ep5Var.d = aMapLocation.getTime();
            ep5Var.e = (int) aMapLocation.getAccuracy();
            ep5Var.b = aMapLocation.getLatitude();
            ep5Var.c = aMapLocation.getLongitude();
            if (aMapLocation.getLocationType() == 1) {
                this.H.c(ep5Var);
            }
            if (aMapLocation.getLocationType() == 12) {
                this.H.h(ep5Var);
            }
        }
    }

    public final void l(AMapLocationClientOption aMapLocationClientOption) {
        AMapLocationClientOption aMapLocationClientOption2;
        this.i = aMapLocationClientOption;
        if (aMapLocationClientOption == null) {
            aMapLocationClientOption2 = new AMapLocationClientOption();
            this.i = aMapLocationClientOption2;
        } else {
            aMapLocationClientOption2 = aMapLocationClientOption;
        }
        kp5 kp5Var = this.c;
        if (kp5Var != null) {
            aMapLocationClientOption2.isWifiActiveScan();
            kp5Var.g(this.i.isWifiScan(), this.i.isMockEnable(), AMapLocationClientOption.isOpenAlwaysScanWifi(), aMapLocationClientOption.getScanWifiInterval());
        }
        E();
        mp5 mp5Var = this.e;
        if (mp5Var != null) {
            mp5Var.i(this.i);
        }
        tp5 tp5Var = this.f;
        if (tp5Var != null) {
            tp5Var.d(this.i);
        }
        dp5 dp5Var = this.d;
        if (dp5Var != null) {
            dp5Var.x(this.i.isNoLocReqCgiEnable());
        }
        G();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(yo5 yo5Var, int i) {
        if (yo5Var != 0 && yo5Var.getErrorCode() == 0) {
            ep5 ep5Var = new ep5();
            ep5Var.d = yo5Var.getTime();
            ep5Var.e = (int) yo5Var.getAccuracy();
            ep5Var.b = yo5Var.getLatitude();
            ep5Var.c = yo5Var.getLongitude();
            ep5Var.a = i;
            ep5Var.g = Integer.parseInt(yo5Var.A());
            ep5Var.h = yo5Var.P();
            this.H.k(ep5Var);
        }
    }

    public final void n(boolean z) {
        dp5 dp5Var = this.d;
        if (dp5Var != null) {
            dp5Var.s(z);
        }
    }

    public final boolean o(long j) {
        if (!this.B) {
            this.B = true;
            return false;
        }
        if (gq5.B() - j < 800) {
            if ((gq5.r(this.j) ? gq5.g() - this.j.getTime() : 0L) <= 10000) {
                return true;
            }
        }
        return false;
    }

    public final yo5 p(boolean z) {
        kp5 kp5Var = this.c;
        if (kp5Var != null && kp5Var.A()) {
            return b(15, "networkLocation has been mocked!#1502");
        }
        if (TextUtils.isEmpty(this.w)) {
            return b(this.A, this.q.toString());
        }
        yo5 yo5VarA = this.e.a(this.a, this.w, this.x, true, z);
        if (gq5.r(yo5VarA)) {
            z(yo5VarA);
        }
        return yo5VarA;
    }

    public final yo5 q(boolean z, ro5 ro5Var) {
        StringBuilder sb;
        StringBuilder sb2;
        String str;
        String str2;
        try {
            if (TextUtils.isEmpty(this.L)) {
                this.L = fr5.o(wq5.n(this.a) + "," + wq5.D(this.a));
            }
            StringBuilder sb3 = this.q;
            sb3.append("#id:");
            sb3.append(this.L);
        } catch (Throwable unused) {
        }
        yo5 yo5Var = new yo5("");
        try {
            byte[] bArrJ = J();
            long jB = gq5.B();
            this.k = jB;
            ro5Var.b(jB);
            try {
                xp5.r(this.a);
                sp5 sp5VarC = this.p.c(this.a, bArrJ, xp5.d(), xp5.n(), z);
                sp5VarC.j();
                String strM = sp5VarC.m();
                uq5.e(this.a);
                boolean z2 = !TextUtils.isEmpty(strM) && strM.contains("dualstack");
                int i = pp5.k;
                if (uq5.t() && uq5.I() && z2) {
                    i = pp5.l;
                }
                String strE = uq5.E() ? null : pp5.d(this.a).e(sp5VarC, i);
                ro5Var.c(i == pp5.l ? "v6" : "v4");
                gl5 gl5VarA = this.p.a(sp5VarC);
                long jB2 = gq5.B();
                if (!TextUtils.isEmpty(strE)) {
                    boolean z3 = gl5VarA.f;
                    Context context = this.a;
                    if (z3) {
                        pp5.d(context).g(false, i);
                        pp5.d(this.a).f(i);
                    } else {
                        pp5.d(context).g(true, i);
                    }
                }
                if (gl5VarA == null || TextUtils.isEmpty(strE)) {
                    ro5Var.l("SUCCESS");
                } else if (gl5VarA.f) {
                    ro5Var.f(strE);
                    ro5Var.i("FAIL");
                    ro5Var.l("SUCCESS");
                } else {
                    ro5Var.f(strE);
                    ro5Var.i("SUCCESS");
                }
                uo5 uo5Var = this.M;
                if (uo5Var != null) {
                    uo5Var.s();
                }
                ro5Var.e(jB2);
                if (gl5VarA != null) {
                    if (!TextUtils.isEmpty(gl5VarA.c)) {
                        this.q.append("#csid:" + gl5VarA.c);
                    }
                    str2 = gl5VarA.d;
                    yo5Var.J(this.x.toString());
                } else {
                    str2 = "";
                }
                yo5 yo5VarE = e(yo5Var, gl5VarA, ro5Var);
                if (yo5VarE != null) {
                    return yo5VarE;
                }
                byte[] bArrG = lp5.g(gl5VarA.a);
                if (bArrG == null) {
                    yo5Var.setErrorCode(5);
                    ro5Var.p("#0503");
                    this.q.append("解密数据失败#0503");
                    yo5Var.setLocationDetail(this.q.toString());
                    dq5.p(str2, 2053);
                    return yo5Var;
                }
                yo5 yo5VarA = this.f.a(yo5Var, bArrG, ro5Var);
                if (gq5.r(yo5VarA)) {
                    x(yo5VarA);
                    yo5VarA.setOffset(this.s);
                    yo5VarA.u(this.r);
                    yo5VarA.F(String.valueOf(this.t));
                    yo5VarA.D("new");
                    yo5VarA.setLocationDetail(this.q.toString());
                    this.F = yo5VarA.q();
                    return yo5VarA;
                }
                String strV = yo5VarA.v();
                this.o = strV;
                dq5.p(str2, !TextUtils.isEmpty(strV) ? 2062 : 2061);
                yo5VarA.setErrorCode(6);
                ro5Var.p("#0601");
                StringBuilder sb4 = this.q;
                StringBuilder sb5 = new StringBuilder("location faile retype:");
                sb5.append(yo5VarA.A());
                sb5.append(" rdesc:");
                sb5.append(TextUtils.isEmpty(this.o) ? "" : this.o);
                sb5.append("#0601");
                sb4.append(sb5.toString());
                yo5VarA.J(this.x.toString());
                yo5VarA.setLocationDetail(this.q.toString());
                return yo5VarA;
            } catch (Throwable th) {
                gq5.B();
                ro5Var.l("FAIL");
                pp5.d(this.a).g(false, pp5.k);
                xp5.h(th, "Aps", "getApsLoc req");
                dq5.s("/mobile/binary", th);
                if (gq5.Q(this.a)) {
                    if (th instanceof sq5) {
                        sq5 sq5Var = th;
                        if (sq5Var.a().contains("网络异常状态码")) {
                            ro5Var.p("#0404");
                            StringBuilder sb6 = this.q;
                            sb6.append("网络异常，状态码错误#0404");
                            sb6.append(sq5Var.f());
                        } else if (sq5Var.f() == 23 || Math.abs((gq5.B() - this.k) - this.i.getHttpTimeOut()) < 500) {
                            ro5Var.p("#0402");
                            sb2 = this.q;
                            str = "网络异常，连接超时#0402";
                        } else {
                            sb = new StringBuilder("#0403,");
                        }
                        yo5 yo5VarB = b(4, this.q.toString());
                        yo5VarB.J(this.x.toString());
                        return yo5VarB;
                    }
                    sb = new StringBuilder("#0403,");
                    sb.append(th.getMessage());
                    ro5Var.p(sb.toString());
                    this.q.append("网络异常,请求异常#0403");
                    yo5 yo5VarB2 = b(4, this.q.toString());
                    yo5VarB2.J(this.x.toString());
                    return yo5VarB2;
                }
                ro5Var.p("#0401");
                sb2 = this.q;
                str = "网络异常，未连接到网络，请连接网络#0401";
                sb2.append(str);
                yo5 yo5VarB3 = b(4, this.q.toString());
                yo5VarB3.J(this.x.toString());
                return yo5VarB3;
            }
        } catch (Throwable th2) {
            ro5Var.p("#0301");
            this.q.append("get parames error:" + th2.getMessage() + "#0301");
            dq5.p(null, TXLiveConstants.PLAY_EVT_GET_FLVSESSIONKEY);
            yo5 yo5VarB4 = b(3, this.q.toString());
            yo5VarB4.J(this.x.toString());
            return yo5VarB4;
        }
    }

    public final void r() {
        this.p = rp5.b(this.a);
        E();
        if (this.b == null) {
            this.b = (ConnectivityManager) gq5.h(this.a, "connectivity");
        }
        if (this.m == null) {
            this.m = new up5();
        }
    }

    public final void s(Context context) {
        try {
            if (context.checkCallingOrSelfPermission(fr5.t("EYW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX1NFQ1VSRV9TRVRUSU5HUw==")) == 0) {
                this.n = true;
            }
        } catch (Throwable unused) {
        }
    }

    public final void t(ro5 ro5Var) {
        try {
            if (this.y) {
                return;
            }
            N();
            if (this.v) {
                I();
            }
            kp5 kp5Var = this.c;
            if (kp5Var != null) {
                kp5Var.l(this.v);
                this.g = this.c.q();
            }
            dp5 dp5Var = this.d;
            if (dp5Var != null) {
                dp5Var.n(true, M());
            }
            String strV = v(ro5Var);
            this.w = strV;
            if (!TextUtils.isEmpty(strV)) {
                this.x = g(this.x);
            }
        } catch (Throwable th) {
            xp5.h(th, "Aps", "initFirstLocateParam");
        }
        this.y = true;
    }

    public final void u(yo5 yo5Var) {
        if (gq5.r(yo5Var)) {
            this.e.m(this.w, this.x, yo5Var, this.a, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024f A[PHI: r1
  0x024f: PHI (r1v9 java.lang.StringBuilder) = (r1v8 java.lang.StringBuilder), (r1v10 java.lang.StringBuilder) binds: [B:106:0x0288, B:99:0x024c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01c5  */
    public final String v(ro5 ro5Var) {
        StringBuilder sb;
        String str;
        StringBuilder sb2;
        String str2;
        StringBuilder sb3;
        StringBuilder sb4;
        String str3;
        dp5 dp5Var = this.d;
        String strConcat = "";
        if (dp5Var != null && this.c != null) {
            int iG = dp5Var.G();
            cp5 cp5VarB = this.d.B();
            cp5 cp5VarC = this.d.C();
            ArrayList arrayList = this.g;
            boolean z = arrayList == null || arrayList.isEmpty();
            if (cp5VarB == null && cp5VarC == null && z) {
                if (this.b == null) {
                    this.b = (ConnectivityManager) gq5.h(this.a, "connectivity");
                }
                int iK = gq5.K();
                Context context = this.a;
                if (iK >= 31) {
                    if (gq5.n(context) && !this.c.y()) {
                        this.A = 18;
                        this.q.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1802");
                        dq5.p(null, 2132);
                        ro5Var.p("#1802");
                        return "";
                    }
                } else if (gq5.n(context) && !this.c.x()) {
                    this.A = 18;
                    this.q.append("飞行模式下关闭了WIFI开关，请关闭飞行模式或者打开WIFI开关#1801");
                    dq5.p(null, 2132);
                    ro5Var.p("#1801");
                    return "";
                }
                if (gq5.K() >= 28) {
                    LocationManager locationManager = this.K;
                    if (locationManager == null) {
                        locationManager = (LocationManager) this.a.getApplicationContext().getSystemService("location");
                        this.K = locationManager;
                    }
                    if (!((Boolean) bq5.c(locationManager, "isLocationEnabled", new Object[0])).booleanValue()) {
                        this.A = 12;
                        this.q.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                        ro5Var.p("#1206");
                        dq5.p(null, 2121);
                        return "";
                    }
                }
                if (!gq5.U(this.a)) {
                    this.A = 12;
                    this.q.append("定位权限被禁用,请授予应用定位权限#1201");
                    ro5Var.p("#1201");
                    dq5.p(null, 2121);
                    return "";
                }
                if (gq5.K() >= 24 && gq5.K() < 28 && Settings$Secure.getInt(this.a.getContentResolver(), "location_mode", 0) == 0) {
                    this.A = 12;
                    ro5Var.p("#1206");
                    this.q.append("定位服务没有开启，请在设置中打开定位服务开关#1206");
                    dq5.p(null, 2121);
                    return "";
                }
                String strJ = this.d.J();
                String strO = this.c.o();
                if (this.c.i(this.b) && strO != null) {
                    this.A = 12;
                    ro5Var.p("#1202");
                    this.q.append("获取基站与获取WIFI的权限都被禁用，请在安全软件中打开应用的定位权限#1202");
                    dq5.p(null, 2121);
                    return "";
                }
                if (strJ != null) {
                    this.A = 12;
                    if (this.c.x()) {
                        ro5Var.p("#1205");
                        sb4 = this.q;
                        str3 = "获取的WIFI列表为空，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限#1205";
                    } else {
                        ro5Var.p("#1204");
                        sb4 = this.q;
                        str3 = "WIFI开关关闭，并且获取基站权限被禁用，请在安全软件中打开应用的定位权限或者打开WIFI开关#1204";
                    }
                    sb4.append(str3);
                    dq5.p(null, 2121);
                    return "";
                }
                if (!this.c.x() && !this.d.M()) {
                    this.A = 19;
                    ro5Var.p("#1901");
                    this.q.append("没有检查到SIM卡，并且WIFI开关关闭，请打开WIFI开关或者插入SIM卡#1901");
                    dq5.p(null, 2133);
                    return "";
                }
                if (this.c.x()) {
                    str2 = "#1302";
                    ro5Var.p("#1302");
                    WifiInfo wifiInfoM = this.c.m();
                    StringBuilder sb5 = this.q;
                    if (wifiInfoM != null) {
                        sb5.append("获取到的基站和WIFI信息均为空，请检查是否授予APP定位权限");
                        if (!gq5.W(this.a)) {
                            this.q.append("或后台运行没有后台定位权限");
                        }
                    } else {
                        sb5.append("获取到的基站和WIFI信息均为空，请移动到有WIFI的区域，若确定当前区域有WIFI，请检查是否授予APP定位权限");
                        if (!gq5.W(this.a)) {
                            this.q.append("或后台运行没有后台定位权限");
                        }
                    }
                    sb3 = this.q;
                } else {
                    ro5Var.p("#1301");
                    sb3 = this.q;
                    str2 = "获取到的基站为空，并且关闭了WIFI开关，请您打开WIFI开关再发起定位#1301";
                }
                sb3.append(str2);
                this.A = 13;
                dq5.p(null, 2131);
                return "";
            }
            boolean zJ = kp5.j(this.c.z());
            String str4 = "cgiwifi";
            if (iG == 0) {
                boolean z2 = !this.g.isEmpty() || zJ;
                boolean z3 = cp5VarC != null;
                if (!z3) {
                    if (zJ && this.g.isEmpty()) {
                        this.A = 2;
                        ro5Var.p("#0201");
                        this.q.append("当前基站为伪基站，并且WIFI权限被禁用，请在安全软件中打开应用的定位权限#0201");
                        dq5.p(null, 2021);
                        return "";
                    }
                    if (this.g.size() == 1) {
                        this.A = 2;
                        if (!zJ) {
                            ro5Var.p("#0202");
                            this.q.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                            dq5.p(null, 2022);
                            return "";
                        }
                        if (((ho5) this.g.get(0)).h) {
                            ro5Var.p("#0202");
                            this.q.append("当前基站为伪基站，并且搜到的WIFI数量不足，请移动到WIFI比较丰富的区域#0202");
                            dq5.p(null, 2021);
                            return "";
                        }
                    }
                }
                String str5 = String.format(Locale.US, "#%s#", "network");
                if (z3) {
                    sb2 = new StringBuilder();
                    sb2.append(cp5VarC.b());
                    if (this.g.isEmpty() && !zJ) {
                        str4 = "cgi";
                    }
                    sb2.append("network#");
                    sb2.append(str4);
                    strConcat = sb2.toString();
                } else if (z2) {
                    strConcat = str5.concat("wifi");
                } else {
                    this.A = 2;
                    if (this.c.x()) {
                        ro5Var.p("#0204");
                        sb = this.q;
                        str = "当前基站为伪基站,并且没有搜索到WIFI，请移动到WIFI比较丰富的区域#0204";
                    } else {
                        ro5Var.p("#0203");
                        sb = this.q;
                        str = "当前基站为伪基站,并且关闭了WIFI开关，请在设置中打开WIFI开关#0203";
                    }
                    sb.append(str);
                    dq5.p(null, 2022);
                }
            } else if (iG != 1) {
                if (iG != 2) {
                    this.A = 11;
                    dq5.p(null, TXLiteAVCode.WARNING_VIDEO_DRIVER_VERSION_TOO_LOW);
                    ro5Var.p("#1101");
                    this.q.append("get cgi failure#1101");
                } else if (cp5VarB != null) {
                    sb2 = new StringBuilder();
                    sb2.append(cp5VarB.a);
                    sb2.append("#");
                    sb2.append(cp5VarB.b);
                    sb2.append("#");
                    sb2.append(cp5VarB.h);
                    sb2.append("#");
                    sb2.append(cp5VarB.i);
                    sb2.append("#");
                    sb2.append(cp5VarB.j);
                    sb2.append("#network#");
                    if (this.g.isEmpty() && !zJ) {
                        str4 = "cgi";
                    }
                    sb2.append(str4);
                    strConcat = sb2.toString();
                }
            } else if (cp5VarB != null) {
                sb2 = new StringBuilder();
                sb2.append(cp5VarB.a);
                sb2.append("#");
                sb2.append(cp5VarB.b);
                sb2.append("#");
                sb2.append(cp5VarB.c);
                sb2.append("#");
                sb2.append(cp5VarB.d);
                sb2.append("#network#");
                if (this.g.isEmpty() && !zJ) {
                    str4 = "cgi";
                }
                sb2.append(str4);
                strConcat = sb2.toString();
            }
            if (!TextUtils.isEmpty(strConcat)) {
                if (!strConcat.startsWith("#")) {
                    strConcat = "#".concat(strConcat);
                }
                return gq5.T() + strConcat;
            }
        }
        return strConcat;
    }

    public final void w() {
        if (this.i.isLBSLocationEnable()) {
            if (this.C == null) {
                this.C = new ap5(this.a);
            }
            I();
            kp5 kp5Var = this.c;
            if (kp5Var != null) {
                kp5Var.l(false);
                this.g = this.c.q();
            }
            dp5 dp5Var = this.d;
            if (dp5Var != null) {
                dp5Var.n(false, M());
            }
            this.e.g(this.a);
            s(this.a);
            this.z = true;
        }
    }

    public final void y() {
        if (this.q.length() > 0) {
            StringBuilder sb = this.q;
            sb.delete(0, sb.length());
        }
    }

    public final void z(yo5 yo5Var) {
        if (yo5Var != null) {
            this.j = yo5Var;
        }
    }
}

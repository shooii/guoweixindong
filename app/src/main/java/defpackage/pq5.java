package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pq5 {
    public static np5 g;
    public static ek5 h;
    public static long i;
    public Context a;
    public String b = null;
    public np5 c = null;
    public np5 d = null;
    public long e = 0;
    public boolean f = false;

    public pq5(Context context) {
        this.a = context.getApplicationContext();
    }

    public final AMapLocation a(AMapLocation aMapLocation, String str, long j) {
        boolean zT;
        if (aMapLocation == null) {
            return aMapLocation;
        }
        if (aMapLocation.getErrorCode() != 0 && aMapLocation.getLocationType() != 1 && aMapLocation.getErrorCode() != 7) {
            try {
                g();
                np5 np5Var = g;
                if (np5Var != null && np5Var.a() != null) {
                    if (TextUtils.isEmpty(str)) {
                        long jB = gq5.B() - g.h();
                        zT = jB >= 0 && jB <= j;
                        aMapLocation.setTrustedLevel(3);
                    } else {
                        zT = gq5.t(g.e(), str);
                        aMapLocation.setTrustedLevel(2);
                    }
                    if (zT) {
                        AMapLocation aMapLocationA = g.a();
                        try {
                            vp5.a(aMapLocationA);
                            aMapLocationA.setLocationType(9);
                            aMapLocationA.setFixLastLocation(true);
                            aMapLocationA.setLocationDetail(aMapLocation.getLocationDetail());
                            return aMapLocationA;
                        } catch (Throwable th) {
                            aMapLocation = aMapLocationA;
                            th = th;
                            xp5.h(th, "LastLocationManager", "fixLastLocation");
                            return aMapLocation;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
        return aMapLocation;
    }

    public final void b() {
        if (this.f) {
            return;
        }
        try {
            if (this.b == null) {
                this.b = lp5.b("MD5", wq5.N());
            }
            if (h == null) {
                ek5.a(op5.class);
                h = new ek5(this.a, null);
            }
        } catch (Throwable th) {
            xp5.h(th, "LastLocationManager", "<init>:DBOperation");
        }
        this.f = true;
    }

    public final boolean c(AMapLocation aMapLocation, String str) {
        if (this.a != null && aMapLocation != null && gq5.q(aMapLocation) && aMapLocation.getLocationType() != 2 && !aMapLocation.isMock() && !aMapLocation.isFixLastLocation()) {
            np5 np5Var = new np5();
            np5Var.c(aMapLocation);
            if (aMapLocation.getLocationType() == 1) {
                np5Var.d(null);
            } else {
                np5Var.d(str);
            }
            try {
                g = np5Var;
                i = gq5.B();
                this.c = np5Var;
                np5 np5Var2 = this.d;
                if ((np5Var2 == null || gq5.c(np5Var2.a(), np5Var.a()) > 500.0f) && gq5.B() - this.e > 30000) {
                    return true;
                }
            } catch (Throwable th) {
                xp5.h(th, "LastLocationManager", "setLastFix");
            }
        }
        return false;
    }

    public final AMapLocation d() {
        g();
        np5 np5Var = g;
        if (np5Var != null && gq5.q(np5Var.a())) {
            return g.a();
        }
        return null;
    }

    public final void e() {
        try {
            f();
            this.e = 0L;
            this.f = false;
            this.c = null;
            this.d = null;
        } catch (Throwable th) {
            xp5.h(th, "LastLocationManager", "destroy");
        }
    }

    public final void f() {
        np5 np5Var;
        String strF;
        try {
            b();
            np5 np5Var2 = this.c;
            if (np5Var2 != null && gq5.q(np5Var2.a()) && h != null && (np5Var = this.c) != this.d && np5Var.h() == 0) {
                String str = this.c.a().toStr();
                String strE = this.c.e();
                this.d = this.c;
                String str2 = null;
                if (TextUtils.isEmpty(str)) {
                    strF = null;
                } else {
                    String strF2 = xq5.f(lp5.e(str.getBytes("UTF-8"), this.b));
                    strF = TextUtils.isEmpty(strE) ? null : xq5.f(lp5.e(strE.getBytes("UTF-8"), this.b));
                    str2 = strF2;
                }
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                np5 np5Var3 = new np5();
                np5Var3.f(str2);
                np5Var3.b(gq5.B());
                np5Var3.d(strF);
                h.c(np5Var3, "_id=1");
                this.e = gq5.B();
                np5 np5Var4 = g;
                if (np5Var4 != null) {
                    np5Var4.b(gq5.B());
                }
            }
        } catch (Throwable th) {
            xp5.h(th, "LastLocationManager", "saveLastFix");
        }
    }

    public final void g() {
        if (g == null || gq5.B() - i > 180000) {
            np5 np5VarH = h();
            i = gq5.B();
            if (np5VarH == null || !gq5.q(np5VarH.a())) {
                return;
            }
            g = np5VarH;
        }
    }

    public final np5 h() {
        np5 np5Var;
        byte[] bArrH;
        byte[] bArrH2;
        np5 np5Var2 = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        String str2 = null;
        if (this.a == null) {
            return null;
        }
        b();
        try {
            ek5 ek5Var = h;
            if (ek5Var == null) {
                return null;
            }
            List listB = ek5Var.b("_id=1", np5.class);
            if (listB == null || listB.size() <= 0) {
                np5Var = null;
            } else {
                np5Var = (np5) listB.get(0);
                try {
                    byte[] bArrG = xq5.g(np5Var.g());
                    String str3 = (bArrG == null || bArrG.length <= 0 || (bArrH2 = lp5.h(bArrG, this.b)) == null || bArrH2.length <= 0) ? null : new String(bArrH2, "UTF-8");
                    byte[] bArrG2 = xq5.g(np5Var.e());
                    if (bArrG2 != null && bArrG2.length > 0 && (bArrH = lp5.h(bArrG2, this.b)) != null && bArrH.length > 0) {
                        str = new String(bArrH, "UTF-8");
                    }
                    np5Var.d(str);
                    str2 = str3;
                } catch (Throwable th) {
                    th = th;
                    np5Var2 = np5Var;
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                AMapLocation aMapLocation = new AMapLocation("");
                xp5.f(aMapLocation, new JSONObject(str2));
                if (gq5.G(aMapLocation)) {
                    np5Var.c(aMapLocation);
                }
            }
            return np5Var;
        } catch (Throwable th2) {
            th = th2;
        }
        xp5.h(th, "LastLocationManager", "readLastFix");
        return np5Var2;
    }
}

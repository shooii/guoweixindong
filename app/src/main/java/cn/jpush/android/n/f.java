package cn.jpush.android.n;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.Handler;
import cn.jpush.android.ad.p;
import cn.jpush.android.api.JPushInterface$ErrorCode;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.g;
import cn.jpush.android.local.JPushConstants;
import com.umeng.commonsdk.deeplink.DeepLinkPresetEvent;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f {
    private final LocationManager a;
    private Context b;
    private Handler c;
    private volatile f$a e;
    private volatile f$b f;
    private HashMap<String, JSONObject> d = new HashMap<>();
    private boolean g = false;

    public f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.a = (LocationManager) applicationContext.getSystemService("location");
        c();
        i();
        j();
    }

    private void b(long j) {
        StringBuilder sb = new StringBuilder("compile loc after ");
        long j2 = j * 1000;
        sb.append(j2);
        sb.append("ms");
        Logger.dd("GeofencePullHelper", sb.toString());
        Handler handler = this.c;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(1002)) {
            this.c.removeMessages(1002);
        }
        this.c.sendEmptyMessageDelayed(1002, j2);
    }

    private void c() {
        try {
            f$1 f_1 = new f$1(this, "jg_gph_thread");
            f_1.start();
            this.c = new f$2(this, f_1.getLooper());
        } catch (Throwable th) {
            Logger.ww("GeofencePullHelper", "init geofence pull handler failed:" + th);
        }
    }

    private void d() {
        Logger.dd("GeofencePullHelper", "start schedule geofence pull");
        a((h() || g()) ? 0L : this.f.b);
        b(this.f.c);
    }

    private void e() {
        Logger.dd("GeofencePullHelper", "stop schedule geofence pull");
        Handler handler = this.c;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(1000)) {
            this.c.removeMessages(1000);
        }
        if (this.c.hasMessages(1001)) {
            this.c.removeMessages(1001);
        }
        if (this.c.hasMessages(1002)) {
            this.c.removeMessages(1002);
        }
    }

    private void f() {
        Logger.dd("GeofencePullHelper", "try pull...");
        Location locationA = c.a(this.b, this.a, false);
        if (locationA == null) {
            Logger.dd("GeofencePullHelper", "stop pull,get loction failed");
        } else {
            a(locationA.getLatitude(), locationA.getLongitude());
        }
    }

    private boolean g() {
        Location locationA = c.a(this.b, this.a, false);
        if (locationA != null) {
            double dA = p.a(locationA.getLongitude(), locationA.getLatitude(), this.e.c, this.e.b);
            Logger.d("GeofencePullHelper", "check current distance to last pull distance:" + dA + ",lbsKilo:" + (this.f.d * 1000));
            if (dA > this.f.d * 1000) {
                return true;
            }
        }
        Logger.dd("GeofencePullHelper", "loc limit");
        return false;
    }

    private boolean h() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        long j = this.e.a;
        Logger.dd("GeofencePullHelper", "lastPullTime:" + j + ",currentTime:" + jCurrentTimeMillis + ",minInterval:" + this.f.a);
        if (jCurrentTimeMillis - j >= this.f.a) {
            return true;
        }
        Logger.dd("GeofencePullHelper", "time limit");
        return false;
    }

    private void i() {
        this.e = new f$a(this);
        this.e.a(this.b);
    }

    private void j() {
        this.f = new f$b(this);
        this.f.a(this.b);
        this.g = cn.jpush.android.cache.a.k(this.b);
    }

    public void a(long j, int i, d dVar) {
        JSONObject jSONObjectRemove = this.d.remove(j + "");
        if (i == JPushInterface$ErrorCode.TIMEOUT) {
            Logger.dd("GeofencePullHelper", "pull geo is timeout,requestid:" + j);
            return;
        }
        if (jSONObjectRemove == null) {
            Logger.dd("GeofencePullHelper", "can not find request from requestid:" + j);
            return;
        }
        JSONObject jSONObjectA = dVar.a();
        if (jSONObjectA == null) {
            Logger.dd("GeofencePullHelper", "onPullResponse empty pull response");
            return;
        }
        this.f.a(this.b, jSONObjectA);
        JSONArray jSONArrayB = dVar.b();
        if (jSONArrayB == null) {
            jSONArrayB = new JSONArray();
        }
        Logger.dd("GeofencePullHelper", "onPullResponse:" + jSONArrayB);
        if (jSONArrayB.length() == 0) {
            this.g = false;
            cn.jpush.android.cache.a.g(this.b, false);
            e();
        }
        this.e.a(this.b, jSONObjectRemove);
        e.a().a(jSONArrayB);
        a.a(this.b, jSONArrayB.toString());
    }

    public static /* synthetic */ f$a d(f fVar) {
        return fVar.e;
    }

    public static /* synthetic */ boolean c(f fVar) {
        return fVar.g();
    }

    public void b() {
        Logger.d("GeofencePullHelper", "onTcpDisconnected");
        e();
    }

    public static /* synthetic */ void b(f fVar) {
        fVar.f();
    }

    public static /* synthetic */ void b(f fVar, long j) {
        fVar.b(j);
    }

    public static /* synthetic */ Context e(f fVar) {
        return fVar.b;
    }

    public void a() {
        Logger.d("GeofencePullHelper", "onLogin");
        if (this.g) {
            d();
        } else {
            Logger.dd("GeofencePullHelper", "do not support pull");
        }
    }

    private void a(double d, double d2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("lat", d);
            jSONObject.put("lng", d2);
            jSONObject.put(DeepLinkPresetEvent.UMEventParamTime, System.currentTimeMillis() / 1000);
            long jA = g.a();
            Logger.dd("GeofencePullHelper", "will send report geo request:" + jSONObject + ",requestid:" + jA);
            this.d.put(jA + "", jSONObject);
            JCoreHelper.sendRequest(this.b, JPushConstants.SDK_TYPE, 37, 1, jA, 0L, cn.jpush.android.z.b.c(jSONObject.toString()));
        } catch (Throwable th) {
            Logger.dd("GeofencePullHelper", "send report geo request failed:" + th.getMessage());
        }
    }

    private void a(long j) {
        StringBuilder sb = new StringBuilder("pull geofence after ");
        long j2 = j * 1000;
        sb.append(j2);
        sb.append("ms");
        Logger.dd("GeofencePullHelper", sb.toString());
        Handler handler = this.c;
        if (handler == null) {
            return;
        }
        if (handler.hasMessages(1000)) {
            this.c.removeMessages(1000);
        }
        this.c.sendEmptyMessageDelayed(1000, j2);
    }

    public static /* synthetic */ f$b a(f fVar) {
        return fVar.f;
    }

    public void a(b bVar) {
        if (bVar == null) {
            return;
        }
        int iA = bVar.a();
        Logger.d("GeofencePullHelper", "control pull geo type:" + iA);
        if (this.g ^ (iA == 1)) {
            boolean z = iA == 1;
            this.g = z;
            cn.jpush.android.cache.a.g(this.b, z);
            if (this.g) {
                d();
            } else {
                e();
            }
        }
    }

    public static /* synthetic */ void a(f fVar, long j) {
        fVar.a(j);
    }
}

package cn.jiguang.ad;

import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import cn.jiguang.av.n;
import cn.jiguang.internal.JConstants;
import com.amap.api.services.core.AMapException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g {
    public static int a = 290;
    public static int b = 30;
    private volatile AtomicReference<cn.jiguang.ab.h> h;
    private int i;
    private int j;
    private boolean k;
    private int l;
    private int m;
    private long n;
    private boolean o;
    private boolean p;
    private Context q;
    private boolean r;
    private final AtomicBoolean s;
    private cn.jiguang.ah.a t;
    private boolean u;
    private int v;
    private int w;
    public static long d = 10000;
    private static AtomicReference<Long> f = new AtomicReference<>(Long.valueOf(d));
    public static int c = 2;
    private static AtomicReference<Integer> g = new AtomicReference<>(Integer.valueOf(c));
    public static boolean e = false;

    private g() {
        this.h = new AtomicReference<>();
        this.k = false;
        this.l = 0;
        this.m = 0;
        this.r = false;
        this.s = new AtomicBoolean(false);
        this.t = new g$1(this);
        this.u = false;
        this.v = 0;
        this.w = 0;
        this.p = true;
        this.q = cn.jiguang.av.c.a();
    }

    private void c(Context context) {
        cn.jiguang.w.f.c("JCoreTCPManager", "handleUnRegister...");
        if (!((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.ab())).booleanValue()) {
            cn.jiguang.w.f.d("JCoreTCPManager", "tcp already stoped");
        } else if (!b.a().a(0)) {
            cn.jiguang.w.f.c("JCoreTCPManager", "Action: handleUnRegister - can't stop tcp");
        } else {
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.ab().a(Boolean.FALSE)});
            l();
        }
    }

    private void d(Context context) {
        cn.jiguang.w.f.c("JCoreTCPManager", "handleResume...");
        cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aq().a(Boolean.FALSE)});
        a(false);
        if (this.o) {
            cn.jiguang.w.f.c("JCoreTCPManager", "[handleResume] is loggedin");
        } else {
            n();
        }
    }

    private void j() {
        boolean z;
        cn.jiguang.w.f.d("JCoreTCPManager", "Action - onLoggedIn");
        cn.jiguang.al.e.a(this.q);
        if (cn.jiguang.ah.b.a().a(2002)) {
            cn.jiguang.ah.b.a().b(2002);
            z = true;
        } else {
            z = false;
        }
        if (!this.o) {
            this.o = true;
            cn.jiguang.w.f.c("JCoreTCPManager", "isHasDelayDisconnectEvent = " + z);
            if (!z) {
                b.a().a(this.q, 1, 0, "success");
            }
        }
        b();
        this.l = 0;
        this.m = 0;
        cn.jiguang.a.a.b(this.q);
        cn.jiguang.w.f.c("JCoreTCPManager", "Force to send 12s heartbeat after login");
        cn.jiguang.a.a.a(this.q, true, 5000L);
        cn.jiguang.i.a.a(this.q, "on_logged", null);
        Bundle bundle = new Bundle();
        bundle.putBoolean("login", true);
        cn.jiguang.i.a.a(this.q, "periodtask", bundle);
        if (k()) {
            cn.jiguang.ah.b.a().b(2000, 2000L, this.t);
            i.a().a(this.q);
            f.a().a(this.q, true);
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("state", true);
            cn.jiguang.v.g.a().a("isTcpLoggedIn", bundle2);
        }
    }

    private boolean k() {
        if (cn.jiguang.v.c.a().a(this.q) || j.a().b(this.q)) {
            return true;
        }
        cn.jiguang.w.f.c("JCoreTCPManager", "not keep tcp");
        this.p = false;
        l();
        return false;
    }

    private synchronized void l() {
        try {
            cn.jiguang.ab.h hVarC = c();
            if (hVarC != null) {
                hVarC.c();
                this.h.set(null);
            } else {
                cn.jiguang.w.f.c("JCoreTCPManager", "tcp has stopeed");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private int m() {
        int iC;
        String str;
        cn.jiguang.w.f.d("JCoreTCPManager", "Action - retryConnect - disconnectedTimes:" + this.l);
        if (!n.a()) {
            str = "[retryConnect] network is not connect";
        } else {
            if (this.j <= 0) {
                cn.jiguang.w.f.c("JCoreTCPManager", "[retryConnect] mDisconnectedTimes:" + this.l);
                if (this.l == 0) {
                    return n();
                }
                try {
                    iC = cn.jiguang.av.a.c(this.q.getApplicationContext());
                } catch (Throwable unused) {
                    iC = -1;
                }
                int iPow = (int) (Math.pow(2.0d, this.l) * 3.0d * 1000.0d);
                int iF = f();
                int i = (iF * 1000) / 2;
                if (iPow > i) {
                    iPow = i;
                }
                cn.jiguang.w.f.c("JCoreTCPManager", "[retryConnect] mDisconnectedTimes:" + this.l + ",chargedLever:" + iC + ",heartbeatInterval:" + iF + ",delayTime:" + iPow);
                if (cn.jiguang.ab.c.f(this.q.getApplicationContext()) && this.k) {
                    cn.jiguang.w.f.c("JCoreTCPManager", "tcp ssl retry connect times use up, use no ssl retry again.");
                    cn.jiguang.ab.c.a(false);
                    this.l = 0;
                }
                int i2 = this.l;
                if (iC != 1 ? i2 >= 5 : i2 >= 30) {
                    return 0;
                }
                if (cn.jiguang.ah.b.a().a(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS)) {
                    cn.jiguang.w.f.c("JCoreTCPManager", "Already has MSG_RESTART_CONN");
                    return 2;
                }
                cn.jiguang.w.f.c("JCoreTCPManager", "send MSG_RESTART_CONN");
                cn.jiguang.ah.b.a().b(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS, iPow, this.t);
                return 2;
            }
            str = "[retryConnect] registerErrCode >0,registerErrCode:" + this.j;
        }
        cn.jiguang.w.f.c("JCoreTCPManager", str);
        return 0;
    }

    private synchronized int n() {
        cn.jiguang.w.f.d("JCoreTCPManager", "Action - restartNetworkingClient, pid:" + Process.myPid());
        if (!this.p) {
            cn.jiguang.w.f.h("JCoreTCPManager", "need not keep tcp,next start app will re login");
            return 0;
        }
        if (!n.a()) {
            cn.jiguang.w.f.h("JCoreTCPManager", "No network connection. Give up to start connection thread.");
            return 0;
        }
        if (((Boolean) cn.jiguang.e.b.a(this.q, cn.jiguang.e.a.aq())).booleanValue()) {
            cn.jiguang.w.f.e("JCoreTCPManager", "[restartNetworkingClient] tcp has close by active");
            return 0;
        }
        if (!cn.jiguang.al.c.a().b(this.q)) {
            cn.jiguang.w.f.e("JCoreTCPManager", "[restartNetworkingClient] sdk limit");
            return 0;
        }
        if (!((Boolean) cn.jiguang.e.b.a(this.q, cn.jiguang.e.a.ab())).booleanValue()) {
            cn.jiguang.w.f.e("JCoreTCPManager", "[restartNetworkingClient] tcp has close by ups.unregister");
            return 0;
        }
        int i = this.j;
        if (i != 1005 && i != 1006 && i != 1008 && i != 1009) {
            if (this.i == 102) {
                cn.jiguang.w.f.k("JCoreTCPManager", "login failed:102,give up start connection thread.reset from next app start");
                return 0;
            }
            if (!o()) {
                cn.jiguang.w.f.d("JCoreTCPManager", "NetworkingClient is running");
                return 1;
            }
            cn.jiguang.ab.h hVar = this.h.get();
            if (hVar != null && hVar.d()) {
                cn.jiguang.w.f.d("JCoreTCPManager", "socket is  connecting");
                return 1;
            }
            if (hVar != null) {
                try {
                    hVar.c();
                    this.h.set(null);
                } catch (Throwable th) {
                    cn.jiguang.w.f.c("JCoreTCPManager", "start throwable =" + th);
                    return 4;
                }
            }
            cn.jiguang.w.f.c("JCoreTCPManager", "start to new NetworkingClient");
            cn.jiguang.ab.h hVar2 = new cn.jiguang.ab.h(this.q.getApplicationContext());
            cn.jiguang.w.f.c("JCoreTCPManager", "start to connect =" + hVar2);
            hVar2.b();
            this.h.set(hVar2);
            cn.jiguang.ah.b.a().b(2001, 90000L, this.t);
            return 3;
        }
        cn.jiguang.w.f.c("JCoreTCPManager", "[restartNetworkingClient] registerErrCode >0,registerErrCode:" + this.j);
        b.a().a(this.q, 2002, this.j, "");
        return 0;
    }

    private boolean o() {
        cn.jiguang.ab.h hVar = this.h.get();
        return hVar == null || hVar.e() == null || !hVar.e().b();
    }

    private boolean p() {
        int i = this.v;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.n;
        if (i > 0) {
            return jCurrentTimeMillis < ((long) (this.v + (-4))) * 1000;
        }
        return jCurrentTimeMillis < 18000;
    }

    private void q() {
        boolean z = this.s.get();
        cn.jiguang.w.f.c("JCoreTCPManager", "check isBeating status=" + z);
        if (z) {
            this.s.set(false);
            this.m++;
            cn.jiguang.w.f.d("JCoreTCPManager", "Action - onHeartbeatTimeout - timeoutTimes:" + this.m);
            cn.jiguang.w.f.b("JCoreTCPManager", "============================================================");
            if (c() != null && !this.o) {
                cn.jiguang.w.f.d("JCoreTCPManager", "Is connecting now. Give up to retry.");
                return;
            }
            if (!this.o || this.m > 1) {
                l();
                m();
            } else {
                cn.jiguang.w.f.d("JCoreTCPManager", "Already logged in. Give up to retry.");
                cn.jiguang.ah.b.a().b(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT, 5000L, this.t);
            }
        }
    }

    private void r() {
        this.s.set(true);
        cn.jiguang.ah.b.a().b(1022);
        long jC = cn.jiguang.ab.c.c(this.q);
        long jF = cn.jiguang.d.a.f(this.q);
        int i = cn.jiguang.z.b.a;
        boolean z = e;
        cn.jiguang.w.f.e("JCoreTCPManager", "heartbeat initPushSdk:" + (z ? 1 : 0));
        cn.jiguang.w.f.c("JCoreTCPManager", "heartbeat - juid:" + jF + ", flag:1 ,userType:" + i + " ,initPushSdk:" + (z ? 1 : 0));
        byte[] bArrA = cn.jiguang.af.b.a(this.q, cn.jiguang.af.b.a(jC, JConstants.tcpSessionId, jF, (short) 1, i, JConstants.DEFAULT_HEARTBEAT_INTERVAL, z ? 1 : 0));
        if (bArrA != null) {
            c().e().a(bArrA);
        } else {
            cn.jiguang.w.f.j("JCoreTCPManager", "send hb failed:sendData is null");
        }
        cn.jiguang.ah.b.a().b(1022, 10000L, this.t);
    }

    private void s() {
        cn.jiguang.w.f.d("JCoreTCPManager", "Action - onHeartbeatSucceed");
        b.a().a(this.q, 19, 0, "ack success");
    }

    public void a(Bundle bundle) {
        long j;
        if (((Boolean) cn.jiguang.e.b.a(this.q, cn.jiguang.e.a.aq())).booleanValue()) {
            cn.jiguang.w.f.d("JCoreTCPManager", "[rtc] tcp has close by active");
            return;
        }
        boolean z = true;
        if (bundle != null) {
            z = bundle.getBoolean("force", true);
            j = bundle.getLong("delay_time", 0L);
            if (bundle.containsKey("heartbeat_time_out") || bundle.containsKey("heartbeat_time_out_count")) {
                f.set(Long.valueOf(bundle.getLong("heartbeat_time_out", d)));
                g.set(Integer.valueOf(bundle.getInt("heartbeat_time_out_count", c)));
                cn.jiguang.w.f.d("JCoreTCPManager", " update heartbeatTimeOutCount=" + g.get());
                cn.jiguang.w.f.d("JCoreTCPManager", " update mHeartbeatTimeOut=" + f.get());
            }
        } else {
            j = 0;
        }
        cn.jiguang.w.f.d("JCoreTCPManager", " current use heartbeatTimeOutCount=" + g.get());
        cn.jiguang.w.f.d("JCoreTCPManager", " current use  mHeartbeatTimeOut=" + f.get());
        if (o()) {
            cn.jiguang.w.f.d("JCoreTCPManager", "[rtc] rtc restartNetworkingClient");
            n();
            return;
        }
        if (j <= 0) {
            c(bundle);
        } else {
            if (z) {
                cn.jiguang.ah.b.a().b(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
                cn.jiguang.ah.b.a().b(1004);
            }
            cn.jiguang.ah.b.a().b(z ? 1004 : 1005, j, this.t);
        }
        cn.jiguang.w.f.f("JCoreTCPManager", "send rtc force=" + z + " delay=" + j);
    }

    public void b(Bundle bundle) {
        if (((Boolean) cn.jiguang.e.b.a(this.q, cn.jiguang.e.a.aq())).booleanValue()) {
            cn.jiguang.w.f.i("JCoreTCPManager", "[netWorkChanged] tcp has close by active");
            return;
        }
        cn.jiguang.ah.b.a().b(AMapException.CODE_AMAP_INVALID_USER_IP);
        cn.jiguang.ah.b.a().b(AMapException.CODE_AMAP_INVALID_USER_DOMAIN);
        if (!bundle.getBoolean("connected", false)) {
            cn.jiguang.w.f.c("JCoreTCPManager", "Handle disconnected state.");
            cn.jiguang.ah.b.a().b(AMapException.CODE_AMAP_INVALID_USER_DOMAIN, 3000L, this.t);
            return;
        }
        cn.jiguang.w.f.c("JCoreTCPManager", "Handle connected state.");
        if (o()) {
            n();
        } else {
            cn.jiguang.ah.b.a().b(AMapException.CODE_AMAP_INVALID_USER_IP, 3000L, this.t);
        }
    }

    public void e() {
        cn.jiguang.w.f.c("JCoreTCPManager", "updateHeartBeatInterval  -- current HeartBeatInterval = " + this.w);
        int i = this.v;
        if (i > 0) {
            int i2 = this.w;
            if (i2 == 0) {
                this.w = i * 2;
                return;
            }
            int i3 = i2 * 2;
            int i4 = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
            if (i3 < i4 / 2) {
                this.w = i2 * 2;
            } else {
                this.w = i4;
            }
        }
    }

    public int f() {
        cn.jiguang.w.f.c("JCoreTCPManager", "getHeartBeatInterval  -- current HeartBeatInterval = " + this.w);
        int i = this.v;
        if (i <= 0) {
            return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
        }
        int i2 = this.w;
        return i2 == 0 ? i : i2;
    }

    public int g() {
        cn.jiguang.w.f.c("JCoreTCPManager", "getNextHbIntervalForLog  -- current HeartBeatInterval = " + this.w);
        int i = this.v;
        if (i <= 0) {
            return JConstants.DEFAULT_HEARTBEAT_INTERVAL;
        }
        int i2 = this.w;
        if (i2 == 0) {
            int i3 = i * 2;
            int i4 = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
            return i3 < i4 / 2 ? i * 2 : i4;
        }
        int i5 = i2 * 2;
        int i6 = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
        return i5 < i6 / 2 ? i2 * 2 : i6;
    }

    public int h() {
        cn.jiguang.w.f.c("JCoreTCPManager", "getAlarmDelay  -- current HeartBeatInterval = " + this.w);
        int i = this.v;
        if (i <= 0) {
            return JConstants.DEFAULT_ALARM_DELAY;
        }
        int i2 = this.w;
        return i2 == 0 ? i + 5 : i2 + 5;
    }

    public void i() {
        this.w = 0;
        f.a().b();
    }

    public static /* synthetic */ void i(g gVar) {
        gVar.s();
    }

    public static /* synthetic */ void f(g gVar) {
        gVar.j();
    }

    public static /* synthetic */ void h(g gVar) {
        gVar.q();
    }

    public static /* synthetic */ int d(g gVar) {
        return gVar.n();
    }

    public boolean d() {
        return this.o;
    }

    public /* synthetic */ g(g$1 g_1) {
        this();
    }

    public static /* synthetic */ void e(g gVar) {
        gVar.r();
    }

    public static /* synthetic */ void g(g gVar) {
        gVar.l();
    }

    public cn.jiguang.ab.h c() {
        return this.h.get();
    }

    public static /* synthetic */ int c(g gVar, int i) {
        gVar.i = i;
        return i;
    }

    private void c(Bundle bundle) {
        String str;
        if (this.s.get()) {
            str = "isBeating, skip this time";
        } else {
            if ((bundle != null ? bundle.getBoolean("force", false) : false) || !p()) {
                cn.jiguang.w.f.d("JCoreTCPManager", "Send heart beat");
                cn.jiguang.ah.b.a().b(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT);
                if (this.o) {
                    r();
                    return;
                }
                str = "socket is closed or push isn't login";
            } else {
                str = "No need to rtc, Because it have succeed recently";
            }
        }
        cn.jiguang.w.f.c("JCoreTCPManager", str);
    }

    public static /* synthetic */ void c(g gVar, Context context) {
        gVar.c(context);
    }

    public static /* synthetic */ boolean c(g gVar) {
        return gVar.o;
    }

    private synchronized void b(int i) {
        cn.jiguang.ab.h hVarC;
        try {
            cn.jiguang.w.f.c("JCoreTCPManager", "closeTcp instanceId:" + i);
            if (i <= 0 || ((hVarC = c()) != null && hVarC.f() == i)) {
                l();
            } else {
                StringBuilder sb = new StringBuilder("closeTcp instanceId not match, current:");
                sb.append(hVarC != null ? Integer.valueOf(hVarC.f()) : "null");
                cn.jiguang.w.f.c("JCoreTCPManager", sb.toString());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void b(Context context) {
        cn.jiguang.w.f.c("JCoreTCPManager", "handleStop...");
        if (((Boolean) cn.jiguang.e.b.a(context, cn.jiguang.e.a.aq())).booleanValue()) {
            cn.jiguang.w.f.d("JCoreTCPManager", "tcp already stoped");
        } else {
            if (!b.a().a(0)) {
                cn.jiguang.w.f.c("JCoreTCPManager", "Action: handleStopPush - can't stop tcp");
                return;
            }
            cn.jiguang.e.b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aq().a(Boolean.TRUE)});
            a(true);
            l();
        }
    }

    public void b() {
        cn.jiguang.ah.b.a().b(1022);
        this.n = System.currentTimeMillis();
        this.m = 0;
        this.s.set(false);
        cn.jiguang.w.f.f("JCoreTCPManager", "update rtc state");
    }

    public static /* synthetic */ void b(g gVar, int i) {
        gVar.a(i);
    }

    public static /* synthetic */ void b(g gVar, Context context) {
        gVar.b(context);
    }

    public static /* synthetic */ boolean b(g gVar) {
        return gVar.o();
    }

    public static /* synthetic */ boolean j(g gVar) {
        return gVar.k();
    }

    public static /* synthetic */ Context a(g gVar) {
        return gVar.q;
    }

    public static g a() {
        return g$b.a();
    }

    private void a(int i) {
        this.i = i;
        cn.jiguang.al.e.a(this.q, i, "");
        if (i == 1012) {
            cn.jiguang.ab.c.a(this.q);
        }
        l();
        cn.jiguang.f.b.b(false);
        Bundle bundle = new Bundle();
        bundle.putBoolean("state", false);
        cn.jiguang.v.g.a().a("isTcpLoggedIn", bundle);
    }

    private void a(int i, int i2) {
        cn.jiguang.w.f.d("JCoreTCPManager", "Action - onDisconnected, code: " + i2);
        boolean z = this.o;
        if (z) {
            this.o = false;
        }
        if (c() == null && ((Boolean) cn.jiguang.e.b.a(this.q, cn.jiguang.e.a.aq())).booleanValue()) {
            cn.jiguang.w.f.c("JCoreTCPManager", "push already stopped!!!");
            a(z, 0, this.l, i2);
        } else {
            this.m = 0;
            b(i);
            a(z, m(), this.l, i2);
            this.l++;
        }
    }

    public synchronized void a(Context context) {
        if (this.r) {
            return;
        }
        cn.jiguang.w.f.c("JCoreTCPManager", "hb:" + f() + ",google:false,google pure : false,internal:false");
        cn.jiguang.w.f.c("JCoreTCPManager", "init tcp manager...");
        this.q = cn.jiguang.av.c.a(context.getApplicationContext());
        cn.jiguang.ah.b.a().a(this.q);
        f.a().a(context, true);
        a(((Boolean) cn.jiguang.e.b.a(cn.jiguang.av.c.a(), cn.jiguang.e.a.aq())).booleanValue());
        this.r = true;
    }

    public void a(Context context, String str, Bundle bundle) {
        a(context);
        cn.jiguang.z.b.c(new g$a(this, context, str, bundle));
    }

    public static /* synthetic */ int a(g gVar, int i) {
        gVar.j = i;
        return i;
    }

    public static /* synthetic */ void a(g gVar, int i, int i2) {
        gVar.a(i, i2);
    }

    public static /* synthetic */ void a(g gVar, Context context) {
        gVar.d(context);
    }

    public static /* synthetic */ void a(g gVar, Bundle bundle) {
        gVar.c(bundle);
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                boolean zOptBoolean = jSONObject.optBoolean("use_ssp");
                this.u = zOptBoolean;
                if (zOptBoolean) {
                    int iOptInt = jSONObject.optInt("hb_interval");
                    if (iOptInt <= 0) {
                        cn.jiguang.w.f.i("JCoreTCPManager", "hb_interval is less than 0, will use 15s");
                        iOptInt = 15;
                        this.v = 15;
                    } else {
                        if (iOptInt >= JConstants.DEFAULT_HEARTBEAT_INTERVAL / 2) {
                            cn.jiguang.w.f.i("JCoreTCPManager", "hb_interval is more than " + JConstants.DEFAULT_HEARTBEAT_INTERVAL + ", will use " + JConstants.DEFAULT_HEARTBEAT_INTERVAL + "s");
                            iOptInt = JConstants.DEFAULT_HEARTBEAT_INTERVAL;
                        } else {
                            cn.jiguang.w.f.i("JCoreTCPManager", "set ssp heartbeat interval:" + iOptInt);
                        }
                        this.v = iOptInt;
                    }
                    if (iOptInt > 0) {
                        i();
                    }
                }
            } catch (Throwable th) {
                cn.jiguang.w.f.i("JCoreTCPManager", "[TcpManager] handleCtrlHeartBeatCmd error:" + th);
            }
        }
    }

    private void a(boolean z) {
        b.a().a(cn.jiguang.av.c.a(), 2011, !z ? 1 : 0, "");
    }

    private void a(boolean z, int i, int i2, int i3) {
        if (!z) {
            cn.jiguang.w.f.c("JCoreTCPManager", "Not dispatch disconnect event: wasLoggedIn=" + z + ", code=" + i3 + ", retryConnectResult=" + i + ", mDisconnectedTimes=" + i2);
            return;
        }
        if (i == 2 || i2 != 0 || i3 != 1) {
            cn.jiguang.w.f.c("JCoreTCPManager", "Immediately dispatchEvent: retryConnectResult=" + i + ", mDisconnectedTimes=" + i2);
            cn.jiguang.ah.b.a().b(2002);
            b.a().a(this.q, -1, -1, "push connect break");
            return;
        }
        boolean zA = cn.jiguang.ah.b.a().a(2002);
        StringBuilder sb = new StringBuilder("Delay dispatchEvent: retryConnectResult=");
        sb.append(i);
        sb.append(", mDisconnectedTimes=");
        sb.append(i2);
        sb.append(", b=");
        sb.append(!zA);
        cn.jiguang.w.f.c("JCoreTCPManager", sb.toString());
        if (zA) {
            return;
        }
        cn.jiguang.ah.b.a().b(2002, 1000L, this.t);
    }

    public static /* synthetic */ boolean a(g gVar, boolean z) {
        gVar.k = z;
        return z;
    }
}

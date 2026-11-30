package cn.jiguang.commons.H;

import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.text.TextUtils;
import cn.jiguang.commons.L.w;
import cn.jiguang.commons.p001c.i;
import cn.jiguang.commons.p004f.j;
import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import defpackage.wt3;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h extends cn.jiguang.commons.p000a.c {
    private final AtomicReference a;
    private final AtomicBoolean c;

    private h() {
        this.a = new AtomicReference();
        this.c = new AtomicBoolean(false);
    }

    private IntentFilter c() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        return intentFilter;
    }

    private BroadcastReceiver d() {
        return new h$a(this);
    }

    private void f(String str) {
        try {
            if (!this.c.get() && !TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split("\\|");
                if (strArrSplit.length <= 1 || TextUtils.isEmpty(strArrSplit[1]) || !this.c.compareAndSet(false, true)) {
                    return;
                }
                cn.jiguang.commons.w.a.e("JDevice", "dev_rpt_state|1900_v3=ok");
            }
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JDeviceScreen", "check oa state error: " + e.getMessage());
        }
    }

    private String g() {
        try {
            String strD = n.a().d(wt3.ERROR_CODE_IO_BAD_HTTP_STATUS, false);
            String strD2 = n.a().d(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR, false);
            String strD3 = n.a().d(AMapException.CODE_AMAP_CLIENT_INVALID_PARAMETER, false);
            if (TextUtils.isEmpty(strD) && TextUtils.isEmpty(strD2) && TextUtils.isEmpty(strD3)) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(strD)) {
                strD = "";
            }
            sb.append(strD);
            sb.append("|");
            if (TextUtils.isEmpty(strD2)) {
                strD2 = "";
            }
            sb.append(strD2);
            sb.append("|");
            if (TextUtils.isEmpty(strD3)) {
                strD3 = "";
            }
            sb.append(strD3);
            return sb.toString();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JDeviceScreen", "get device id error: " + e.getMessage());
            return "";
        }
    }

    private void h(String str) {
        try {
            if (!j()) {
                cn.jiguang.commons.w.a.a("JDeviceScreen", "skip screen event report due to interval");
                return;
            }
            cn.jiguang.commons.p000a.c.e("JDeviceScreen");
            Context contextA = cn.jiguang.commons.L.h.a();
            PowerManager powerManager = (PowerManager) contextA.getSystemService("power");
            KeyguardManager keyguardManager = (KeyguardManager) contextA.getSystemService("keyguard");
            boolean zIsScreenOn = powerManager.isScreenOn();
            boolean zInKeyguardRestrictedInputMode = keyguardManager.inKeyguardRestrictedInputMode();
            boolean z = zIsScreenOn && !zInKeyguardRestrictedInputMode;
            cn.jiguang.commons.w.a.a("JDeviceScreen", "screen state - on: " + zIsScreenOn + ", locked: " + zInKeyguardRestrictedInputMode);
            String strG = g();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", z);
            jSONObject.put("state", a(zIsScreenOn, zInKeyguardRestrictedInputMode));
            jSONObject.put("dev_id", strG);
            cn.jiguang.commons.w.a.a("JDeviceScreen", "screen report success");
            p.e().a(jSONObject, "sc_status");
            StringBuilder sb = new StringBuilder("screen event reported: ");
            sb.append(str);
            sb.append(", status: ");
            sb.append(z ? "开" : "锁");
            cn.jiguang.commons.w.a.a("JDeviceScreen", sb.toString());
            f(strG);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JDeviceScreen", "screen err:" + e.getMessage());
        }
    }

    private boolean j() {
        try {
            i iVarA = j.j().a(2900);
            if (iVarA == null) {
                return false;
            }
            long jC = cn.jiguang.commons.p000a.c.c("JDeviceScreen");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = iVarA.j();
            long jAbs = Math.abs(jCurrentTimeMillis - jC);
            long j2 = jAbs / 1000;
            long j3 = j / 1000;
            boolean z = jAbs >= j;
            cn.jiguang.commons.w.a.a("JDeviceScreen", "report interval check: elapsed:" + j2 + "s, limit:" + j3 + "s, result:" + z);
            return z;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JDeviceScreen", "check report interval error: " + e.getMessage());
            return false;
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            cn.jiguang.commons.w.a.a("JDeviceScreen", "starting doBusiness");
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JDeviceScreen", "doBusiness screen err:" + e.getMessage());
        }
    }

    public void e() {
        cn.jiguang.commons.w.a.a("JDeviceScreen", "screen monitoring disabled");
        k();
    }

    public void i() {
        String str;
        if (((BroadcastReceiver) this.a.get()) != null) {
            cn.jiguang.commons.w.a.a("JDeviceScreen", "screen receiver already registered");
            return;
        }
        BroadcastReceiver broadcastReceiverD = d();
        try {
            if (gx3.a(this.a, (Object) null, broadcastReceiverD)) {
                w.a(cn.jiguang.commons.L.h.a(), broadcastReceiverD, c(), cn.jiguang.commons.L.h.a().getPackageName() + ".permission.JPUSH_MESSAGE", null, false);
                str = "screen receiver registered success";
            } else {
                str = "another thread handling registration";
            }
            cn.jiguang.commons.w.a.a("JDeviceScreen", str);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JDeviceScreen", "register screen receiver error: " + e.getMessage());
            this.a.set(null);
            try {
                a(broadcastReceiverD);
            } catch (Exception unused) {
            }
        }
    }

    public void k() {
        String str;
        try {
            BroadcastReceiver broadcastReceiver = (BroadcastReceiver) this.a.getAndSet(null);
            if (broadcastReceiver == null) {
                str = "screen receiver not registered";
            } else {
                a(broadcastReceiver);
                str = "screen receiver unregistered success";
            }
            cn.jiguang.commons.w.a.a("JDeviceScreen", str);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JDeviceScreen", "unregister screen receiver error: " + e.getMessage());
        }
    }

    public /* synthetic */ h(h$a h_a) {
        this();
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JDeviceScreen";
    }

    private void a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            cn.jiguang.commons.L.h.a().unregisterReceiver(broadcastReceiver);
        }
    }

    public static /* synthetic */ void a(h hVar, String str) {
        hVar.g(str);
    }

    private int a(boolean z, boolean z2) {
        if (!z || z2) {
            return (z && z2) ? 2 : 3;
        }
        return 1;
    }

    public void f() {
        cn.jiguang.commons.w.a.a("JDeviceScreen", "screen monitoring enabled");
        i();
    }

    private void g(String str) {
        try {
            i iVarA = j.j().a(2900);
            if (iVarA != null && !l.a().c(iVarA)) {
                h(str);
                return;
            }
            cn.jiguang.commons.w.a.a("JDeviceScreen", "data collection disabled for screen events");
            e();
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JDeviceScreen", "process screen event error: " + e.getMessage());
        }
    }

    public static h h() {
        return h$b.a();
    }
}

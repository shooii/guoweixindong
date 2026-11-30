package cn.jiguang.commons.p005g;

import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.p004f.i;
import cn.jiguang.commons.p008j.m;
import cn.jiguang.commons.w.a;
import cn.jpush.android.local.JPushConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p {
    private AtomicBoolean a;
    private AtomicBoolean c;
    private AtomicBoolean d;
    private AtomicBoolean e;
    private AtomicReference f;
    private volatile long g;
    private volatile long h;
    private volatile String i;

    private p() {
        this.a = new AtomicBoolean();
        this.c = new AtomicBoolean();
        this.d = new AtomicBoolean(true);
        this.e = new AtomicBoolean(false);
        this.f = new AtomicReference();
    }

    public static p e() {
        return p$b.a();
    }

    private long i() {
        if (this.g != 0 && this.h != 0) {
            return this.g - this.h;
        }
        ac acVarA = ac.a();
        long jA = acVarA.a("serverTime", 0L);
        long jA2 = acVarA.a("loginTime", 0L);
        if (jA2 == 0 || jA == 0) {
            return 0L;
        }
        this.g = jA;
        this.h = jA2;
        return jA - jA2;
    }

    public void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        a.a("SDKStateManager", "updateConfig: " + bundle.toString());
        if (bundle.containsKey("uid")) {
            try {
                ac.a().c("uid", bundle.getLong("uid"));
            } catch (Exception e) {
                a.c("SDKStateManager", "Error processing KEY_UID: " + e.getMessage());
            }
        }
        if (bundle.containsKey("regId")) {
            try {
                ac.a().c("regId", bundle.getString("regId"));
            } catch (Exception e2) {
                a.c("SDKStateManager", "Error processing KEY_REG_ID: " + e2.getMessage());
            }
        }
        if (bundle.containsKey("KEY_PLATFORM_TYPE")) {
            try {
                this.f.set(Byte.valueOf(bundle.getByte("KEY_PLATFORM_TYPE")));
            } catch (Exception e3) {
                a.c("SDKStateManager", "Error processing KEY_PLATFORM_TYPE: " + e3.getMessage());
            }
        }
        if (bundle.containsKey("KEY_PLATFORM_REGID")) {
            try {
                ac.a().c("KEY_PLATFORM_REGID", bundle.getString("KEY_PLATFORM_REGID"));
            } catch (Exception e4) {
                a.c("SDKStateManager", "Error processing KEY_PLATFORM_REGID: " + e4.getMessage());
            }
        }
        if (bundle.containsKey("serverTime")) {
            try {
                this.e.set(true);
                ac.a().c("serverTime", bundle.getLong("serverTime"));
                ac.a().c("loginTime", System.currentTimeMillis());
            } catch (Exception e5) {
                a.c("SDKStateManager", "Error processing KEY_SERVER_TIME: " + e5.getMessage());
            }
        }
        if (bundle.containsKey("password")) {
            try {
                ac.a().c("password", bundle.getString("password"));
            } catch (Exception e6) {
                a.c("SDKStateManager", "Error processing KEY_PASSWORD: " + e6.getMessage());
            }
        }
        if (bundle.containsKey("appKey")) {
            try {
                ac.a().c("appKey", bundle.getString("appKey"));
            } catch (Exception e7) {
                a.c("SDKStateManager", "Error processing KEY_APP_KEY: " + e7.getMessage());
            }
        }
        if (bundle.containsKey("jversion")) {
            try {
                ac.a().c("jversion", bundle.getInt("jversion"));
            } catch (Exception e8) {
                a.c("SDKStateManager", "Error processing KEY_JCORE_VERSION: " + e8.getMessage());
            }
        }
        if (bundle.containsKey("jversion_name")) {
            try {
                ac.a().c("jversion_name", bundle.getString("jversion_name"));
            } catch (Exception e9) {
                a.c("SDKStateManager", "Error processing KEY_JCORE_VERSION_NAME: " + e9.getMessage());
            }
        }
        if (bundle.containsKey("jpush_version")) {
            try {
                ac.a().c("jpush_version", bundle.getString("jpush_version"));
            } catch (Exception e10) {
                a.c("SDKStateManager", "Error processing KEY_JPUSH_VERSION: " + e10.getMessage());
            }
        }
        if (bundle.containsKey("isForeground")) {
            try {
                this.a.set(bundle.getBoolean("isForeground"));
            } catch (Exception e11) {
                a.c("SDKStateManager", "Error processing KEY_FOREGROUND: " + e11.getMessage());
            }
        }
        if (bundle.containsKey("connected")) {
            try {
                this.c.set(bundle.getBoolean("connected"));
            } catch (Exception e12) {
                a.c("SDKStateManager", "Error processing KEY_CONNECTED: " + e12.getMessage());
            }
        }
        if (bundle.containsKey("KEY_CHANNEL")) {
            try {
                ac.a().c("KEY_CHANNEL", bundle.getString("KEY_CHANNEL"));
            } catch (Exception e13) {
                a.c("SDKStateManager", "Error processing KEY_CHANNEL: " + e13.getMessage());
            }
        }
        if (bundle.containsKey("auth")) {
            try {
                this.d.set(bundle.getBoolean("auth"));
            } catch (Exception e14) {
                a.c("SDKStateManager", "Error processing KEY_AUTH: " + e14.getMessage());
            }
        }
    }

    public long c() {
        return ac.a().a("rtime", 0L);
    }

    public String d() {
        return ac.a().a("appKey", "");
    }

    public int f() {
        return ac.a().a("jversion", 0);
    }

    public String g() {
        return ac.a().a("jversion_name", "");
    }

    public String h() {
        if (!TextUtils.isEmpty(this.i)) {
            return this.i;
        }
        try {
            if (!i.d().l()) {
                return "";
            }
            int i = JPushConstants.SDK_VERSION_CODE;
            String str = (String) JPushConstants.class.getField("SDK_VERSION_NAME").get(null);
            if (str == null) {
                str = "";
            }
            this.i = str;
            return this.i;
        } catch (Exception e) {
            a.f("SDKStateManager", "get jpush sdk version name failed: " + e.getMessage());
            this.i = "";
            return "";
        }
    }

    public String j() {
        return ac.a().a("password", "");
    }

    public long k() {
        return a(System.currentTimeMillis());
    }

    public long l() {
        return ac.a().a("uid", 0L);
    }

    public boolean m() {
        return this.d.get();
    }

    public boolean n() {
        return this.a.get();
    }

    public boolean o() {
        return this.e.get();
    }

    public /* synthetic */ p(p$a p_a) {
        this();
    }

    public String a() {
        return ac.a().a("KEY_CHANNEL", "");
    }

    public long a(long j) {
        return (j + i()) / 1000;
    }

    public void a(Bundle bundle, String str) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("action", str);
        m.b(bundle);
    }

    public void a(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("type", str);
            jSONObject.put(TextUtils.equals(str, "app_list") ? "it" : "itime", k());
            a.a("SDKStateManager", "report data: " + jSONObject.toString());
            m.e(jSONObject);
        } catch (Throwable th) {
            a.c("SDKStateManager", "report failed: " + th.getMessage());
        }
    }
}

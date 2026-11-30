package cn.jiguang.commons.H;

import android.os.Build$VERSION;
import android.text.TextUtils;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.k;
import cn.jiguang.commons.p005g.n;
import cn.jiguang.commons.p005g.p;
import com.amap.api.services.core.AMapException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c extends cn.jiguang.commons.p000a.c {
    private final AtomicReference a;
    private final AtomicBoolean c;

    private c() {
        this.a = new AtomicReference();
        this.c = new AtomicBoolean(false);
    }

    public static c c() {
        return c$b.a();
    }

    private void f(String str) {
        try {
            if (!this.c.get() && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("ids")) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject("ids");
                    if (jSONObject2.has("oaid") && !TextUtils.isEmpty(jSONObject2.optString("oaid", "")) && this.c.compareAndSet(false, true)) {
                        cn.jiguang.commons.w.a.e("JDevice", "dev_rpt_state|1900_v2=ok");
                    }
                }
            }
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JDevice", "check oa state error: " + th.getMessage());
        }
    }

    public String a(boolean z, boolean z2) {
        if (!z2) {
            try {
                if (this.a.get() != null) {
                    return (String) this.a.get();
                }
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("JDevice", "getDeviceInfo failed: " + th.getMessage());
                return null;
            }
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("resolution", n.a().d(1017, z));
        jSONObject.put("screensize", n.a().d(1020, z));
        jSONObject.put("os_version", n.a().d(1014, z));
        jSONObject.put("model", n.a().d(1013, z));
        jSONObject.put("brand", n.a().d(1002, z));
        jSONObject.put("product", n.a().d(1015, z));
        jSONObject.put("font", n.a().d(1036, z));
        jSONObject.put("fingerprint", n.a().d(AMapException.CODE_AMAP_INVALID_USER_DOMAIN, z));
        jSONObject.put("language", n.a().d(AMapException.CODE_AMAP_USERKEY_PLAT_NOMATCH, z));
        jSONObject.put("manufacturer", n.a().d(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS, z));
        jSONObject.put("timezone", n.a().d(1026, z));
        jSONObject.put("romversion", n.a().d(1019, z));
        jSONObject.put("mac", n.a().d(1010, z));
        jSONObject.put("meid", n.a().d(1012, z));
        Object objA = n.a().a(1022, z);
        if (objA instanceof JSONArray) {
            jSONObject.put("sim_slots", objA);
        }
        jSONObject.put("android_id", n.a().d(1001, z));
        JSONObject jSONObject2 = new JSONObject();
        String strD = n.a().d(AMapException.CODE_AMAP_CLIENT_UNKNOWN_ERROR, z);
        if (!TextUtils.isEmpty(strD)) {
            jSONObject2.put("oaid", strD);
        }
        String strD2 = n.a().d(AMapException.CODE_AMAP_CLIENT_INVALID_PARAMETER, z);
        if (!TextUtils.isEmpty(strD2)) {
            jSONObject2.put("gaid", strD2);
        }
        if (jSONObject2.length() > 0) {
            jSONObject.put("ids", jSONObject2);
        }
        jSONObject.put("root_state", n.a().d(2500, z));
        jSONObject.put("simulator_state", n.a().d(1027, z));
        jSONObject.put("ncid_box", n.a().d(1029, z));
        jSONObject.put("boot_id", n.a().d(1030, z));
        jSONObject.put("media_drm_id", n.a().d(1031, z));
        jSONObject.put("first_boot", n.a().d(1032, z));
        try {
            jSONObject.put("archs", n.a().a(AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT, z));
        } catch (Throwable unused) {
        }
        jSONObject.put("android_ver", Build$VERSION.SDK_INT);
        try {
            jSONObject.put("android_target_ver", cn.jiguang.commons.L.h.a().getApplicationInfo().targetSdkVersion);
        } catch (Throwable unused2) {
        }
        try {
            Object objA2 = n.a().a(1040, z);
            if (objA2 instanceof JSONObject) {
                JSONObject jSONObject3 = (JSONObject) objA2;
                if (jSONObject3.length() > 0) {
                    jSONObject.put("device_type", jSONObject3);
                }
            }
        } catch (Throwable unused3) {
        }
        this.a.set(jSONObject.toString());
        return (String) this.a.get();
    }

    public /* synthetic */ c(c$a c_a) {
        this();
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JDevice";
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            String strA = a(z, true);
            String strD = k.d(toString());
            if (TextUtils.equals(strD, ac.a().a("JDevice-session", ""))) {
                cn.jiguang.commons.w.a.a("JDevice", "device info unchanged, skip report");
                return;
            }
            ac.a().c("JDevice-session", strD);
            cn.jiguang.commons.w.a.a("JDevice", "device changed report");
            p.e().a(new JSONObject(strA), "device_info");
            f(strA);
            super.d("JDevice");
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JDevice", "device info err:" + th.getMessage());
        }
    }
}

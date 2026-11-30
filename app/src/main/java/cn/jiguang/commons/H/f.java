package cn.jiguang.commons.H;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.n;
import cn.jiguang.commons.L.t;
import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.p005g.p;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f extends cn.jiguang.commons.p000a.c {
    private static final String c = n.c(new byte[]{88, 84, 109, 120, 101, Command.COMMAND_AUTO_ANSWER, Command.INFO_BASS_ENGINE_VALUE, 15, 106, 124, 119, 101, 69, 83, Command.COMMAND_VOICE_RECOGNITION, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 102, 89, 15, 115, 112, 57, Command.COMMAND_DEVICE_INFO, 81, 69, Command.COMMAND_LED_MODE, 57, 117});
    public static String d = "";
    private AtomicReference a = new AtomicReference(null);

    private String c(cn.jiguang.commons.x.d dVar) {
        try {
            String strA = ad.a(dVar.a(), true);
            cn.jiguang.commons.w.a.a("JDeviceIp", "request ip config success, response: " + strA);
            return new JSONObject(strA).optString("ipv6", "");
        } catch (JSONException e) {
            cn.jiguang.commons.w.a.f("JDeviceIp", "parse ipv6 from response failed: " + e.getMessage());
            return null;
        }
    }

    private String d() {
        return c;
    }

    public static f e() {
        return f$a.a();
    }

    private cn.jiguang.commons.x.d f() {
        cn.jiguang.commons.x.d dVar = new cn.jiguang.commons.x.d();
        try {
            String strD = p.e().d();
            long jL = p.e().l();
            if (a(strD, jL, p.e().j()) && c()) {
                JSONObject jSONObjectA = a(strD, jL);
                String strD2 = d();
                cn.jiguang.commons.w.a.a("JDeviceIp", "request ip config, url: " + strD2 + ", params: " + jSONObjectA);
                dVar = a(strD2, jSONObjectA);
                a(dVar);
                return dVar;
            }
            return dVar;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JDeviceIp", "request ip config failed: " + th.getMessage());
            return dVar;
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        try {
            String strD = cn.jiguang.commons.p005g.n.a().d(2800, z);
            String strD2 = cn.jiguang.commons.p005g.n.a().d(2801, z);
            cn.jiguang.commons.w.a.a("JDeviceIp", "ipv6 server: " + strD + ", method: " + strD2);
            if (TextUtils.isEmpty(strD) && TextUtils.isEmpty(strD2)) {
                cn.jiguang.commons.w.a.a("JDeviceIp", "no ip data to report");
            } else {
                a(strD, strD2);
                super.d("JDeviceIp");
            }
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JDeviceIp", "ip err:" + th.getMessage());
        }
    }

    public String g() {
        try {
            if (this.a.get() != null) {
                return (String) this.a.get();
            }
            cn.jiguang.commons.x.d dVarF = f();
            if (dVarF.d() != 200) {
                return null;
            }
            String strC = c(dVarF);
            this.a.set(strC);
            return strC;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("JDeviceIp", "get ipv6 from server failed: " + e.getMessage());
            return null;
        }
    }

    private boolean c() {
        return !l.a().a(1035) || cn.jiguang.commons.L.g.f();
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JDeviceIp";
    }

    private JSONObject a(String str, long j) throws JSONException {
        String strC = t.c();
        PackageInfo packageInfoA = t.a();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appKey", str);
        jSONObject.put("uid", j);
        jSONObject.put("appName", strC);
        jSONObject.put("appVersion", packageInfoA == null ? "" : packageInfoA.versionName);
        jSONObject.put("appChannel", p.e().a());
        jSONObject.put("appPackage", packageInfoA.packageName);
        return jSONObject;
    }

    private void a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (TextUtils.isEmpty(str)) {
                str = "";
            }
            jSONObject.put("ipv6", str);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("ip2", str2);
            }
            p.e().a(jSONObject, "ip_info");
            cn.jiguang.commons.w.a.a("JDeviceIp", "ip info report success");
        } catch (JSONException e) {
            cn.jiguang.commons.w.a.f("JDeviceIp", "create report json failed: " + e.getMessage());
        }
    }

    private cn.jiguang.commons.x.d a(String str, JSONObject jSONObject) {
        cn.jiguang.commons.x.c cVar = new cn.jiguang.commons.x.c(str);
        cVar.a("Content-Type", "text/plain");
        cVar.a("Accept", "application/json");
        cVar.a("Charset", "UTF-8");
        cVar.a(ad.c(jSONObject.toString(), true));
        return cn.jiguang.commons.x.e.e(cVar);
    }

    private boolean a(cn.jiguang.commons.x.d dVar) {
        int iD = dVar.d();
        cn.jiguang.commons.w.a.a("JDeviceIp", "response code: " + iD);
        if (200 != iD) {
            return false;
        }
        String strA = dVar.a();
        cn.jiguang.commons.w.a.a("JDeviceIp", "request ip config code: " + iD);
        return !TextUtils.isEmpty(strA);
    }

    private boolean a(String str, long j, String str2) {
        String str3;
        if (TextUtils.isEmpty(str)) {
            str3 = "no app key";
        } else if (j <= 0) {
            str3 = "no uid";
        } else {
            if (!TextUtils.isEmpty(str2)) {
                return true;
            }
            str3 = "no password";
        }
        cn.jiguang.commons.w.a.f("JDeviceIp", str3);
        return false;
    }
}

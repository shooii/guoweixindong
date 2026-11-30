package cn.jiguang.commons.J;

import android.os.Build$VERSION;
import android.text.TextUtils;
import android.util.Base64;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.n;
import cn.jiguang.commons.p001c.m;
import cn.jiguang.commons.p004f.k;
import cn.jiguang.commons.p005g.p;
import cn.jiguang.commons.x.c;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.service.WakedResultReceiver;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e extends cn.jiguang.commons.p004f.e {
    private static final String l = n.c(new byte[]{113, 124, 98, 97, 67, 26, Command.COMMAND_BASS_ENGINE, Command.COMMAND_DEVICE_INFO, 112, 114, 81, 80, 112, Command.COMMAND_IN_EAR_DETECT, 124, 97, 69, 83, 113, Command.COMMAND_IN_EAR_DETECT, 117, 127, Command.INFO_BASS_ENGINE_VALUE, 76, 123, 123, 57, 103, 1, 15, 120, 120, 102, 118, 71, 67, Command.COMMAND_BASS_ENGINE, 123, 98, 112, 68, 85, 106});
    private static final String m = n.c(new byte[]{72, 109, 124, 102, 98, 10, 15, Command.COMMAND_BASS_ENGINE, 110, 117, 112, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 73, Command.COMMAND_VOICE_RECOGNITION, 97, 102, 103, 6, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 125, 82, 83, Command.COMMAND_BASS_ENGINE, 126, Command.COMMAND_DEVICE_INFO, 62, 81, 80, 105, 111, 97, 114, Command.INFO_BASS_ENGINE_VALUE, 83, 109, 105, 98, 100, 67});

    private e() {
        super("LocationConfigManager", cn.jiguang.commons.p000a.d$a.e, JConstants.DAY, "location_");
    }

    private void d(m mVar, JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("r_interval", 3600L);
        mVar.a("report_interval", jOptLong * 1000);
        cn.jiguang.commons.w.a.a("LocationConfigManager", "report interval:" + jOptLong + "s");
        String strOptString = jSONObject.optString("b_interval", "800,800,800");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        String[] strArrSplit = strOptString.split(",");
        if (strArrSplit.length >= 3) {
            long j = Long.parseLong(strArrSplit[0]);
            long j2 = Long.parseLong(strArrSplit[1]);
            long j3 = Long.parseLong(strArrSplit[2]);
            mVar.a("gps_interval", j * 1000);
            mVar.a("wifi_interval", j2 * 1000);
            mVar.a("cell_interval", 1000 * j3);
            cn.jiguang.commons.w.a.a("LocationConfigManager", "intervals set - gps:" + j + ", wifi:" + j2 + ", cell:" + j3);
        }
    }

    private void e(m mVar, JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("wi_level", -90);
        int iOptInt2 = jSONObject.optInt("wi_count", 20);
        int iOptInt3 = jSONObject.optInt("wi_percent", 30);
        mVar.a("wifi_min_level", iOptInt);
        mVar.a("wifi_count", iOptInt2);
        mVar.a("new_wifi_percent", iOptInt3);
        cn.jiguang.commons.w.a.a("LocationConfigManager", "wifi cfg:level=" + iOptInt + ",count=" + iOptInt2 + ",pct=" + iOptInt3);
    }

    public static e i() {
        return e$b.a();
    }

    @Override // cn.jiguang.commons.p004f.e
    public JSONObject a() {
        try {
            String strD = p.e().d();
            long jL = p.e().l();
            if (!TextUtils.isEmpty(strD) && jL > 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appkey", strD);
                jSONObject.put("uid", jL);
                jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
                jSONObject.put("user_enable", k.a().a(1502));
                jSONObject.put("rom", cn.jiguang.commons.p005g.n.a().d(1019, true));
                jSONObject.put("manufacturer", cn.jiguang.commons.p005g.n.a().d(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS));
                jSONObject.put("model", cn.jiguang.commons.p005g.n.a().d(1013));
                jSONObject.put("osversion", Integer.valueOf(Build$VERSION.SDK_INT));
                jSONObject.put("itime", System.currentTimeMillis());
                jSONObject.put("apitype", 0);
                jSONObject.put("coreversion", p.e().g());
                cn.jiguang.commons.w.a.a("LocationConfigManager", "build params ok");
                return jSONObject;
            }
            StringBuilder sb = new StringBuilder("invalid params - appkey:");
            sb.append(strD != null);
            sb.append(", uid:");
            sb.append(jL);
            cn.jiguang.commons.w.a.f("LocationConfigManager", sb.toString());
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("LocationConfigManager", "build params err:" + e.getMessage());
            return null;
        }
    }

    public m c(String str) {
        StringBuilder sb;
        if (TextUtils.isEmpty(str)) {
            cn.jiguang.commons.w.a.f("LocationConfigManager", "config str empty");
            return null;
        }
        try {
            String strD = ad.d(str);
            cn.jiguang.commons.w.a.a("LocationConfigManager", "parse config start");
            JSONObject jSONObject = new JSONObject(strD);
            cn.jiguang.commons.w.a.a("LocationConfigManager", "parse config ok=" + jSONObject);
            int iOptInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE, -1);
            if (iOptInt != 0) {
                cn.jiguang.commons.w.a.f("LocationConfigManager", "config code not 0:" + iOptInt);
                return null;
            }
            m mVar = new m();
            cn.jiguang.commons.w.a.a("LocationConfigManager", "process flat config");
            mVar.g(jSONObject.optString("pkgList", ""));
            mVar.h(jSONObject.optString("servList", ""));
            a(mVar, jSONObject);
            d(mVar, jSONObject);
            e(mVar, jSONObject);
            c(mVar, jSONObject);
            cn.jiguang.commons.w.a.a("LocationConfigManager", "config parse success");
            return mVar;
        } catch (JSONException e) {
            e = e;
            sb = new StringBuilder("json parse err:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.c("LocationConfigManager", sb.toString());
        } catch (Exception e2) {
            e = e2;
            sb = new StringBuilder("parse config err:");
            sb.append(e.getMessage());
            cn.jiguang.commons.w.a.c("LocationConfigManager", sb.toString());
        }
    }

    public m h() {
        m mVar = new m();
        mVar.a("gps_enabled", true);
        mVar.a("wifi_enabled", true);
        mVar.a("cell_enabled", true);
        mVar.a("report_interval", JConstants.HOUR);
        mVar.a("gps_interval", 240000L);
        mVar.a("wifi_interval", 800000L);
        mVar.a("cell_interval", 800000L);
        mVar.a("wifi_min_level", -90);
        mVar.a("wifi_count", 20);
        mVar.a("new_wifi_percent", 30);
        mVar.a("gps_update_distance", 800);
        return mVar;
    }

    public /* synthetic */ e(e$a e_a) {
        this();
    }

    @Override // cn.jiguang.commons.p004f.e
    public void d() {
        this.c.clear();
        this.c.add(l);
        this.c.add(m);
    }

    @Override // cn.jiguang.commons.p004f.e
    public /* synthetic */ Object c() {
        return h();
    }

    private void c(m mVar, JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("g_interval", 240L);
        int iOptInt = jSONObject.optInt("g_distance", 800);
        mVar.a("gps_update_interval", 1000 * jOptLong);
        mVar.a("gps_update_distance", iOptInt);
        cn.jiguang.commons.w.a.a("LocationConfigManager", "gps config - interval:" + jOptLong + "s, distance:" + iOptInt);
    }

    @Override // cn.jiguang.commons.p004f.e
    public /* synthetic */ Object a(String str) {
        return c(str);
    }

    private String a(long j, String str, String str2) {
        try {
            String strD = cn.jiguang.commons.L.k.d(str2);
            String strD2 = cn.jiguang.commons.L.k.d(j + cn.jiguang.commons.L.k.d(str) + strD);
            if (TextUtils.isEmpty(strD2)) {
                cn.jiguang.commons.w.a.f("LocationConfigManager", "auth token gen failed");
                return null;
            }
            return "Basic " + Base64.encodeToString((j + ":" + strD2).getBytes(), 10);
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("LocationConfigManager", "gen auth err:" + e.getMessage());
            return null;
        }
    }

    @Override // cn.jiguang.commons.p004f.e
    public c a(String str, JSONObject jSONObject) {
        try {
            String strJ = p.e().j();
            long jL = p.e().l();
            String strD = p.e().d();
            c cVar = new c(str);
            cVar.a("Content-Type", "application/json");
            cVar.a("Accept", "application/json");
            cVar.a("X-Http-Platform", "android");
            cVar.a("X-Http-Appkey", strD);
            cVar.a("Authorization", a(jL, strJ, jSONObject.toString()));
            cVar.a("Charset", "UTF-8");
            cVar.a(ad.e(jSONObject.toString()));
            cn.jiguang.commons.w.a.a("LocationConfigManager", "create http req ok");
            return cVar;
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.c("LocationConfigManager", "create http req err:" + th.getMessage());
            return null;
        }
    }

    private void a(m mVar, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("enable", "0,0,0");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        String[] strArrSplit = strOptString.split(",");
        if (strArrSplit.length >= 3) {
            boolean zEquals = strArrSplit[0].equals(WakedResultReceiver.CONTEXT_KEY);
            boolean zEquals2 = strArrSplit[1].equals(WakedResultReceiver.CONTEXT_KEY);
            boolean zEquals3 = strArrSplit[2].equals(WakedResultReceiver.CONTEXT_KEY);
            mVar.a("gps_enabled", zEquals);
            mVar.a("wifi_enabled", zEquals2);
            mVar.a("cell_enabled", zEquals3);
            cn.jiguang.commons.w.a.a("LocationConfigManager", "flags set - gps:" + zEquals + ", wifi:" + zEquals2 + ", cell:" + zEquals3);
        }
    }

    public boolean a(m mVar) {
        return mVar != null;
    }

    @Override // cn.jiguang.commons.p004f.e
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return a((m) obj);
    }
}

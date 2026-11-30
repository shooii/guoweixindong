package cn.jiguang.commons.p004f;

import android.os.Build$VERSION;
import android.text.TextUtils;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.c;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.L.n;
import cn.jiguang.commons.L.z;
import cn.jiguang.commons.p000a.d;
import cn.jiguang.commons.p000a.d$a;
import cn.jiguang.commons.p001c.i;
import cn.jiguang.commons.p005g.p;
import cn.jiguang.commons.w.a;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j extends e {
    private static final String r = n.c(new byte[]{88, 84, 109, 120, 101, Command.COMMAND_AUTO_ANSWER, Command.INFO_BASS_ENGINE_VALUE, 15, 122, 109, Command.COMMAND_WORK_MODE, 116, 7, Command.INFO_ALL_EQ_SETTINGS, 125, 61, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 106, 96, Command.COMMAND_LE_AUDIO_BIS_SELECT, 114, 94, 15, 110, 97, 57, 126, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 24, 115, 108, 99});
    private static final String s = n.c(new byte[]{121, 68, 84, 105, 123, Command.COMMAND_ANC_MODE, 62, Command.INFO_BASS_ENGINE_VALUE, 67, 124, Command.COMMAND_OPUS_STATE, 115, Command.COMMAND_IN_EAR_DETECT, 5, 68, Command.COMMAND_ANC_MODE, Command.COMMAND_WORK_MODE, 127, 97, 70, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120, 62, 71, 73, Command.COMMAND_BASS_ENGINE, 103, 102, Command.COMMAND_LANGUAGE, 90, 68, 108});
    private final AtomicReference l;
    private final AtomicReference m;
    private final ConcurrentHashMap n;
    private final List o;
    private String p;
    private int q;

    private j() {
        super("ServerConfigManager", d$a.d, JConstants.DAY, "server_");
        this.l = new AtomicReference("");
        this.m = new AtomicReference("");
        this.n = new ConcurrentHashMap();
        this.o = new ArrayList();
        this.p = "";
        this.q = 1;
        a.a("ServerConfigManager", "initializing serverconfigmanager");
        a.a("ServerConfigManager", "serverconfigmanager initialized with " + this.c.size() + " urls");
    }

    private cn.jiguang.commons.p001c.n d(JSONObject jSONObject) {
        try {
            this.n.clear();
            this.o.clear();
            int iOptInt = jSONObject.optInt("status");
            this.l.set(jSONObject.optString("sign"));
            if (iOptInt == 0) {
                e(jSONObject);
            } else {
                a.f("ServerConfigManager", "config status is disabled:" + iOptInt);
            }
            f(jSONObject.optJSONObject(JThirdPlatFormInterface.KEY_EXTRA));
            a.a("ServerConfigManager", "config data processing completed");
            return new cn.jiguang.commons.p001c.n(this.n, this.o, (String) this.l.get(), (String) this.m.get(), this.p, this.q);
        } catch (Exception e) {
            a.c("ServerConfigManager", "error processing config data:" + e.getMessage());
            return null;
        }
    }

    private void e(JSONObject jSONObject) {
        i(jSONObject);
        g(jSONObject);
    }

    private void f(JSONObject jSONObject) {
        if (jSONObject == null) {
            a.a("ServerConfigManager", "no extra config to process");
        } else {
            c(jSONObject);
            h(jSONObject);
        }
    }

    private void g(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pl");
        if (jSONArrayOptJSONArray != null) {
            a.a("ServerConfigManager", "processing permissions config with " + jSONArrayOptJSONArray.length() + " entries");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    i iVarA = a(jSONObjectOptJSONObject);
                    this.n.put(Integer.valueOf(iVarA.g()), iVarA);
                }
            }
        }
    }

    private void h(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pb");
        if (jSONObjectOptJSONObject == null || TextUtils.isEmpty(jSONObjectOptJSONObject.optString("pb_sign"))) {
            return;
        }
        String strA = ac.a().a("pb_sign", "");
        String strOptString = jSONObjectOptJSONObject.optString("pb_sign");
        this.m.set(strOptString);
        this.q = jSONObjectOptJSONObject.optInt("ap", 1);
        boolean zEquals = TextUtils.equals(strA, strOptString);
        String strOptString2 = jSONObjectOptJSONObject.optString("list");
        if (!zEquals) {
            this.p = strOptString2;
            m.c(d$a.n, strOptString2);
            ac.a().c("pb_sign", strOptString);
            a.a("ServerConfigManager", "pb updated");
            return;
        }
        String str = d$a.n;
        String strJ = m.j(str);
        if (TextUtils.isEmpty(strJ) && TextUtils.isEmpty(strOptString2)) {
            this.p = "";
        } else {
            if (!TextUtils.isEmpty(strJ)) {
                this.p = strJ;
                return;
            }
            this.p = strOptString2;
            m.c(str, strOptString2);
            a.f("ServerConfigManager", "pb data inconsistent");
        }
    }

    private void i(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rt");
        if (jSONArrayOptJSONArray != null) {
            a.a("ServerConfigManager", "processing report time config with " + jSONArrayOptJSONArray.length() + " entries");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    d(strOptString);
                }
            }
        }
    }

    public static j j() {
        return j$b.a();
    }

    @Override // cn.jiguang.commons.p004f.e
    public JSONObject a() {
        try {
            String strD = p.e().d();
            if (TextUtils.isEmpty(strD)) {
                a.c("ServerConfigManager", "cannot get appkey for config request");
                return null;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("ak", strD);
            jSONObject.put("p", "a");
            jSONObject.put("av", "5");
            jSONObject.put("sign", this.l.get());
            jSONObject.put("file_version", "");
            jSONObject.put("manufacturer", cn.jiguang.commons.p005g.n.a().d(AMapException.CODE_AMAP_NOT_SUPPORT_HTTPS, true));
            jSONObject.put("rom", cn.jiguang.commons.p005g.n.a().d(1019, true));
            jSONObject.put("model", cn.jiguang.commons.p005g.n.a().d(1013, true));
            jSONObject.put("osversion", Integer.toString(Build$VERSION.SDK_INT));
            String strD2 = cn.jiguang.commons.p005g.n.a().d(1014, true);
            if (!TextUtils.isEmpty(strD2)) {
                jSONObject.put("android_ver", strD2);
            }
            jSONObject.put("jcore_ver", p.e().g());
            jSONObject.put("jpush_ver", p.e().h());
            jSONObject.put("pb_sign", this.m.get());
            a.a("ServerConfigManager", "built request params:" + jSONObject.toString());
            return jSONObject;
        } catch (Exception e) {
            a.c("ServerConfigManager", "error building request params:" + e.getMessage());
            return null;
        }
    }

    public cn.jiguang.commons.p001c.n c(String str) {
        StringBuilder sb;
        String string;
        if (TextUtils.isEmpty(str)) {
            a.f("ServerConfigManager", "config string is empty");
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(new String(z.a(str, d.a, d.c), "UTF-8"));
            int iOptInt = jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE);
            String strOptString = jSONObject.optString("message");
            if (iOptInt == 2000) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(JThirdPlatFormInterface.KEY_DATA);
                if (jSONObjectOptJSONObject != null) {
                    return d(jSONObjectOptJSONObject);
                }
                string = "config data is null";
            } else {
                if (4009 == iOptInt) {
                    sb = new StringBuilder("config not update ,code:");
                    sb.append(iOptInt);
                    sb.append(", message:");
                } else {
                    sb = new StringBuilder("config request failed - code:");
                    sb.append(iOptInt);
                    sb.append(", message:");
                }
                sb.append(strOptString);
                string = sb.toString();
            }
            a.f("ServerConfigManager", string);
        } catch (Exception e) {
            a.c("ServerConfigManager", "error refreshing config:" + e.getMessage());
        }
        return null;
    }

    public String k() {
        cn.jiguang.commons.p001c.n nVar = (cn.jiguang.commons.p001c.n) this.d.get();
        return nVar != null ? nVar.d() : this.p;
    }

    public int i() {
        cn.jiguang.commons.p001c.n nVar = (cn.jiguang.commons.p001c.n) this.d.get();
        return nVar != null ? nVar.a() : this.q;
    }

    public /* synthetic */ j(j$a j_a) {
        this();
    }

    @Override // cn.jiguang.commons.p004f.e
    public void d() {
        this.c.clear();
        this.c.add(r);
        this.c.add(s);
    }

    public cn.jiguang.commons.p001c.n h() {
        return new cn.jiguang.commons.p001c.n(new ConcurrentHashMap(), new ArrayList(), (String) this.l.get(), (String) this.m.get(), "", 1);
    }

    private void d(String str) {
        String[] strArrSplit = str.split("-");
        if (strArrSplit.length >= 2) {
            String[] strArr = {strArrSplit[0], strArrSplit[1]};
            this.o.add(strArr);
            a.a("ServerConfigManager", "added report time:" + strArr[0] + "-" + strArr[1]);
        }
    }

    @Override // cn.jiguang.commons.p004f.e
    public /* synthetic */ Object c() {
        return h();
    }

    private void c(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("al");
        if (jSONObjectOptJSONObject != null) {
            c.e = jSONObjectOptJSONObject.optInt("priority", c.d);
            a.a("ServerConfigManager", "updated app list priority:" + c.e);
        }
    }

    private boolean c(int i) {
        return i > 0;
    }

    private i a(JSONObject jSONObject) {
        i iVar = new i();
        try {
            iVar.f(jSONObject.optInt("ci"));
            iVar.e(jSONObject.optInt("sc") * 1000);
            iVar.c(jSONObject.optInt("rp") * 1000);
            iVar.d(jSONObject.optInt("bc") * 1000);
            iVar.h(jSONObject.optInt("sr") * 1000);
            iVar.i(jSONObject.optInt("br") * 1000);
            iVar.a(jSONObject.optInt("bg", 1));
            int iOptInt = jSONObject.optInt("md");
            if (iOptInt > 0) {
                iOptInt *= 60000;
            }
            iVar.g(iOptInt);
            iVar.a(jSONObject.optInt("de") * 60000);
            iVar.c(jSONObject.optInt("scc"));
            return iVar;
        } catch (Throwable th) {
            a.a("ServerConfigManager", "createConfigFromJson throwable=" + th);
            return iVar;
        }
    }

    @Override // cn.jiguang.commons.p004f.e
    public cn.jiguang.commons.x.c a(String str, JSONObject jSONObject) {
        try {
            cn.jiguang.commons.x.c cVar = new cn.jiguang.commons.x.c(str);
            cVar.a("Content-Type", "text/plain");
            cVar.a("Accept", "application/json");
            cVar.a("Charset", "UTF-8");
            String strA = z.a(jSONObject.toString().getBytes(), d.a, d.c);
            a.a("ServerConfigManager", "encryptStr:" + strA + ", paramJson: " + jSONObject);
            cVar.a(strA);
            cVar.a(15000);
            cVar.c(15000);
            return cVar;
        } catch (Throwable th) {
            a.c("ServerConfigManager", "error creating http request:" + th.getMessage());
            return null;
        }
    }

    @Override // cn.jiguang.commons.p004f.e
    public /* synthetic */ Object a(String str) {
        return c(str);
    }

    public i a(int i) {
        if (!c(i)) {
            a.f("ServerConfigManager", "invalid config id:" + i);
            return null;
        }
        cn.jiguang.commons.p001c.n nVar = (cn.jiguang.commons.p001c.n) this.d.get();
        if (nVar == null) {
            return null;
        }
        i iVar = (i) nVar.c().get(Integer.valueOf(i));
        a(i, iVar != null);
        return iVar;
    }

    private void a(int i, boolean z) {
        if (z) {
            return;
        }
        a.f("ServerConfigManager", "config not found: " + i);
    }

    public boolean a(cn.jiguang.commons.p001c.n nVar) {
        return (nVar == null || nVar.c() == null) ? false : true;
    }

    @Override // cn.jiguang.commons.p004f.e
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return a((cn.jiguang.commons.p001c.n) obj);
    }
}

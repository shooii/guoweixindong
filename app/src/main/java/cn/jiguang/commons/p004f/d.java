package cn.jiguang.commons.p004f;

import android.text.TextUtils;
import cn.jiguang.commons.L.a;
import cn.jiguang.commons.L.ac;
import cn.jiguang.commons.L.ad;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.L.n;
import cn.jiguang.commons.L.u;
import cn.jiguang.commons.L.z;
import cn.jiguang.commons.p000a.d$a;
import cn.jiguang.commons.p000a.d$c;
import cn.jiguang.commons.p005g.l;
import cn.jiguang.commons.p005g.p;
import cn.jiguang.commons.x.c;
import cn.jiguang.commons.x.e;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.amap.api.services.core.AMapException;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    private static final String a = n.c(new byte[]{88, 84, 109, 120, 101, Command.COMMAND_AUTO_ANSWER, Command.INFO_BASS_ENGINE_VALUE, 15, 122, 109, Command.COMMAND_WORK_MODE, 116, 7, Command.INFO_ALL_EQ_SETTINGS, 125, 61, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 106, 96, Command.COMMAND_LE_AUDIO_BIS_SELECT, 114, 94, 15, 110, 97, 57, 104, 82, Command.INFO_ANC_GAIN_NUM, Command.COMMAND_CLEAR_PAIR_RECORD, 112, 101});
    private static final String c = n.c(new byte[]{121, 68, 84, 105, 123, Command.COMMAND_ANC_MODE, 62, Command.INFO_BASS_ENGINE_VALUE, 67, 124, Command.COMMAND_OPUS_STATE, 115, Command.COMMAND_IN_EAR_DETECT, 5, 68, Command.COMMAND_ANC_MODE, Command.COMMAND_WORK_MODE, 127, 97, 70, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120, 62, 71, 73, Command.COMMAND_BASS_ENGINE, 113, 116, 34, 6, 88, 106});
    private static int d = 0;
    private static String e = "";
    private static String f = "";
    private static long g = 0;
    private static long h = 0;
    private static long i = 43200;
    private static long j = 172800;
    private static final d$c k = new d$c();
    private static final LinkedList l = new LinkedList();

    static {
        k();
    }

    private d() {
    }

    public static void a(String str, boolean z) {
        File[] fileArrListFiles;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        File file = new File(h.a().getFilesDir(), str);
        try {
            if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                a(fileArrListFiles, sb, z);
                String string = sb.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                if (z) {
                    e = string;
                }
                m.c(d$a.c, z.c(string, d$c.d));
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ int c(int i2) {
        d = i2;
        return i2;
    }

    private static c d(String str) {
        c cVar = new c(str);
        cVar.a("Content-Type", "text/plain");
        cVar.a("Accept", "application/json");
        cVar.a("Charset", "UTF-8");
        return cVar;
    }

    public static HashMap e(String str) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        HashMap map = new HashMap();
        int i7 = 0;
        try {
            if (TextUtils.isEmpty(str)) {
                return map;
            }
            i6 = 0;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            for (String str2 : str.split("&&")) {
                try {
                    i6++;
                    String[] strArrSplit = str2.split("&");
                    if (strArrSplit.length < 2) {
                        i2++;
                    } else {
                        String str3 = strArrSplit[0];
                        String str4 = strArrSplit[1];
                        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                            i3++;
                        } else if (a.c(str4)) {
                            if (map.containsKey(str4)) {
                                i5++;
                            }
                            map.put(str4, Arrays.asList(str3.split("@")));
                        } else {
                            i4++;
                        }
                    }
                } catch (Throwable unused) {
                    i7 = i6;
                }
            }
            cn.jiguang.commons.w.a.a("ActiveConfigManager", "parse pkg: t=" + i6 + ", r=" + map.size() + ", sf=" + i2 + ", se=" + i3 + ", sni=" + i4 + ", d=" + i5);
            return map;
        } catch (Throwable unused2) {
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
        }
        i6 = i7;
        cn.jiguang.commons.w.a.a("ActiveConfigManager", "parse pkg: t=" + i6 + ", r=" + map.size() + ", sf=" + i2 + ", se=" + i3 + ", sni=" + i4 + ", d=" + i5);
        return map;
    }

    private static JSONObject f(String str) {
        JSONObject jSONObjectOptJSONObject;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(ad.a(str, true));
            cn.jiguang.commons.w.a.a("ActiveConfigManager", "acf map cf: " + jSONObject);
            if (jSONObject.optInt(JThirdPlatFormInterface.KEY_CODE) == 2000 && (jSONObjectOptJSONObject = jSONObject.optJSONObject(JThirdPlatFormInterface.KEY_DATA)) != null) {
                return jSONObjectOptJSONObject;
            }
            return null;
        } catch (Throwable unused) {
        }
    }

    public static synchronized String g() {
        if (!TextUtils.isEmpty(e)) {
            return e;
        }
        String strJ = m.j(d$a.c);
        if (!TextUtils.isEmpty(strJ)) {
            e = z.a(strJ, d$c.d);
        }
        if (!TextUtils.isEmpty(e)) {
            a("al", true);
        }
        return e;
    }

    public static d h() {
        return d$b.a();
    }

    private static String i() {
        return (TextUtils.isEmpty(f) || "null".equalsIgnoreCase(f)) ? "" : f;
    }

    private static void j() {
        ac acVarA = ac.a();
        g = acVarA.a("last_time", 0L);
        h = acVarA.a("last_all_time", 0L);
        f = acVarA.a("sign", "");
        d = acVarA.a("al_idx", 0);
        i = acVarA.a("req_gap", 43200L);
        j = acVarA.a("t_interval", 172800L);
    }

    private static void k() {
        LinkedList linkedList = l;
        linkedList.clear();
        linkedList.add(a);
        linkedList.add(c);
    }

    private static boolean l() {
        String str;
        List listC = cn.jiguang.commons.p005g.n.a().c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, false);
        if (listC != null && !listC.isEmpty()) {
            str = " al sz >0,not need req";
        } else {
            if (!l.a().a(1110) || !u.j()) {
                cn.jiguang.commons.w.a.a("ActiveConfigManager", "need req");
                return true;
            }
            str = " app list file sz >0,not need req";
        }
        cn.jiguang.commons.w.a.a("ActiveConfigManager", str);
        return false;
    }

    private static String m() {
        JSONObject jSONObjectA;
        try {
            String strD = p.e().d();
            long jL = p.e().l();
            if (TextUtils.isEmpty(strD) || jL == 0 || (jSONObjectA = a(strD, jL)) == null) {
                return null;
            }
            return a(jSONObjectA);
        } catch (Throwable unused) {
            return null;
        }
    }

    private static void o() {
        ac acVarA = ac.a();
        acVarA.c("last_time", g);
        acVarA.c("sign", f);
        acVarA.c("al_idx", d);
        acVarA.c("req_gap", i);
        acVarA.c("t_interval", j);
    }

    public void n() {
        j();
        if (cn.jiguang.commons.y.a.a("ActiveConfigManager", g, i * 1000) && !cn.jiguang.commons.y.a.a("ActiveConfigManager", g, i * 1000, new d$a(this))) {
            cn.jiguang.commons.C.a.c().a(k, 3000L);
        }
    }

    public static /* synthetic */ long c(long j2) {
        g = j2;
        return j2;
    }

    public /* synthetic */ d(d$a d_a) {
        this();
    }

    public static /* synthetic */ d$c c() {
        return k;
    }

    public static /* synthetic */ String c(String str) {
        f = str;
        return str;
    }

    public static /* synthetic */ long d(long j2) {
        i = j2;
        return j2;
    }

    private static String d(int i2) {
        return "afm_" + i2 + ".cache";
    }

    public static /* synthetic */ boolean d() {
        return l();
    }

    public static /* synthetic */ int f() {
        return d;
    }

    public static /* synthetic */ String a(int i2) {
        return d(i2);
    }

    private static String a(JSONObject jSONObject) {
        String strC = ad.c(jSONObject.toString(), true);
        Iterator it = l.iterator();
        while (it.hasNext()) {
            try {
                c cVarD = d((String) it.next());
                cVarD.a(strC);
                cn.jiguang.commons.x.d dVarE = e.e(cVarD);
                if (a(dVarE)) {
                    return dVarE.a();
                }
                continue;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static /* synthetic */ JSONObject a(String str) {
        return f(str);
    }

    private static JSONObject a(String str, long j2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", str);
            jSONObject.put("uid", j2);
            jSONObject.put("sign", i());
            jSONObject.put("al", "");
            jSONObject.put("ver", 1);
            jSONObject.put("al_idx", d);
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ void a() {
        o();
    }

    public static /* synthetic */ long a(long j2) {
        j = j2;
        return j2;
    }

    private static void a(File[] fileArr, StringBuilder sb, boolean z) {
        for (int i2 = 0; i2 < fileArr.length; i2++) {
            File file = fileArr[i2];
            if (file.exists() && file.isFile()) {
                String strG = m.g(file);
                if (!TextUtils.isEmpty(strG)) {
                    String strA = z.a(strG, d$c.d);
                    if (!TextUtils.isEmpty(strA) && z) {
                        sb.append(strA);
                        if (i2 < fileArr.length - 1) {
                            sb.append("&&");
                        }
                    }
                }
            }
        }
    }

    private static boolean a(cn.jiguang.commons.x.d dVar) {
        return (dVar == null || dVar.d() != 200 || TextUtils.isEmpty(dVar.a())) ? false : true;
    }

    public static /* synthetic */ String e() {
        return m();
    }
}

package cn.jiguang.commons.z;

import android.content.SharedPreferences;
import android.text.TextUtils;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.L.n;
import cn.jiguang.commons.p005g.p;
import cn.jiguang.internal.Hr;
import cn.jpush.android.local.JPushConstants;
import com.bluetrum.devicemanager.cmd.Command;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class e {
    public static final String a = n.c(new byte[]{99, 97, 102, 78, 93, 127, 106});
    public static final String c = n.c(new byte[]{70, 124, 87, 123, 78, 67});
    public static final String d = n.c(new byte[]{108, 78, 92});
    public static final String e = n.c(new byte[]{101, 78, 85});
    public static final String f = n.c(new byte[]{99, 78, 84});
    public static final String g = n.c(new byte[]{127, 85, 69, 125, 87, 100, 116, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 79, 107, 124, 73, 125, 95, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 125});
    private static AtomicReference h = new AtomicReference();
    public static final String i = n.c(new byte[]{126, 101, 68, 80, 106, 50, 57, 62, 81, 86, 120, 100, 121, 127, 30, 74, 105, 125, 101, 121, 30, 67, 119, Command.COMMAND_DEVICE_INFO, 114, 120, 67, 84, Command.COMMAND_BASS_ENGINE, 98, 99, 101, 89, 76, 106, Command.COMMAND_WORK_MODE, 102, 100, 82, 76, 112, 107, Command.COMMAND_LE_AUDIO_BIS_SELECT, 118, 74});

    public static String a(cn.jiguang.commons.x.d dVar) {
        if (dVar != null && dVar.e() != null) {
            Map mapE = dVar.e();
            String[] strArr = {a.d, a.e, a.f, a.g};
            for (Map$Entry map$Entry : mapE.entrySet()) {
                String str = (String) map$Entry.getKey();
                if (!TextUtils.isEmpty(str)) {
                    for (int i2 = 0; i2 < 4; i2++) {
                        if (str.equalsIgnoreCase(strArr[i2])) {
                            String str2 = (String) map$Entry.getValue();
                            if (!TextUtils.isEmpty(str2)) {
                                cn.jiguang.commons.w.a.a("JSM", "m d f h " + str + ": " + str2);
                                return str2;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    public static cn.jiguang.commons.x.d c(String str, String str2) {
        String str3;
        String str4;
        int i2 = 0;
        while (i2 < 3) {
            cn.jiguang.commons.x.c cVar = new cn.jiguang.commons.x.c(str);
            cVar.c(str2);
            cVar.a(false);
            try {
                String strD = p.e().d();
                long jL = p.e().l();
                if (!TextUtils.isEmpty(strD)) {
                    cVar.a(a.a, strD);
                }
                cVar.a(a.c, String.valueOf(jL));
            } catch (Throwable th) {
                cn.jiguang.commons.w.a.f("JSM", "s hs error: " + th.getMessage());
            }
            cn.jiguang.commons.x.d dVarA = cn.jiguang.commons.x.e.a(cVar);
            int iD = dVarA.d();
            if (!a(iD)) {
                return dVarA;
            }
            String str5 = dVarA.e() != null ? (String) dVarA.e().get("Location") : null;
            if (TextUtils.isEmpty(str5)) {
                cn.jiguang.commons.w.a.f("JSM", "redirect without location: " + iD);
                str3 = "redirect failed: no location header";
            } else {
                String strA = a(str5, str);
                if (strA == null) {
                    cn.jiguang.commons.w.a.f("JSM", "parse redirect url failed");
                    str3 = "redirect failed: invalid location";
                } else {
                    i2++;
                    cn.jiguang.commons.w.a.a("JSM", String.format("s r %d: %s -> %s", Integer.valueOf(i2), str, strA));
                    if (iD == 303) {
                        str4 = "GET";
                    } else {
                        str4 = "HEAD";
                        if (str2.equals("HEAD")) {
                        }
                        str = strA;
                    }
                    str2 = str4;
                    str = strA;
                }
            }
            dVarA.a(str3);
            return dVarA;
        }
        cn.jiguang.commons.w.a.f("JSM", "too many r: 3");
        cn.jiguang.commons.x.d dVar = new cn.jiguang.commons.x.d(str);
        dVar.a(-1);
        dVar.a("too many redirects, max 3 exceeded");
        return dVar;
    }

    public static void d(String str) {
        e().edit().putString(c, str).apply();
    }

    private static SharedPreferences e() {
        if (h.get() == null) {
            h.set(h.a().getSharedPreferences("cn.jiguang.prefs", 0));
        }
        return (SharedPreferences) h.get();
    }

    public static String f() {
        try {
            String strC = c();
            if (!TextUtils.isEmpty(strC)) {
                String strA = a(strC);
                if (!TextUtils.isEmpty(strA)) {
                    return strA;
                }
            }
        } catch (Throwable unused) {
        }
        return i;
    }

    public static String g() {
        return e().getString(a, "");
    }

    public static boolean h() {
        return e().getBoolean(g, false);
    }

    public static boolean i() {
        return e().getBoolean(f, false);
    }

    public static void j() {
        c(true);
    }

    public static String d() {
        return e().getString(c, "");
    }

    public static void d(boolean z) {
        e().edit().putBoolean(f, z).apply();
    }

    public static void e(String str) {
        e().edit().putString(a, str).apply();
    }

    public static Hr a(String str, String str2, Map map, byte[] bArr) {
        cn.jiguang.commons.x.c cVar = new cn.jiguang.commons.x.c(str2);
        cVar.c(str);
        if (bArr != null) {
            cVar.a(bArr);
        }
        if (map != null) {
            cVar.a(map);
        }
        cn.jiguang.commons.x.d dVarA = cn.jiguang.commons.x.e.a(cVar);
        if (dVarA == null) {
            return null;
        }
        byte[] bArrC = dVarA.c();
        if (bArrC == null) {
            bArrC = new byte[0];
        }
        Map mapE = dVarA.e();
        if (mapE == null) {
            mapE = new HashMap();
        }
        return new Hr(dVarA.d(), mapE, bArrC);
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            charArray[i2] = (char) (charArray[i2] ^ 2000);
        }
        return new String(charArray);
    }

    private static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith(JPushConstants.HTTP_PRE) || str.startsWith(JPushConstants.HTTPS_PRE)) {
            return str;
        }
        try {
            return new URL(new URL(str2), str).toString();
        } catch (Exception e2) {
            cn.jiguang.commons.w.a.f("JSM", "parse redirect url failed: " + e2.getMessage());
            return null;
        }
    }

    public static void a() {
        c(false);
    }

    public static void a(boolean z) {
        e().edit().putBoolean(e, z).apply();
    }

    private static boolean a(int i2) {
        return i2 == 301 || i2 == 302 || i2 == 303 || i2 == 307 || i2 == 308;
    }

    public static String c() {
        return e().getString(d, "");
    }

    public static void c(String str) {
        e().edit().putString(d, str).apply();
    }

    public static void c(boolean z) {
        e().edit().putBoolean(g, z).apply();
    }
}

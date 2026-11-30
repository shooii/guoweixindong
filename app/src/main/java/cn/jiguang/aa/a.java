package cn.jiguang.aa;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.av.k;
import cn.jiguang.e.b;
import cn.jiguang.w.f;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    public static final String e;
    public static final String f;
    public static final String g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static String l;
    public static int m;
    public static String n;
    public static int o;
    private static final LinkedHashMap<String, Integer> p;
    private static final LinkedHashMap<String, Integer> q;
    private static final LinkedHashMap<String, Integer> r;
    private static final LinkedHashMap<String, Integer> s;
    private static String t;
    private static String u;
    private static String v;
    private static String w;

    static {
        LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
        p = linkedHashMap;
        String strB = k.b(new byte[]{98, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        a = strB;
        String strB2 = k.b(new byte[]{83, 112, 123, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 106, 96, Command.COMMAND_LE_AUDIO_BIS_SELECT, 120, 95});
        b = strB2;
        String strB3 = k.b(new byte[]{85, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 106, 113, 98, 126, 93, 69, 106, 123, 119, 118, 85, 14, 122, 103, 123});
        c = strB3;
        String strB4 = k.b(new byte[]{67, 73, 106, Command.COMMAND_WORK_MODE, 127, 97, 70, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, 98, 102, 100, 67, 72, Command.COMMAND_LE_AUDIO_BIS_STATUS, 107, 120});
        d = strB4;
        linkedHashMap.put(strB, 19000);
        linkedHashMap.put(strB2, 19000);
        linkedHashMap.put(strB3, 19000);
        linkedHashMap.put(strB4, 19000);
        String strB5 = k.b(new byte[]{Command.COMMAND_DEVICE_INFO, 32, 5, 14, Command.COMMAND_NOTIFY, 58, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_GESTURE_DISABLED, 1, 25, Command.COMMAND_FIND_DEVICE, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_DEVICE_INFO, Command.COMMAND_IN_EAR_DETECT, 9});
        e = strB5;
        String strB6 = k.b(new byte[]{Command.COMMAND_NOTIFY, 57, Command.COMMAND_WORK_MODE, Command.COMMAND_GESTURE_DISABLED, 4, Command.INFO_ALL_EQ_SETTINGS, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_RECORD_STATE, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_GESTURE_DISABLED, 2, 18, Command.COMMAND_CLEAR_PAIR_RECORD});
        f = strB6;
        String strB7 = k.b(new byte[]{Command.COMMAND_NOTIFY, 58, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_GESTURE_DISABLED, 4, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, 57, 32, Command.COMMAND_GESTURE_DISABLED, 2, Command.INFO_TRANSPARENCY_GAIN_NUM, Command.COMMAND_AUTO_ANSWER});
        g = strB7;
        String strB8 = k.b(new byte[]{Command.COMMAND_NOTIFY, 58, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_GESTURE_DISABLED, 4, 22, Command.COMMAND_LE_AUDIO_BIS_STATUS, Command.COMMAND_ANC_GAIN, 34, Command.COMMAND_GESTURE_DISABLED, 1, Command.INFO_FW_CHECKSUM, 33});
        h = strB8;
        LinkedHashMap<String, Integer> linkedHashMap2 = new LinkedHashMap<>();
        q = linkedHashMap2;
        try {
            linkedHashMap2.put(strB5, 19000);
            linkedHashMap2.put(strB6, 19000);
            linkedHashMap2.put(strB7, 19000);
            linkedHashMap2.put(strB8, 19000);
        } catch (Throwable unused) {
        }
        i = k.b(new byte[]{112, 101, 32, Command.COMMAND_WORK_MODE, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        j = k.b(new byte[]{70, 97, 123, Command.COMMAND_DEVICE_INFO, 4, 14, 70, 124, 117, 97, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        k = k.b(new byte[]{70, 120, 101, 120, 67, 14, 70, 125, 114, 97, 30, 74, 105, 125, 101, 121, 30, 67, 119});
        r = new LinkedHashMap<>();
        s = new LinkedHashMap<>();
        t = "";
        u = "";
        v = "";
        w = "";
    }

    public static void a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            f.i("HostConfig", "conn info was empty");
            return;
        }
        f.c("HostConfig", "get conn info=" + str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("srv");
            f.c("HostConfig", "save srvHost:" + strOptString);
            if (!TextUtils.isEmpty(strOptString)) {
                b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aI().a(strOptString)});
            }
            String strOptString2 = jSONObject.optString("conn");
            f.c("HostConfig", "save connHost:" + strOptString2);
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            b.a(context, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.aH().a(strOptString2)});
        } catch (Throwable unused) {
        }
    }

    public static String b(Context context) {
        if (JCoreManager.isTestEnv() && !TextUtils.isEmpty(u)) {
            return u;
        }
        String str = (String) b.b(context, cn.jiguang.e.a.aI());
        return !TextUtils.isEmpty(str) ? str : j;
    }

    public static String c() {
        return (!JCoreManager.isTestEnv() || TextUtils.isEmpty(v)) ? k : v;
    }

    public static String d() {
        return (!JCoreManager.isTestEnv() || TextUtils.isEmpty(w)) ? "" : w;
    }

    public static LinkedHashMap<String, Integer> b() {
        if (JCoreManager.isTestEnv()) {
            LinkedHashMap<String, Integer> linkedHashMap = s;
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return q;
    }

    public static LinkedHashMap<String, Integer> a() {
        if (JCoreManager.isTestEnv()) {
            LinkedHashMap<String, Integer> linkedHashMap = r;
            if (!linkedHashMap.isEmpty()) {
                return linkedHashMap;
            }
        }
        return p;
    }

    public static String a(Context context) {
        if (JCoreManager.isTestEnv() && !TextUtils.isEmpty(t)) {
            return t;
        }
        String str = (String) b.b(context, cn.jiguang.e.a.aH());
        return !TextUtils.isEmpty(str) ? str : i;
    }
}

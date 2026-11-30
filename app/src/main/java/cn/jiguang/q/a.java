package cn.jiguang.q;

import android.content.Context;
import android.os.Bundle;
import cn.jiguang.u.e;
import cn.jiguang.u.f;
import cn.jiguang.u.j;
import cn.jpush.android.api.JThirdPlatFormInterface;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.File;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    public static final String a;
    public static final String b;
    public static final String c;
    public static final String d;
    private static Map<Integer, Bundle> e = new ConcurrentHashMap();

    static {
        a();
        a = cn.jiguang.s.a.b(new byte[]{67, 119, Command.COMMAND_IN_EAR_DETECT, 102, Command.COMMAND_GESTURE_DISABLED, 90, 73, 126, 125, 119, 127, 87, 14, 83, 75, 121, 99, 85, 104, 124, 100, 102, 116, 66});
        b = cn.jiguang.s.a.b(new byte[]{117, 127, 30, 74, 112, 111, 99, 112, 94, 71, Command.COMMAND_LE_AUDIO_BIS_STATUS, 97, 120, 101, 85, 82, 119, 105, 122, Command.COMMAND_GESTURE_DISABLED, 122, 99, 118, 122, 115, 88, 94, 84, 124, 122, 120, 112, 92, 104, 124, 100, 102, 116, 66});
        c = cn.jiguang.s.a.b(new byte[]{122, 102, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, 89, 71, 108, 105, 120, 118, 30, 73, 119, 124, 115, 99, 94, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 117, Command.COMMAND_IN_EAR_DETECT, 92, 82, 95, 82, 124, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 115, 125, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 69, 107, 73, 117, 101, 89, 79, 119});
        d = cn.jiguang.s.a.b(new byte[]{83, 78, Command.COMMAND_LE_AUDIO_BIS_STATUS, 120, Command.COMMAND_LE_AUDIO_BIS_SELECT, 123, 89, 71, 108, 105, 120, 118, 30, 106, 90, 103, 100, 116, 115, 76, 120, 123, 101, 93, 95, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 125, 109, 100});
    }

    private static void a() {
        try {
            cn.jiguang.t.b.b("PH", "[loadPinfo]");
            e.putAll(f.a());
            Bundle bundle = new Bundle();
            bundle.putInt("pid", 1);
            bundle.putString(JThirdPlatFormInterface.KEY_CODE, f.b() + "");
            bundle.putString("ic", j.a("Y24ucC5qaWd1YW5nLkpDb3JlSGVscGVy"));
            Class<?> cls = Class.forName(j.a("Y24uamlndWFuZy5pbnRlcm5hbC5KQ29yZUludGVybmFsSGVscGVy"));
            bundle.putString("if", cls.getCanonicalName());
            for (Field field : cls.getDeclaredFields()) {
                if (field.getType().getCanonicalName().equals(j.a("Y24uamlndWFuZy5pbnRlcm5hbC5KQ29yZUhlbHBlckFjdGlvbg"))) {
                    cn.jiguang.t.b.b("PH", "find filed name:" + field.getName());
                    bundle.putString("iff", field.getName());
                    break;
                }
            }
            bundle.putString("dc", j.a("Y24ucC5qaWd1YW5nLkpDb3JlQ2xhc3NMb2FkZXI"));
            e.put(1, bundle);
            cn.jiguang.t.b.b("PH", "[loadPinfo] end:" + e);
        } catch (Throwable unused) {
        }
    }

    public static cn.jiguang.r.c b(Context context, int i) {
        return cn.jiguang.r.c.a(e.a(context, i, "use"));
    }

    public static File a(Context context, cn.jiguang.r.c cVar, boolean z) {
        if (cVar == null) {
            return null;
        }
        try {
            File fileA = b.a(context, cVar.s, cVar.m, cVar.o);
            cn.jiguang.t.b.b("PH", "pF:" + fileA);
            if (b.a(fileA, cVar, z)) {
                return fileA;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.t.b.b("PH", "gIF error:" + th.getMessage());
        }
    }

    public static String a(int i, int i2) {
        String str;
        if (i2 == 0) {
            str = "ic";
        } else if (i2 == 1) {
            str = "if";
        } else if (i2 == 2) {
            str = "iff";
        } else if (i2 == 3) {
            str = "dc";
        } else {
            if (i2 != 4) {
                cn.jiguang.t.b.e("PH", "unkown type:" + i2);
                return "";
            }
            str = JThirdPlatFormInterface.KEY_CODE;
        }
        return e.containsKey(Integer.valueOf(i)) ? e.get(Integer.valueOf(i)).getString(str) : "";
    }

    public static File a(Context context, int i) {
        try {
            return a(context, b(context, i), true);
        } catch (Throwable th) {
            cn.jiguang.t.b.e("PH", "getIIf error:" + th.getMessage());
            return null;
        }
    }

    public static void a(Context context, int i, String str, boolean z) {
        e.a(context, i, "use", str, z);
    }

    public static void a(Context context, cn.jiguang.r.c cVar) {
        try {
            cn.jiguang.t.b.b("PH", "clearPlugin...");
            e.a(context, cVar.m, "use", "", false);
            File fileA = b.a(context, cVar.s, cVar.m, cVar.o);
            if (fileA.exists()) {
                fileA.delete();
            }
        } catch (Throwable unused) {
        }
    }
}

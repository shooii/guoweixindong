package cn.jiguang.u;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences$Editor;
import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    public static final String a = cn.jiguang.s.a.b(new byte[]{Command.COMMAND_GESTURE_DISABLED, 85, 88, 109, 75, 121, 127, 86, 73, 126});
    public static final String b = cn.jiguang.s.a.b(new byte[]{116, 72, 84, Command.COMMAND_VOICE_RECOGNITION});
    public static final String c = cn.jiguang.s.a.b(new byte[]{32, 2, 69, Command.COMMAND_BLUETOOTH_NAME, 61, 32, Command.COMMAND_IN_EAR_DETECT, 87, 25, Command.COMMAND_NOTIFY, 99, Command.COMMAND_WORK_MODE, Command.COMMAND_WORK_MODE, 66, 22, Command.COMMAND_LED_MODE});
    public static final String d = cn.jiguang.s.a.b(new byte[]{33, 1, Command.INFO_FW_CHECKSUM, Command.COMMAND_AUTO_ANSWER, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_WORK_MODE, 33, 4, Command.INFO_FW_CHECKSUM, Command.COMMAND_ANC_MODE, Command.COMMAND_LE_AUDIO_BIS_SELECT, 32, 33, 7, Command.INFO_FW_CHECKSUM, 33});
    public static final String e = cn.jiguang.s.a.b(new byte[]{85, 118, 97, 33, Command.COMMAND_RECORD_STATE, 84, 32, 0, 98, Command.COMMAND_LED_MODE, 73, 85, 85, 116, 18, Command.COMMAND_ANC_MODE});
    private static SharedPreferences f;

    public static void a(Context context, int i, String str, String str2, boolean z) {
        int iA;
        String str3;
        if (z) {
            iA = cn.jiguang.q.c.a().a(context, i);
            cn.jiguang.dy.c.a().a(context, i, iA, cn.jiguang.r.a.j, 0, null);
        } else {
            iA = -1;
        }
        if (f == null) {
            f = context.getSharedPreferences(a, 0);
        }
        try {
            cn.jiguang.t.b.b("JC", "s1:" + str2);
            String strA = i.a(str2.getBytes(), c, d);
            try {
                cn.jiguang.t.b.b("JC", "s2:" + strA);
                str3 = strA;
            } catch (Throwable th) {
                th = th;
                str3 = strA;
                cn.jiguang.t.b.g("JC", "aesEncrypt error , msg :" + th.getMessage());
                if (z) {
                    cn.jiguang.dy.c.a().a(context, i, iA, cn.jiguang.r.a.j, 2, th.getMessage());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            str3 = str2;
        }
        SharedPreferences$Editor sharedPreferences$EditorEdit = f.edit();
        sharedPreferences$EditorEdit.putString(b + str + "-" + i, str3);
        sharedPreferences$EditorEdit.commit();
        if (z) {
            cn.jiguang.dy.c.a().a(context, i, iA, cn.jiguang.r.a.j, 1, null);
            cn.jiguang.dy.c.a().a(context, i, iA, cn.jiguang.r.a.f, 1, null);
        }
    }

    public static String a(Context context, int i, String str) {
        SharedPreferences sharedPreferences = f;
        if (sharedPreferences == null) {
            sharedPreferences = context.getSharedPreferences(a, 0);
            f = sharedPreferences;
        }
        String string = sharedPreferences.getString(b + str + "-" + i, "");
        StringBuilder sb = new StringBuilder("g1:");
        sb.append(string);
        cn.jiguang.t.b.b("JC", sb.toString());
        if (!"".equals(string)) {
            try {
                string = new String(i.a(string, c, d));
            } catch (Exception unused) {
                cn.jiguang.t.b.b("JC", "decrypt plugin failed");
            }
        }
        cn.jiguang.t.b.b("JC", "g2:" + string);
        return string;
    }
}

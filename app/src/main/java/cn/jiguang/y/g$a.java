package cn.jiguang.y;

import android.content.Context;
import cn.jiguang.av.k;
import cn.jiguang.av.t;
import cn.jiguang.av.t$a;
import cn.jiguang.av.x;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$a {
    private static final String a = k.b(new byte[]{92, 118, 75, 110, 77, 97, 72, 120, 107, 118, 82, 95, 107, 90, Command.INFO_FW_CHECKSUM, 90, 73, 71, 72, 121, 107, 118, 82, 95, 107, 90, Command.INFO_FW_CHECKSUM, 93, 73, 71, 114, 116, 113, 126, 73, 83, Command.COMMAND_NOTIFY, 88, 83, Command.COMMAND_BLUETOOTH_NAME, 125, 127, 75, 93, Command.INFO_AUTO_ANSWER, Command.COMMAND_FIND_DEVICE, 57, 83, 122, 121, 114, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 121, 110, 66, 68, 103, 117, 66, 33, 98, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 102, 107, 94, 82, 72, 7, 110, 99, 71, 98, 120, 123, 118, Command.COMMAND_CLEAR_PAIR_RECORD, 57, 95, Command.COMMAND_AUTO_SHUTDOWN, 68, 75, 123, 106, 81, 90, 4, 83, 125, 106, 97, 90, 5, Command.INFO_PRODUCT_COLOR, 122, 92, 114, 125, 122, 111, 109, 66, 96, 93, 101, 118, 111, 99, 71, 103, 120, 87, 122, 114, 98, 92, 92, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 32, 109, 97, Command.COMMAND_NOTIFY, 87, Command.INFO_ANC_FADE_STATUS, Command.COMMAND_FACTORY_RESET});
    private static final String b = k.b(new byte[]{109, 80, 79, 112, 92, 113, Command.INFO_FW_CHECKSUM, 94, 75, 69, 96, 119, 115, 80, 106, Command.COMMAND_WORK_MODE, 85, 97, 101, 91, 73, 71, 68, 113, 97, Command.COMMAND_BLUETOOTH_NAME, 79, 88, 80, 116, 99, 91, 97, 71, 90, 114, 71, 72, 75, 61, 102, 9, 110, 96, 82, Command.COMMAND_IN_EAR_DETECT, 85, 90, 85, 75, 110, 87, 89, 120, 71, 99, 67, 66, 90, 8, 76, 91, 123, 94, Command.COMMAND_NOTIFY, 92, 69, 86, 74, 103, Command.COMMAND_NOTIFY, 87, 106, 86, Command.COMMAND_ANC_GAIN, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 114, 70, 117, 97, 120, 85, 125, 3, 18, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 113, 90, 101, 5, 70, 118, 78, 76, 82, 113, 98, 85, 76, 92, 97, 104, 110, 78, Command.COMMAND_TRANSPARENCY_GAIN, 89, 96, 116, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 83, 99, Command.COMMAND_FACTORY_RESET, Command.COMMAND_GESTURE_SPECIFIC_SCENE, Command.INFO_BASS_ENGINE_VALUE, 108, 94, Command.COMMAND_TRANSPARENCY_GAIN, 93, Command.COMMAND_WORK_MODE, 73, Command.INFO_FW_CHECKSUM, 76, 74, 99, 121, 122, 86, 97, 121, 89, 86, 82, 22, 67, Command.COMMAND_LE_AUDIO_BIS_SELECT, 119, 105, 99, 105, 106, 110, 101, 72, 1, Command.INFO_PRODUCT_COLOR, 73, 68, 84, 101, 2, 76, 78, Command.COMMAND_AUTO_SHUTDOWN, 83, 105, 74, 102, 92, 113, 68, 124, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 76, 94, 125, 33, 66, 79, 73, 62, Command.COMMAND_AUTO_SHUTDOWN, 120, Command.INFO_BASS_ENGINE_VALUE, 17, 119, 109, 82, 71, 69, 66, 80, 106, Command.COMMAND_LED_MODE, 95, 99, 117, 96, 93, 69, 107, 73, 103, 124, 106, 83, 84, 127, 106, 93, Command.COMMAND_GESTURE_SPECIFIC_SCENE, Command.COMMAND_CLEAR_PAIR_RECORD, 62, 113, 107, 122, 122, 82, Command.COMMAND_IN_EAR_DETECT, 97, 105, 93, 73, 71, 80, 114});
    private static final String c = k.b(new byte[]{92, 118, 75, 110, 77, 97, 72, 120, 107, 118, 82, 95, 107, 90, Command.INFO_FW_CHECKSUM, 90, 73, 71, 72, 121, 107, 118, 82, 95, 107, 90, Command.INFO_FW_CHECKSUM, 93, 73, 71, 114, 116, 113, 126, 73, 83, 96, 117, 72, 85, 89, 125, 70, 116, 104, 88, 99, 83, 89, Command.INFO_BASS_ENGINE_VALUE, 78, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 103, 100, 121, 116, 80, 113, 100, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 71, 89, Command.INFO_ANC_GAIN_NUM, 119, 124, 71, Command.COMMAND_DEVICE_INFO, 119, Command.INFO_FW_CHECKSUM, 93, 62, 88, 84, 71, 87, 32, 125, Command.COMMAND_IN_EAR_DETECT, 103, 106, 83, Command.COMMAND_AUTO_ANSWER, 69, 84, 97, 0, 22, 93, 89, 67, 115, 71, 107, 72, 98, 114, 124, 126, 115, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 110, Command.COMMAND_FACTORY_RESET, 80, Command.NOTIFICATION_MULTIPOINT_EVENT, 83, 50, 120, 85, 121, 66, 84, 75, 127, 91, 95, 113, 104, 85, 71, Command.COMMAND_AUTO_SHUTDOWN, Command.COMMAND_LANGUAGE, 97, Command.INFO_ANC_FADE_STATUS, Command.COMMAND_FACTORY_RESET});
    private static final String d = k.b(new byte[]{109, 80, 79, 112, 92, 113, Command.INFO_FW_CHECKSUM, 94, 75, 69, 96, 119, 115, 80, 106, Command.COMMAND_WORK_MODE, 85, 97, 101, 91, 73, 71, 68, 113, 97, Command.COMMAND_BLUETOOTH_NAME, 79, 88, 80, 116, 99, 91, 97, 71, 90, 114, 71, 72, 76, 94, 62, 101, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, Command.COMMAND_LED_MODE, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_LED_MODE, 94, 85, Command.INFO_AUTO_ANSWER, Command.COMMAND_FIND_DEVICE, 57, 115, Command.COMMAND_AUTO_SHUTDOWN, 125, Command.INFO_ALL_EQ_SETTINGS, 117, 66, 88, 123, 66, 83, 87, 105, 70, 33, 127, 108, 67, 76, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 85, 73, 122, 33, 99, 110, 85, 118, 69, 118, Command.COMMAND_DEVICE_INFO, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 104, Command.NOTIFICATION_MULTIPOINT_EVENT, 120, Command.COMMAND_ANC_MODE, 124, Command.COMMAND_FACTORY_RESET, 71, 119, 118, 124, 100, 78, 115, 123, 25, 75, 95, 85, 72, 5, 87, 82, 62, 71, 115, 85, 105, 106, 78, 90, 91, 5, 69, Command.COMMAND_BLUETOOTH_NAME, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, Command.COMMAND_IN_EAR_DETECT, Command.COMMAND_WORK_MODE, 81, 88, Command.COMMAND_BASS_ENGINE, 99, 97, 83, 118, 18, 107, 89, 67, 118, 9, 85, 91, 103, 98, 122, 82, 73, 126, 103, Command.COMMAND_FACTORY_RESET, 95, 119, 86, 112, 101, 103, 94, 68, 105, 84, 112, 66, 96, 104, 67, Command.COMMAND_LED_MODE, 95, 69, 115, 124, 122, 83, 74, 89, 62, 119, 120, 97, 108, 89, 122, 4, Command.INFO_FW_CHECKSUM, 110, 105, 88, 96, 101, 78, 107, 68, 96, Command.COMMAND_AUTO_SHUTDOWN, 73, 25, 73, 124, 99, 102, 74, 114, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 98, 113, 116, 102, 116, 118, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 94, 84, 118, 15, 104, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 89, 97, 105, 93, 73, 71, 80, 114});
    private String e;
    private byte[] f;
    private int g;
    private t$a h;

    public static g$a a(Context context, String str, Set<String> set, boolean z) {
        String str2;
        String str3;
        String str4 = g.b;
        long jF = cn.jiguang.d.a.f(context);
        String strJ = cn.jiguang.d.a.j(context);
        if (z) {
            str2 = a;
            str3 = b;
        } else {
            str2 = c;
            str3 = d;
        }
        t$a t_aA = t$a.a(context, jF + "", strJ, str2, str3, cn.jiguang.ab.c.d(context));
        try {
            byte[] bArrA = t.a(a(str), t_aA.b(), str4, true);
            g$a g_a = new g$a();
            g_a.e = str;
            g_a.h = t_aA;
            g_a.f = bArrA;
            g_a.g = a(set);
            return g_a;
        } catch (Throwable unused) {
            return null;
        }
    }

    public byte[] b() {
        return this.f;
    }

    public int c() {
        return this.g;
    }

    public t$a d() {
        return this.h;
    }

    public String toString() {
        return "ReportData{body=" + Arrays.toString(this.f) + ", type=" + this.g + ", secureKey=" + this.h + '}';
    }

    private static int a(Set<String> set) {
        if (set == null || set.size() != 1) {
            return 0;
        }
        if (set.contains("sc_status")) {
            return 1;
        }
        if (set.contains("scenarios_state")) {
            return 2;
        }
        if (set.contains("android_notification_state")) {
            return 3;
        }
        return set.contains("scenarios_msg") ? 4 : 0;
    }

    public String a() {
        return this.e;
    }

    private static byte[] a(String str) {
        try {
            return x.a(str.getBytes());
        } catch (Throwable th) {
            cn.jiguang.w.f.b("ReportUtils", "Exception in getBytes", th);
            return null;
        }
    }
}

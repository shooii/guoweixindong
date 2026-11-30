package cn.jpush.android.ac;

import android.content.Context;
import cn.jpush.android.helper.JCoreHelper;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.LinkedList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static final String a = new String(new byte[]{73, Command.COMMAND_LE_AUDIO_BIS_STATUS, 77, 85, 90, 88, 67, 80, 90, 87, 82, 70, 90, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 74, 83});
    private static final String b = new String(new byte[]{67, 66, 68, 72, 74, 88, 77, 68, 68, 86, 88, 72, Command.COMMAND_LE_AUDIO_BIS_SELECT, 84, 72, 87});
    private static final String c;
    private static final String d;
    private static LinkedList<String> e;

    static {
        String strB = cn.jpush.android.ad.e.b(new byte[]{96, 98, 101, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 83, Command.COMMAND_AUTO_SHUTDOWN, Command.COMMAND_DEVICE_INFO, 57, 114, 85, Command.INFO_ANC_GAIN_NUM, 124, Command.COMMAND_GESTURE_DISABLED, Command.COMMAND_AUTO_SHUTDOWN, 117, 5, 14, 115, 120, 99, 98, 88, 14, 122, 102, 57, 102, 89, 15, 122, 102, 122});
        c = strB;
        String strB2 = cn.jpush.android.ad.e.b(new byte[]{113, 124, 98, 97, 67, 26, Command.COMMAND_BASS_ENGINE, Command.COMMAND_DEVICE_INFO, 117, 116, 3, 69, Command.COMMAND_LED_MODE, 61, 114, Command.COMMAND_FACTORY_RESET, Command.INFO_ANC_FADE_STATUS, 73, 105, 126, 32, Command.COMMAND_GESTURE_DISABLED, 90, 80, 108, 123, 126, Command.COMMAND_GESTURE_DISABLED, 83, 78, Command.COMMAND_BASS_ENGINE, 127, 127, 62, 83, 78, 117});
        d = strB2;
        LinkedList<String> linkedList = new LinkedList<>();
        e = linkedList;
        linkedList.clear();
        e.add(strB);
        e.add(strB2);
    }

    public static void a(Context context, String str, a aVar) {
        JCoreHelper.normalExecutor(context, null, new b$a(context, str, aVar));
    }

    public static /* synthetic */ String b() {
        return b;
    }

    public static /* synthetic */ LinkedList c() {
        return e;
    }

    public static /* synthetic */ String a() {
        return a;
    }
}

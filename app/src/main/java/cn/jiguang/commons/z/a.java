package cn.jiguang.commons.z;

import android.content.Context;
import cn.jiguang.commons.L.h;
import cn.jiguang.commons.L.n;
import com.bluetrum.devicemanager.cmd.Command;
import java.io.File;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    public static final String a = n.c(new byte[]{80, Command.COMMAND_OPUS_STATE, 80, 96, 112, 82, 77, 79});
    public static final String c = n.c(new byte[]{104, Command.INFO_IS_TWS, 76, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 82});
    public static final String d = n.c(new byte[]{Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, Command.COMMAND_WORK_MODE, 85, 126, 94, 84, 124, 102, 98, Command.COMMAND_RECORD_STATE, 125, 100, Command.COMMAND_ANC_MODE});
    public static final String e = n.c(new byte[]{72, Command.INFO_IS_TWS, 122, 103, 101, Command.COMMAND_RECORD_STATE, 93, 69, 109, 105, Command.COMMAND_OPUS_STATE, 124, 84, Command.INFO_ALL_EQ_SETTINGS, 106, 125, 123});
    public static final String f = n.c(new byte[]{105, Command.INFO_ANC_FADE_STATUS, 67, 118, 123, Command.COMMAND_OPUS_STATE, 124, 85, 84, 120, Command.COMMAND_WORK_MODE, 117, 126, 94, 84, 124, 102, 98, Command.COMMAND_RECORD_STATE, 93, 68, Command.COMMAND_ANC_MODE});
    public static final String g = n.c(new byte[]{105, Command.INFO_ANC_FADE_STATUS, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 116, 114, Command.COMMAND_OPUS_STATE, 124, 85, 84, 120, Command.COMMAND_WORK_MODE, 117, 126, 94, 84, 124, 102, 98, Command.COMMAND_RECORD_STATE, 93, 68, Command.COMMAND_ANC_MODE});
    public static final String h = n.c(new byte[]{76, 112, 106, 124, 100, 68, 73, 117, 123, Command.COMMAND_LE_AUDIO_BIS_SELECT, 98, 95});

    public static String a(Context context, String str) {
        if (context == null) {
            context = h.a();
        }
        File filesDir = context.getFilesDir();
        File file = new File(filesDir, "zl");
        return (file.exists() || file.mkdirs()) ? new File(file, str).getAbsolutePath() : new File(filesDir, str).getAbsolutePath();
    }
}

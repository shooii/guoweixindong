package cn.jiguang.p;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import cn.jiguang.av.k;
import com.bluetrum.devicemanager.cmd.Command;
import java.util.ArrayList;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static final String a = k.b(new byte[]{122, 103, 123, Command.COMMAND_GESTURE_DISABLED, 68, 69, 119, 107, 115, 127, 68, 14, 104, 121, 123, 100, 67, 73, 122});
    private static final String b;
    private static final String c;
    private static final String d;
    private static final String e;
    private static final String f;
    private static final ArrayList<String> g;

    static {
        String strB = k.b(new byte[]{122, 103, 123, Command.COMMAND_GESTURE_DISABLED, 68, 69, 119, 107, 115, 127, 68, 14, 104, 121, 123, 100, 67, 73, 122, Command.COMMAND_IN_EAR_DETECT, 69, 121, 81, 82, 124, 92, 119, 98, 91, 112, 107, 103, 96, 120, 84, 69, 107});
        b = strB;
        String strB2 = k.b(new byte[]{117, 126, 93, 14, 109, 109, 120, 114, 85, 78, 109, Command.COMMAND_IN_EAR_DETECT, 103, 96, 93, 85, 106, 97, 117, Command.COMMAND_GESTURE_DISABLED, 116, 73, 106, 100, 127, 122, 85, 105, 119, 110, 121, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 66, 79, 111, 97, 114, 116, 66});
        c = strB2;
        String strB3 = k.b(new byte[]{114, 95, 77, Command.COMMAND_LE_AUDIO_BIS_STATUS, 124, 115, 127, 83, 69, 119, 124, Command.COMMAND_LE_AUDIO_BIS_SELECT, 96, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 77, 108, 123, 127, 114, 30, 97, 106, 123, 127, 98, 68, 112, 107, 103, 96, 120, 84, 69, 107});
        d = strB3;
        String strB4 = k.b(new byte[]{122, 103, 123, Command.COMMAND_GESTURE_DISABLED, 68, 69, 119, 107, 115, 127, 68, 14, 104, 121, 123, 100, 67, 73, 122, Command.COMMAND_IN_EAR_DETECT, 80, 126, 92, 68, 124, 122, 87, 98, 68, 112, 107, 103, 96, 120, 84, 69, 107});
        e = strB4;
        f = k.b(new byte[]{117, 126, 93, 14, 109, 109, 120, 114, 85, 78, 109, Command.COMMAND_IN_EAR_DETECT, 103, 96, 93, 85, 106, 97, 117, Command.COMMAND_GESTURE_DISABLED, Command.COMMAND_GESTURE_SPECIFIC_SCENE, 69, 107, 110, Command.COMMAND_LE_AUDIO_BIS_SELECT, Command.COMMAND_GESTURE_SPECIFIC_SCENE_REPORT, 85, 82, 127, 103, 100, 124, 81, 78, 122, 109, 84, 80, 83, 84, 112, 126, 127, 101, 73});
        ArrayList<String> arrayList = new ArrayList<>();
        g = arrayList;
        arrayList.add(strB);
        arrayList.add(strB2);
        arrayList.add(strB3);
        arrayList.add(strB4);
    }

    public static boolean a(Context context) {
        try {
            Intent intent = new Intent();
            String str = a;
            intent.setClassName(str, f);
            boolean zA = a.a(context, str, intent, true);
            cn.jiguang.w.f.c("JWakeSpecialHelper", "q has perform b act: " + zA);
            return zA;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JWakeSpecialHelper", "check q has perform b act failed, " + th.getMessage());
            return false;
        }
    }

    private static boolean b(Context context) {
        ArrayList<String> arrayList = g;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            String str = arrayList.get(i);
            i++;
            String str2 = str;
            try {
                if (!str2.startsWith("content://")) {
                    str2 = "content://" + str2;
                }
                Uri uri = Uri.parse(str2);
                cn.jiguang.w.f.c("JWakeSpecialHelper", " provider: " + str2 + ", uri: " + uri);
                if (context.getApplicationContext().getContentResolver().insert(uri, new ContentValues()) != null) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static boolean a(Context context, String str) {
        if (TextUtils.isEmpty(str) || !TextUtils.equals(str, a)) {
            return false;
        }
        return b(context);
    }

    public static boolean b(Context context, String str) {
        if (TextUtils.isEmpty(str) || !TextUtils.equals(str, a)) {
            return true;
        }
        return !a(context);
    }
}

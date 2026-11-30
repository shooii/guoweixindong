package cn.jiguang.v;

import android.os.Bundle;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f {
    public static long a(Bundle bundle) {
        if (bundle == null) {
            return -1L;
        }
        return bundle.getLong("jpush_JMessenger_message_id", -1L);
    }

    public static long b(Bundle bundle) {
        if (bundle == null) {
            return -1L;
        }
        return bundle.getLong("jpush_JMessenger_run_id", -1L);
    }
}

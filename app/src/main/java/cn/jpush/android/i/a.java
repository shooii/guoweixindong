package cn.jpush.android.i;

import android.util.Log;
import cn.jpush.android.f.c;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a {
    public static void a(String str, String str2, boolean z, int i, String str3) {
        try {
            if (c.d || i >= 5) {
                if ((!z || i >= 6) && i >= 3) {
                    if (i == 2) {
                        Log.v("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        return;
                    }
                    if (i == 5) {
                        Log.w("JIGUANG-" + str, "[" + str2 + "] " + str3);
                        return;
                    }
                    if (i != 6) {
                        return;
                    }
                    Log.e("JIGUANG-" + str, "[" + str2 + "] " + str3);
                }
            }
        } catch (Throwable unused) {
        }
    }
}

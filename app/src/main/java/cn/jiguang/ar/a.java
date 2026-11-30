package cn.jiguang.ar;

import android.os.Looper;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class a {
    private static boolean a(long j) {
        return Looper.getMainLooper().getThread().getId() == j;
    }

    public static boolean a(Thread thread) {
        return a(thread.getId());
    }
}

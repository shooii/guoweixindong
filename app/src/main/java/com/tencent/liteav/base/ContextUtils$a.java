package com.tencent.liteav.base;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ContextUtils$a {
    private static SharedPreferences a = ContextUtils.access$000();

    public static /* synthetic */ SharedPreferences a() {
        return a;
    }

    public static /* synthetic */ SharedPreferences a(SharedPreferences sharedPreferences) {
        a = sharedPreferences;
        return sharedPreferences;
    }
}

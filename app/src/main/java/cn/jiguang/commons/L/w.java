package cn.jiguang.commons.L;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build$VERSION;
import android.os.Handler;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class w {
    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler, boolean z) {
        int i = Build$VERSION.SDK_INT;
        Context applicationContext = context.getApplicationContext();
        if (i >= 33) {
            return applicationContext.registerReceiver(broadcastReceiver, intentFilter, str, handler, z ? 2 : 4);
        }
        return applicationContext.registerReceiver(broadcastReceiver, intentFilter, str, handler);
    }

    public static Intent a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, boolean z) {
        int i = Build$VERSION.SDK_INT;
        Context applicationContext = context.getApplicationContext();
        if (i >= 33) {
            return applicationContext.registerReceiver(broadcastReceiver, intentFilter, z ? 2 : 4);
        }
        return applicationContext.registerReceiver(broadcastReceiver, intentFilter);
    }
}

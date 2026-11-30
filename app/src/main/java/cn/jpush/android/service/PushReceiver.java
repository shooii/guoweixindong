package cn.jpush.android.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.v.h;
import cn.jiguang.v.i;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PushReceiver extends BroadcastReceiver {
    private static final String TAG = "PushReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String str;
        try {
            if (h.b()) {
                str = "[key-step]Your sdk is disabled already, no receiver task can be handled.";
            } else if (i.a()) {
                str = "[key-step]Your sdk is limited already, no receiver task can be handled.";
            } else {
                f.c(TAG, "onReceive:" + intent.getAction());
                if (JConstants.isCallInit.get()) {
                    JCoreManager.onEvent(context.getApplicationContext(), intent.getStringExtra("sdktype"), 31, null, null, intent);
                    return;
                }
                str = "please call init";
            }
            f.d(TAG, str);
        } catch (Throwable unused) {
        }
    }
}

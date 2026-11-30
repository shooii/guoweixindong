package cn.jpush.android.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.thirdpush.huawei.a.a;
import cn.jpush.android.thirdpush.huawei.a.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class JPluginPlatformInterface {
    public static final int JPLUGIN_REQUEST_CODE = 10001;
    private static final String TAG = "JPluginPlatformInterface";
    private c pHuaweiPushInterface;

    public JPluginPlatformInterface(Context context) {
        try {
            if (a.i(context)) {
                this.pHuaweiPushInterface = new c(context);
            }
        } catch (Throwable th) {
            Logger.ww(TAG, "new JPluginPlatformInterface failed:" + th);
        }
    }

    public void onStart(Activity activity) {
        c cVar = this.pHuaweiPushInterface;
        if (cVar != null) {
            cVar.a(activity);
        }
    }

    public void onStop(Activity activity) {
        c cVar = this.pHuaweiPushInterface;
        if (cVar != null) {
            cVar.b(activity);
        }
    }

    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
    }
}

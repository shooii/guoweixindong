package com.umeng.analytics.pro;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.umeng.commonsdk.debug.UMRTLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class o$2 implements ComponentCallbacks2 {
    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        UMRTLog.i(UMRTLog.RTLOG_TAG, "onTrimMemory: " + i);
        if (i == 20) {
            o.q();
        } else if (i == 40) {
            o.q();
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}

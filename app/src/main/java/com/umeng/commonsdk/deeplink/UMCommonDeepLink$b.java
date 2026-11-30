package com.umeng.commonsdk.deeplink;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMCommonDeepLink$b {
    final Context a;
    final Handler b;
    final InstallParamsCallback c;
    volatile boolean d = false;

    public UMCommonDeepLink$b(Context context, Handler handler, InstallParamsCallback installParamsCallback) {
        this.a = context;
        this.b = handler;
        this.c = installParamsCallback;
    }
}

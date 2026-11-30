package com.umeng.commonsdk.deeplink;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMCommonDeepLink$3 implements Runnable {
    final /* synthetic */ InstallParamsCallback a;
    final /* synthetic */ Map b;

    public UMCommonDeepLink$3(InstallParamsCallback installParamsCallback, Map map) {
        this.a = installParamsCallback;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.onSuccess(this.b);
        } catch (Throwable unused) {
        }
    }
}

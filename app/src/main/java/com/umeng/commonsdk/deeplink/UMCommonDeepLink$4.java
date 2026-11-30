package com.umeng.commonsdk.deeplink;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class UMCommonDeepLink$4 implements Runnable {
    final /* synthetic */ InstallParamsCallback a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;

    public UMCommonDeepLink$4(InstallParamsCallback installParamsCallback, int i, String str) {
        this.a = installParamsCallback;
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.onFailure(this.b, this.c);
        } catch (Throwable unused) {
        }
    }
}

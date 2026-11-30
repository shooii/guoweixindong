package com.tencent.liteav.base.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CustomHandler$1 implements Runnable {
    final /* synthetic */ CustomHandler a;

    public CustomHandler$1(CustomHandler customHandler) {
        this.a = customHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiteavLog.e(CustomHandler.access$000(this.a), "quit looper failed.");
    }
}

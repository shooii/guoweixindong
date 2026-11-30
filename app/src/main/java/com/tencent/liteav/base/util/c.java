package com.tencent.liteav.base.util;

import android.os.MessageQueue$IdleHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class c implements MessageQueue$IdleHandler {
    private final CustomHandler a;

    private c(CustomHandler customHandler) {
        this.a = customHandler;
    }

    public static MessageQueue$IdleHandler a(CustomHandler customHandler) {
        return new c(customHandler);
    }

    @Override // android.os.MessageQueue$IdleHandler
    public final boolean queueIdle() {
        return CustomHandler.lambda$quitLooper$2(this.a);
    }
}

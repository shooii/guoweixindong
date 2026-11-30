package com.tencent.liteav.base.util;

import android.os.MessageQueue$IdleHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class d implements Runnable {
    private final CustomHandler a;
    private final MessageQueue$IdleHandler b;

    private d(CustomHandler customHandler, MessageQueue$IdleHandler messageQueue$IdleHandler) {
        this.a = customHandler;
        this.b = messageQueue$IdleHandler;
    }

    public static Runnable a(CustomHandler customHandler, MessageQueue$IdleHandler messageQueue$IdleHandler) {
        return new d(customHandler, messageQueue$IdleHandler);
    }

    @Override // java.lang.Runnable
    public final void run() {
        CustomHandler.lambda$quitLooper$3(this.a, this.b);
    }
}

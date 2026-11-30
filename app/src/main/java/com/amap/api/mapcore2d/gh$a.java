package com.amap.api.mapcore2d;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh$a extends Handler {
    final /* synthetic */ gh a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh$a(gh ghVar, Looper looper) {
        super(looper);
        this.a = ghVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        this.a.b();
    }
}

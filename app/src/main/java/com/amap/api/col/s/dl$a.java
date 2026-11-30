package com.amap.api.col.s;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dl$a extends Handler {
    public /* synthetic */ dl$a(Looper looper, byte b) {
        this(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            int i = message.what;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private dl$a(Looper looper) {
        super(looper);
    }

    public dl$a() {
    }
}

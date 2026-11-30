package com.amap.api.col.s;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cf$a extends Handler {
    private final WeakReference<cf> a;

    public cf$a(cf cfVar) {
        this.a = new WeakReference<>(cfVar);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Object obj;
        cf cfVar = this.a.get();
        if (cfVar == null || message == null || (obj = message.obj) == null) {
            return;
        }
        cf.a(cfVar, (String) obj, message.what);
    }

    public cf$a(Looper looper, cf cfVar) {
        super(looper);
        this.a = new WeakReference<>(cfVar);
    }
}

package com.amap.api.mapcore2d;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ev$a extends Handler {
    public /* synthetic */ ev$a(Looper looper, ev$1 ev_1) {
        this(looper);
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            int i = message.what;
            if (i == 0) {
                ((ez) message.obj).b.a();
            } else {
                if (i != 1) {
                    return;
                }
                ez ezVar = (ez) message.obj;
                ezVar.b.a(ezVar.a);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private ev$a(Looper looper) {
        super(looper);
    }

    public ev$a() {
    }
}

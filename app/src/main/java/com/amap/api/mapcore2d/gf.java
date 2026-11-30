package com.amap.api.mapcore2d;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.autonavi.amap.mapcore2d.Inner_3dMap_location;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gf extends Handler {
    gd a;

    public gf(Looper looper, gd gdVar) {
        super(looper);
        this.a = gdVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message.what != 1) {
            return;
        }
        try {
            gd gdVar = this.a;
            if (gdVar != null) {
                gdVar.a((Inner_3dMap_location) message.obj);
            }
        } catch (Throwable th) {
            gu.a(th, "ClientResultHandler", "RESULT_LOCATION_FINISH");
        }
    }

    public gf(gd gdVar) {
        this.a = gdVar;
    }
}

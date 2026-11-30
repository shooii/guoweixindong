package com.amap.api.col.s;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class s$a extends Handler {
    String a;
    final /* synthetic */ s b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s$a(s sVar, Looper looper) {
        super(looper);
        this.b = sVar;
        this.a = "handleMessage";
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (message != null && message.what == 3) {
            try {
                t tVar = (t) message.obj;
                if (tVar == null) {
                    tVar = new t(false, false);
                }
                cs.a(s.a(), i.a(tVar.a()));
                s.a = i.a(tVar.a());
            } catch (Throwable th) {
                j.a(th, "ManifestConfig", this.a);
            }
        }
    }
}

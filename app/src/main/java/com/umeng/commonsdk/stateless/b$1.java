package com.umeng.commonsdk.stateless;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$1 extends Handler {
    final /* synthetic */ b a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$1(b bVar, Looper looper) {
        super(looper);
        this.a = bVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (i != 512) {
            switch (i) {
                case b.a /* 273 */:
                    b.e();
                    return;
                case 274:
                    b.f();
                    return;
                case 275:
                    b.g();
                    break;
                default:
                    return;
            }
        }
        b.h();
    }
}

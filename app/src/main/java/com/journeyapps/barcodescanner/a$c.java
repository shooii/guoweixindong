package com.journeyapps.barcodescanner;

import android.os.Handler$Callback;
import android.os.Message;
import defpackage.g14;
import defpackage.xi4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$c implements Handler$Callback {
    public final /* synthetic */ a a;

    public a$c(a aVar) {
        this.a = aVar;
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i == g14.j) {
            a.d(this.a, (xi4) message.obj);
            return true;
        }
        if (i != g14.d) {
            if (i != g14.c) {
                return false;
            }
            a.e(this.a).b();
            return false;
        }
        Exception exc = (Exception) message.obj;
        if (!this.a.r()) {
            return false;
        }
        this.a.u();
        a.e(this.a).c(exc);
        return false;
    }
}

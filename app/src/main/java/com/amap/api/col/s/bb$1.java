package com.amap.api.col.s;

import android.os.Message;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bb$1 implements Runnable {
    final /* synthetic */ bb a;

    public bb$1(bb bbVar) {
        this.a = bbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        try {
            try {
                messageObtainMessage.arg1 = 3;
                messageObtainMessage.what = 1000;
                u$a u_a = new u$a();
                messageObtainMessage.obj = u_a;
                u_a.b = bb.a(this.a);
                u_a.a = this.a.searchBusLine();
            } catch (AMapException e) {
                messageObtainMessage.what = e.getErrorCode();
            }
        } finally {
            bb.b(this.a).sendMessage(messageObtainMessage);
        }
    }
}

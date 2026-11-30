package com.amap.api.col.s;

import android.os.Message;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bi$1 implements Runnable {
    final /* synthetic */ bi a;

    public bi$1(bi biVar) {
        this.a = biVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = bi.a(this.a).obtainMessage();
        messageObtainMessage.arg1 = 8;
        messageObtainMessage.obj = bi.b(this.a);
        try {
            bi.c(this.a);
            messageObtainMessage.what = 1000;
        } catch (AMapException e) {
            messageObtainMessage.what = e.getErrorCode();
            j.a(e, "NearbySearch", "clearUserInfoAsyn");
        } finally {
            if (bi.a(this.a) != null) {
                bi.a(this.a).sendMessage(messageObtainMessage);
            }
        }
    }
}

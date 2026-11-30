package com.amap.api.col.s;

import android.os.Message;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bi$a extends TimerTask {
    final /* synthetic */ bi a;

    private bi$a(bi biVar) {
        this.a = biVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            if (bi.d(this.a) != null) {
                int iB = bi.b(this.a, bi.d(this.a).OnUploadInfoCallback());
                Message messageObtainMessage = bi.a(this.a).obtainMessage();
                messageObtainMessage.arg1 = 10;
                messageObtainMessage.obj = bi.b(this.a);
                messageObtainMessage.what = iB;
                bi.a(this.a).sendMessage(messageObtainMessage);
            }
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "UpdateDataTask");
        }
    }

    public /* synthetic */ bi$a(bi biVar, byte b) {
        this(biVar);
    }
}

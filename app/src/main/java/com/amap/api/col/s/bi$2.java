package com.amap.api.col.s;

import android.os.Message;
import com.amap.api.services.nearby.UploadInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bi$2 implements Runnable {
    final /* synthetic */ UploadInfo a;
    final /* synthetic */ bi b;

    public bi$2(bi biVar, UploadInfo uploadInfo) {
        this.b = biVar;
        this.a = uploadInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Message messageObtainMessage = bi.a(this.b).obtainMessage();
            messageObtainMessage.arg1 = 10;
            messageObtainMessage.obj = bi.b(this.b);
            messageObtainMessage.what = bi.a(this.b, this.a);
            bi.a(this.b).sendMessage(messageObtainMessage);
        } catch (Throwable th) {
            j.a(th, "NearbySearch", "uploadNearbyInfoAsyn");
        }
    }
}

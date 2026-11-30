package com.amap.api.col.s;

import android.os.Message;
import com.amap.api.services.cloud.CloudSearch$Query;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bd$1 implements Runnable {
    final /* synthetic */ CloudSearch$Query a;
    final /* synthetic */ bd b;

    public bd$1(bd bdVar, CloudSearch$Query cloudSearch$Query) {
        this.b = bdVar;
        this.a = cloudSearch$Query;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.os.Handler] */
    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        try {
            try {
                messageObtainMessage.arg1 = 12;
                messageObtainMessage.what = 700;
                u$d u_d = new u$d();
                u_d.b = bd.a(this.b);
                messageObtainMessage.obj = u_d;
                u_d.a = bd.a(this.b, this.a);
                messageObtainMessage.arg2 = 1000;
            } catch (AMapException e) {
                messageObtainMessage.arg2 = e.getErrorCode();
            }
        } finally {
            bd.b(this.b).sendMessage(messageObtainMessage);
        }
    }
}

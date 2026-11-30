package com.amap.api.col.s;

import android.os.Message;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bd$2 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b;
    final /* synthetic */ bd c;

    public bd$2(bd bdVar, String str, String str2) {
        this.c = bdVar;
        this.a = str;
        this.b = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.os.Handler] */
    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        try {
            try {
                messageObtainMessage.arg1 = 12;
                messageObtainMessage.what = 701;
                u$c u_c = new u$c();
                u_c.b = bd.a(this.c);
                messageObtainMessage.obj = u_c;
                u_c.a = bd.a(this.c, this.a, this.b);
                messageObtainMessage.arg2 = 1000;
            } catch (AMapException e) {
                messageObtainMessage.arg2 = e.getErrorCode();
            }
        } finally {
            bd.b(this.c).sendMessage(messageObtainMessage);
        }
    }
}

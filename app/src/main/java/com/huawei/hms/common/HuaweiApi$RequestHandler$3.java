package com.huawei.hms.common;

import com.huawei.hms.api.ConnectionResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApi$RequestHandler$3 implements Runnable {
    final /* synthetic */ ConnectionResult a;
    final /* synthetic */ HuaweiApi$RequestHandler b;

    public HuaweiApi$RequestHandler$3(HuaweiApi$RequestHandler huaweiApi$RequestHandler, ConnectionResult connectionResult) {
        this.b = huaweiApi$RequestHandler;
        this.a = connectionResult;
    }

    @Override // java.lang.Runnable
    public void run() {
        HuaweiApi$RequestHandler.a(this.b, this.a);
    }
}

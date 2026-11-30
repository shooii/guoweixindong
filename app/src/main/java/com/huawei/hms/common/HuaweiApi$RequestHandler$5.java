package com.huawei.hms.common;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApi$RequestHandler$5 implements Runnable {
    final /* synthetic */ HuaweiApi$RequestHandler a;

    public HuaweiApi$RequestHandler$5(HuaweiApi$RequestHandler huaweiApi$RequestHandler) {
        this.a = huaweiApi$RequestHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        HuaweiApi$RequestHandler.b(this.a);
    }
}

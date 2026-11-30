package com.huawei.hms.common;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApi$RequestHandler$2$1 implements Runnable {
    final /* synthetic */ HuaweiApi$RequestHandler$2 a;

    public HuaweiApi$RequestHandler$2$1(HuaweiApi$RequestHandler$2 huaweiApi$RequestHandler$2) {
        this.a = huaweiApi$RequestHandler$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        HuaweiApi$RequestHandler.d(this.a.c).remove(this.a.a);
    }
}

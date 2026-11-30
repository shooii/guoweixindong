package com.huawei.hms.common.internal;

import com.huawei.hms.common.HuaweiApi$RequestHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RequestManager$1 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ HuaweiApi$RequestHandler b;

    public RequestManager$1(String str, HuaweiApi$RequestHandler huaweiApi$RequestHandler) {
        this.a = str;
        this.b = huaweiApi$RequestHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        RequestManager.a().put(this.a, this.b);
    }
}

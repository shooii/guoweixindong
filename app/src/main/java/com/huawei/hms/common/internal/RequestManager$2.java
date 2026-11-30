package com.huawei.hms.common.internal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RequestManager$2 implements Runnable {
    final /* synthetic */ String a;

    public RequestManager$2(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        RequestManager.a().remove(this.a);
    }
}

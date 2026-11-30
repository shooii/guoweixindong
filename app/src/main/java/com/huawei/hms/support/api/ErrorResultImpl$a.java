package com.huawei.hms.support.api;

import com.huawei.hms.support.api.client.ResultCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ErrorResultImpl$a implements Runnable {
    final /* synthetic */ ResultCallback a;
    final /* synthetic */ ErrorResultImpl b;
    final /* synthetic */ ErrorResultImpl c;

    public ErrorResultImpl$a(ErrorResultImpl errorResultImpl, ResultCallback resultCallback, ErrorResultImpl errorResultImpl2) {
        this.c = errorResultImpl;
        this.a = resultCallback;
        this.b = errorResultImpl2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ResultCallback resultCallback = this.a;
        ErrorResultImpl errorResultImpl = this.c;
        resultCallback.onResult(ErrorResultImpl.a(errorResultImpl, ErrorResultImpl.a(errorResultImpl), this.b));
    }
}

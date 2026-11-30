package com.huawei.hms.support.api.client;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BundleResult {
    private int a;
    private Bundle b;

    public BundleResult(int i, Bundle bundle) {
        this.a = i;
        this.b = bundle;
    }

    public int getResultCode() {
        return this.a;
    }

    public Bundle getRspBody() {
        return this.b;
    }

    public void setResultCode(int i) {
        this.a = i;
    }

    public void setRspBody(Bundle bundle) {
        this.b = bundle;
    }
}

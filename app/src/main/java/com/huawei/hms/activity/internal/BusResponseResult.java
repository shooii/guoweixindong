package com.huawei.hms.activity.internal;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class BusResponseResult {
    private Intent a;
    private int b;

    public int getCode() {
        return this.b;
    }

    public Intent getIntent() {
        return this.a;
    }

    public void setCode(int i) {
        this.b = i;
    }

    public void setIntent(Intent intent) {
        this.a = intent;
    }
}

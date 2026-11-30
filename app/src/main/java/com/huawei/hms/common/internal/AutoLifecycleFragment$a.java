package com.huawei.hms.common.internal;

import com.huawei.hms.api.HuaweiApiClient;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AutoLifecycleFragment$a {
    public final HuaweiApiClient a;
    protected final int b;

    public AutoLifecycleFragment$a(int i, HuaweiApiClient huaweiApiClient) {
        this.a = huaweiApiClient;
        this.b = i;
    }

    public void a() {
        this.a.disconnect();
    }
}

package com.huawei.hms.common.internal;

import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.common.HuaweiApi$RequestHandler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class BaseHmsClient$ConnectionResultWrapper {
    private HuaweiApi$RequestHandler a;
    private ConnectionResult b;

    public BaseHmsClient$ConnectionResultWrapper(HuaweiApi$RequestHandler huaweiApi$RequestHandler, ConnectionResult connectionResult) {
        this.a = huaweiApi$RequestHandler;
        this.b = connectionResult;
    }

    public ConnectionResult getConnectionResult() {
        return this.b;
    }

    public HuaweiApi$RequestHandler getRequest() {
        return this.a;
    }
}

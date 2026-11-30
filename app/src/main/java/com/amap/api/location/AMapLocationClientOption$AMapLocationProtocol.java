package com.amap.api.location;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum AMapLocationClientOption$AMapLocationProtocol {
    HTTP(0),
    HTTPS(1);

    private int a;

    AMapLocationClientOption$AMapLocationProtocol(int i) {
        this.a = i;
    }

    public final int getValue() {
        return this.a;
    }
}

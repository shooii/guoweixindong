package com.tencent.liteav.sdk.common;

import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum HouseBuilder$a {
    PUSHER(1),
    UGC_SIMPLE(2),
    UGC_STANDARD(4),
    PITU_SIMPLE(8),
    PITU(16),
    PLAYER_STANDARD(32),
    PLAYER_MONET(64),
    PLAYER_PREMIUM(bc.d),
    PLAYER_ENTERPRISE(bc.e),
    PLAYER_PROJECTION(512);

    int value;

    HouseBuilder$a(int i) {
        this.value = i;
    }
}

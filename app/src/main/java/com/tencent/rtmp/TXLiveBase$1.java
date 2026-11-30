package com.tencent.rtmp;

import com.tencent.liteav.sdk.common.HouseBuilder$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXLiveBase$1 implements HouseBuilder$b {
    final /* synthetic */ TXLiveBase a;

    public TXLiveBase$1(TXLiveBase tXLiveBase) {
        this.a = tXLiveBase;
    }

    @Override // com.tencent.liteav.sdk.common.HouseBuilder$b
    public final void a(int i, String str) {
        TXLiveBaseListener tXLiveBaseListenerAccess$100 = TXLiveBase.access$100();
        if (tXLiveBaseListenerAccess$100 != null) {
            tXLiveBaseListenerAccess$100.onLicenceLoaded(i, str);
        }
    }
}

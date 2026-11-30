package com.tencent.live2.impl;

import com.tencent.liteav.sdk.common.HouseBuilder$b;
import com.tencent.live2.V2TXLivePremier$V2TXLivePremierObserver;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$1 implements HouseBuilder$b {
    @Override // com.tencent.liteav.sdk.common.HouseBuilder$b
    public final void a(int i, String str) {
        V2TXLivePremier$V2TXLivePremierObserver v2TXLivePremier$V2TXLivePremierObserverB = a.b();
        if (v2TXLivePremier$V2TXLivePremierObserverB != null) {
            v2TXLivePremier$V2TXLivePremierObserverB.onLicenceLoaded(i, str);
        }
    }
}

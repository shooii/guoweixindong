package com.tencent.live2.impl;

import com.tencent.liteav.base.util.LiteavLog$a;
import com.tencent.live2.V2TXLivePremier$V2TXLivePremierObserver;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a$a implements LiteavLog$a {
    volatile V2TXLivePremier$V2TXLivePremierObserver a;

    @Override // com.tencent.liteav.base.util.LiteavLog$a
    public final void a(int i, String str, String str2) {
        V2TXLivePremier$V2TXLivePremierObserver v2TXLivePremier$V2TXLivePremierObserver = this.a;
        if (v2TXLivePremier$V2TXLivePremierObserver != null) {
            v2TXLivePremier$V2TXLivePremierObserver.onLog(i, str2);
        }
    }
}

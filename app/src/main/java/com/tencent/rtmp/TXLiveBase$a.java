package com.tencent.rtmp;

import com.tencent.liteav.base.util.LiteavLog$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXLiveBase$a implements LiteavLog$a {
    private TXLiveBase$a() {
    }

    @Override // com.tencent.liteav.base.util.LiteavLog$a
    public final void a(int i, String str, String str2) {
        TXLiveBaseListener tXLiveBaseListenerAccess$100 = TXLiveBase.access$100();
        if (tXLiveBaseListenerAccess$100 != null) {
            tXLiveBaseListenerAccess$100.onLog(i, str, str2);
        }
    }

    public /* synthetic */ TXLiveBase$a(byte b) {
        this();
    }
}

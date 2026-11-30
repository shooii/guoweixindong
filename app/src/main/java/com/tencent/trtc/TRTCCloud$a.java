package com.tencent.trtc;

import com.tencent.liteav.base.util.LiteavLog$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloud$a implements LiteavLog$a {
    volatile TRTCCloudListener$TRTCLogListener a;

    public TRTCCloud$a() {
        this.a = null;
        this.a = null;
    }

    @Override // com.tencent.liteav.base.util.LiteavLog$a
    public final void a(int i, String str, String str2) {
        TRTCCloudListener$TRTCLogListener tRTCCloudListener$TRTCLogListener = this.a;
        if (tRTCCloudListener$TRTCLogListener != null) {
            tRTCCloudListener$TRTCLogListener.onLog(str2, i, str);
        }
    }
}

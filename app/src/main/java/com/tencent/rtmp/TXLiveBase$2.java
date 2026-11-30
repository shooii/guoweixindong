package com.tencent.rtmp;

import com.tencent.liteav.base.util.HttpDnsUtil$a;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TXLiveBase$2 implements HttpDnsUtil$a {
    @Override // com.tencent.liteav.base.util.HttpDnsUtil$a
    public final void a(String str, List<String> list) {
        if (TXLiveBase.access$100() != null) {
            TXLiveBase.access$100().onCustomHttpDNS(str, list);
        }
    }
}

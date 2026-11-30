package com.huawei.hms.support.api;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.api.transport.DatagramTransport$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PendingResultImpl$c implements DatagramTransport$a {
    final /* synthetic */ PendingResultImpl$d a;
    final /* synthetic */ ResultCallback b;
    final /* synthetic */ PendingResultImpl c;

    public PendingResultImpl$c(PendingResultImpl pendingResultImpl, PendingResultImpl$d pendingResultImpl$d, ResultCallback resultCallback) {
        this.c = pendingResultImpl;
        this.a = pendingResultImpl$d;
        this.b = resultCallback;
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport$a
    public void a(int i, IMessageEntity iMessageEntity) {
        PendingResultImpl.a(this.c, i, iMessageEntity);
        this.a.a(this.b, PendingResultImpl.b(this.c));
    }
}

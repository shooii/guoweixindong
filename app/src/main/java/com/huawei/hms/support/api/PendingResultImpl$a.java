package com.huawei.hms.support.api;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.transport.DatagramTransport$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PendingResultImpl$a implements DatagramTransport$a {
    final /* synthetic */ PendingResultImpl a;

    public PendingResultImpl$a(PendingResultImpl pendingResultImpl) {
        this.a = pendingResultImpl;
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport$a
    public void a(int i, IMessageEntity iMessageEntity) {
        PendingResultImpl.a(this.a, i, iMessageEntity);
        PendingResultImpl.a(this.a).countDown();
    }
}

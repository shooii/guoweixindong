package com.bluetrum.devicemanager.cmd.notification;

import com.bluetrum.devicemanager.models.RemoteEqSetting;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
public class NotificationRemoteEqSettingCallable extends NotificationCallable<RemoteEqSetting> {
    public NotificationRemoteEqSettingCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public RemoteEqSetting call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length <= 2) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        int i = byteBufferWrap.get();
        if (byteBufferWrap.remaining() != i + 1) {
            return null;
        }
        byte b = byteBufferWrap.get();
        byte[] bArr = new byte[i];
        byteBufferWrap.get(bArr);
        return new RemoteEqSetting(b, bArr);
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

package com.bluetrum.devicemanager.cmd.notification;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
public class NotificationKeyCallable extends NotificationCallable<Map<Integer, Integer>> {
    public NotificationKeyCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Map<Integer, Integer> call() throws Exception {
        byte[] payload = getPayload();
        HashMap map = new HashMap();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        while (byteBufferWrap.remaining() >= 3) {
            byte b = byteBufferWrap.get();
            byte b2 = byteBufferWrap.get();
            if (b2 != 1) {
                byteBufferWrap.position(byteBufferWrap.position() + b2);
            } else {
                map.put(Integer.valueOf(b), Integer.valueOf(byteBufferWrap.get()));
            }
        }
        return map;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

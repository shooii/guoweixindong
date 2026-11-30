package com.bluetrum.devicemanager.cmd.response;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
public final class TlvResponseCallable extends ResponseCallable<Map<Byte, Boolean>> {
    public TlvResponseCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Map<Byte, Boolean> call() throws Exception {
        HashMap map = new HashMap();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(getPayload());
        while (byteBufferWrap.remaining() >= 3) {
            byte b = byteBufferWrap.get();
            boolean z = true;
            if (byteBufferWrap.get() != 1) {
                return null;
            }
            byte b2 = byteBufferWrap.get();
            Byte bValueOf = Byte.valueOf(b);
            if (b2 != 0) {
                z = false;
            }
            map.put(bValueOf, Boolean.valueOf(z));
        }
        if (map.size() > 0) {
            return map;
        }
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

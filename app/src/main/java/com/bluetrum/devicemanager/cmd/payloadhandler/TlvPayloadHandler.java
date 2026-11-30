package com.bluetrum.devicemanager.cmd.payloadhandler;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class TlvPayloadHandler<T> extends PayloadHandler<T> {
    public TlvPayloadHandler(byte[] bArr) {
        super(bArr);
    }

    public Map<Byte, byte[]> getTlvEntries() {
        HashMap map = new HashMap();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(getPayload());
        while (byteBufferWrap.remaining() >= 3) {
            byte b = byteBufferWrap.get();
            int i = byteBufferWrap.get();
            if (i > byteBufferWrap.remaining()) {
                return null;
            }
            byte[] bArr = new byte[i];
            byteBufferWrap.get(bArr);
            map.put(Byte.valueOf(b), bArr);
        }
        if (map.size() > 0) {
            return map;
        }
        return null;
    }
}

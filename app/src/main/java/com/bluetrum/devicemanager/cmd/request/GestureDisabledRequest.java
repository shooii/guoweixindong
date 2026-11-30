package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;
import java.nio.ByteBuffer;
import okio.Utf8;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class GestureDisabledRequest extends Request {
    public static final byte OFF = 1;
    public static final byte ON = 0;
    public final byte c;
    public final byte d;

    public GestureDisabledRequest(byte b) {
        super(Utf8.REPLACEMENT_BYTE);
        this.c = b;
        this.d = (byte) -76;
    }

    public byte[] getPayload() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.put(this.c);
        byteBufferAllocate.put(this.d);
        return byteBufferAllocate.array();
    }

    public GestureDisabledRequest(byte b, byte b2) {
        super(Utf8.REPLACEMENT_BYTE);
        this.c = b;
        this.d = b2;
    }
}

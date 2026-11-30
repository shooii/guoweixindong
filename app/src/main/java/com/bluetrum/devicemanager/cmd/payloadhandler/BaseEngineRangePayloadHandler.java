package com.bluetrum.devicemanager.cmd.payloadhandler;

import com.bluetrum.devicemanager.models.BassEngineRange;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class BaseEngineRangePayloadHandler extends PayloadHandler<BassEngineRange> {
    public BaseEngineRangePayloadHandler(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public BassEngineRange call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length == 2) {
            return new BassEngineRange(payload[0], payload[1]);
        }
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

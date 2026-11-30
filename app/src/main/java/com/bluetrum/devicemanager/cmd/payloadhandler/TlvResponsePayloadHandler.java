package com.bluetrum.devicemanager.cmd.payloadhandler;

import defpackage.zz4;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class TlvResponsePayloadHandler extends TlvPayloadHandler<Map<Byte, Boolean>> {
    public TlvResponsePayloadHandler(byte[] bArr) {
        super(bArr);
    }

    public static /* synthetic */ void a(HashMap map, Byte b, byte[] bArr) {
        if (bArr.length == 1) {
            map.put(b, Boolean.valueOf(bArr[0] == 0));
        }
    }

    @Override // java.util.concurrent.Callable
    public Map<Byte, Boolean> call() throws Exception {
        HashMap map = new HashMap();
        getTlvEntries().forEach(new zz4(map));
        return map;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

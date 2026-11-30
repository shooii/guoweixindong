package com.bluetrum.devicemanager.cmd.payloadhandler;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.models.Multipoint;
import com.bluetrum.devicemanager.models.SinglePoint;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MultipointPayloadHandler extends PayloadHandler<Multipoint> {
    public MultipointPayloadHandler(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Multipoint call() throws Exception {
        ArrayList arrayList = new ArrayList();
        byte[] payload = getPayload();
        if (payload.length > 0) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
            byteBufferWrap.get();
            while (byteBufferWrap.remaining() >= 8) {
                byte b = byteBufferWrap.get();
                byte[] bArr = new byte[6];
                byteBufferWrap.get(bArr);
                byte[] bArr2 = new byte[6];
                for (int i = 0; i < 6; i++) {
                    bArr2[i] = (byte) ((bArr[i] & Command.INFO_MAX_PACKET_SIZE) ^ 173);
                }
                byte b2 = byteBufferWrap.get();
                byte[] bArr3 = new byte[b - 7];
                byteBufferWrap.get(bArr3);
                arrayList.add(new SinglePoint(bArr2, new String(bArr3), b2));
            }
        }
        return new Multipoint(arrayList);
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

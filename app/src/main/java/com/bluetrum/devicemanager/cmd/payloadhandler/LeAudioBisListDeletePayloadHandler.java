package com.bluetrum.devicemanager.cmd.payloadhandler;

import com.bluetrum.devicemanager.models.LeAudioBisItem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LeAudioBisListDeletePayloadHandler extends PayloadHandler<List<LeAudioBisItem>> {
    public LeAudioBisListDeletePayloadHandler(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public List<LeAudioBisItem> call() {
        byte[] payload = getPayload();
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(payload).order(ByteOrder.LITTLE_ENDIAN);
        byte b = byteBufferOrder.get();
        for (int i = 0; i < b; i++) {
            byte b2 = byteBufferOrder.get();
            byte b3 = byteBufferOrder.get();
            if (b2 == 1 && b3 == 4) {
                arrayList.add(new LeAudioBisItem(byteBufferOrder.getInt(), null, null, null, null, null));
            }
        }
        return arrayList;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

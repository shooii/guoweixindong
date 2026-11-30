package com.bluetrum.devicemanager.cmd.payloadhandler;

import com.bluetrum.devicemanager.models.LeAudioBisItem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LeAudioBisListAddPayloadHandler extends PayloadHandler<List<LeAudioBisItem>> {
    public LeAudioBisListAddPayloadHandler(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public List<LeAudioBisItem> call() {
        byte[] payload = getPayload();
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(payload).order(ByteOrder.LITTLE_ENDIAN);
        byte b = byteBufferOrder.get();
        for (int i = 0; i < b; i++) {
            Integer numValueOf = null;
            byte[] bArr = null;
            Integer numValueOf2 = null;
            String str = null;
            String str2 = null;
            Boolean bool = null;
            while (byteBufferOrder.remaining() >= 2) {
                byte b2 = byteBufferOrder.get();
                int i2 = byteBufferOrder.get();
                switch (b2) {
                    case 1:
                        if (i2 != 4) {
                            return null;
                        }
                        numValueOf = Integer.valueOf(byteBufferOrder.getInt());
                        break;
                        break;
                    case 2:
                        if (i2 != 6) {
                            return null;
                        }
                        bArr = new byte[6];
                        byteBufferOrder.get(bArr);
                        break;
                        break;
                    case 3:
                        if (i2 != 1) {
                            return null;
                        }
                        numValueOf2 = Integer.valueOf(byteBufferOrder.get());
                        break;
                        break;
                    case 4:
                        byte[] bArr2 = new byte[i2];
                        byteBufferOrder.get(bArr2);
                        str = new String(bArr2, StandardCharsets.UTF_8);
                        break;
                    case 5:
                        byte[] bArr3 = new byte[i2];
                        byteBufferOrder.get(bArr3);
                        str2 = new String(bArr3, StandardCharsets.UTF_8);
                        break;
                    case 6:
                        if (i2 == 1) {
                            byte b3 = byteBufferOrder.get();
                            if (b3 == 1) {
                                bool = Boolean.TRUE;
                                break;
                            } else if (b3 == 0) {
                                bool = Boolean.FALSE;
                                break;
                            }
                        }
                        return null;
                }
            }
            if (numValueOf == null || bArr == null || bArr.length != 6 || numValueOf2 == null || str == null || str2 == null || bool == null) {
                return null;
            }
            arrayList.add(new LeAudioBisItem(numValueOf.intValue(), bArr, numValueOf2, str, str2, bool));
        }
        return arrayList;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

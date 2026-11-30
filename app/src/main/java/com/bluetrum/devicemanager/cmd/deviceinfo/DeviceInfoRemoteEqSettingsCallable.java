package com.bluetrum.devicemanager.cmd.deviceinfo;

import com.bluetrum.devicemanager.models.RemoteEqSetting;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
public class DeviceInfoRemoteEqSettingsCallable extends DeviceInfoCallable<List<RemoteEqSetting>> {
    public DeviceInfoRemoteEqSettingsCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public List<RemoteEqSetting> call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length <= 1) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(payload);
        int i = byteBufferWrap.get();
        while (byteBufferWrap.remaining() >= i + 1) {
            byte b = byteBufferWrap.get();
            byte[] bArr = new byte[i];
            byteBufferWrap.get(bArr);
            arrayList.add(new RemoteEqSetting(b, bArr));
        }
        return arrayList;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

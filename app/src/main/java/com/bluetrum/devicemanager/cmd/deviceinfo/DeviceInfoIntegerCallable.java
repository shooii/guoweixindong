package com.bluetrum.devicemanager.cmd.deviceinfo;

import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
public final class DeviceInfoIntegerCallable extends DeviceInfoCallable<Integer> {
    public DeviceInfoIntegerCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public Integer call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length != 4) {
            return null;
        }
        return Integer.valueOf(payload[0] | (payload[3] << 24) | (payload[2] << Command.INFO_FW_CHECKSUM) | (payload[1] << 8));
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

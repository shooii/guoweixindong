package com.bluetrum.devicemanager.cmd.deviceinfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
public final class DeviceInfoOtaChecksumCallable extends DeviceInfoCallable<byte[]> {
    public DeviceInfoOtaChecksumCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public byte[] call() throws Exception {
        byte[] payload = getPayload();
        return payload.length == 4 ? new byte[]{payload[3], payload[2], payload[1], payload[0]} : new byte[0];
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

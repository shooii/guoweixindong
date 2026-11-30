package com.bluetrum.devicemanager.cmd.notification;

import com.bluetrum.devicemanager.models.DevicePower;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Deprecated
public class NotificationPowerCallable extends NotificationCallable<DevicePower> {
    public NotificationPowerCallable(byte[] bArr) {
        super(bArr);
    }

    @Override // java.util.concurrent.Callable
    public DevicePower call() throws Exception {
        byte[] payload = getPayload();
        if (payload.length != 0) {
            return new DevicePower(payload);
        }
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        return call();
    }
}

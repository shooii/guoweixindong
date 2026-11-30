package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class BluetoothNameRequest extends Request {
    public final String c;

    public BluetoothNameRequest(String str) {
        super((byte) 45);
        this.c = str;
    }

    public byte[] getPayload() {
        return this.c.getBytes();
    }
}

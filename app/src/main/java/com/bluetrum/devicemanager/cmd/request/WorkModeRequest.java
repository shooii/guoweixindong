package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class WorkModeRequest extends Request {
    public static final byte WORK_MODE_GAMING = 1;
    public static final byte WORK_MODE_NORMAL = 0;
    public final byte c;

    public WorkModeRequest(byte b) {
        super((byte) 37);
        this.c = b;
    }

    public byte[] getPayload() {
        return new byte[]{this.c};
    }
}

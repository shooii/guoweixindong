package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class AutoShutdownRequest extends Request {
    public final byte c;

    public AutoShutdownRequest(byte b) {
        super(Command.COMMAND_AUTO_SHUTDOWN);
        this.c = b;
    }

    public byte[] getPayload() {
        return new byte[]{this.c};
    }
}

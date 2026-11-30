package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class LanguageRequest extends Request {
    public static final byte LANGUAGE_CHINESE = 1;
    public static final byte LANGUAGE_ENGLISH = 0;
    public final byte c;

    public LanguageRequest(byte b) {
        super(Command.COMMAND_LANGUAGE);
        this.c = b;
    }

    public byte[] getPayload() {
        return new byte[]{this.c};
    }
}

package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class AncRequest extends TlvRequest {
    public static final byte ANC_FADE = 4;
    public static final byte ANC_MODE = 1;
    public static final byte ANC_MODE_OFF = 0;
    public static final byte ANC_MODE_ON = 1;
    public static final byte ANC_MODE_TRANSPARENCY = 2;
    public static final byte ANC_NC_LEVEL = 2;
    public static final byte ANC_TRANSPARENCY_LEVEL = 3;
    public final Byte d;
    public final Byte e;
    public final Byte f;
    public final Boolean g;

    public AncRequest(Byte b, Byte b2, Byte b3, Boolean bool) {
        super(Command.COMMAND_ANC);
        this.d = b;
        this.e = b2;
        this.f = b3;
        this.g = bool;
        generatePayload();
    }

    public static AncRequest fadeRequest(boolean z) {
        return new AncRequest(null, null, null, Boolean.valueOf(z));
    }

    public static AncRequest modeRequest(byte b) {
        return new AncRequest(Byte.valueOf(b), null, null, null);
    }

    public static AncRequest ncLevelRequest(byte b) {
        return new AncRequest(null, Byte.valueOf(b), null, null);
    }

    public static AncRequest transparencyLevel(byte b) {
        return new AncRequest(null, null, Byte.valueOf(b), null);
    }

    public byte[] getPayload() {
        return getPreGeneratedPayload();
    }

    @Override // com.bluetrum.devicemanager.cmd.request.TlvRequest
    public Map<Byte, Object> getTlvObjectMap() {
        return new a(this);
    }
}

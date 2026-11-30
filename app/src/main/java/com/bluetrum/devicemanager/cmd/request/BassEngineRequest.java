package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class BassEngineRequest extends TlvRequest {
    public static final byte BASE_ENGINE_STATUS = 1;
    public static final byte BASE_ENGINE_VALUE = 2;
    public final Boolean d;
    public final Byte e;

    public BassEngineRequest(Boolean bool, Byte b) {
        super(Command.COMMAND_BASS_ENGINE);
        this.d = bool;
        this.e = b;
        generatePayload();
    }

    public static BassEngineRequest enableRequest(boolean z) {
        return new BassEngineRequest(Boolean.valueOf(z), null);
    }

    public static BassEngineRequest valueRequest(byte b) {
        return new BassEngineRequest(null, Byte.valueOf(b));
    }

    public byte[] getPayload() {
        return getPreGeneratedPayload();
    }

    @Override // com.bluetrum.devicemanager.cmd.request.TlvRequest
    public Map<Byte, Object> getTlvObjectMap() {
        return new b(this);
    }
}

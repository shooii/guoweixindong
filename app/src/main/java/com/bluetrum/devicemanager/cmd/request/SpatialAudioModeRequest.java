package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.models.SpatialAudioMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class SpatialAudioModeRequest extends Request {
    public final SpatialAudioMode c;

    public SpatialAudioModeRequest(boolean z) {
        this(new SpatialAudioMode(z));
    }

    public byte[] getPayload() {
        return new byte[]{this.c.getMode()};
    }

    public SpatialAudioModeRequest(SpatialAudioMode spatialAudioMode) {
        super((byte) 50);
        this.c = spatialAudioMode;
    }
}

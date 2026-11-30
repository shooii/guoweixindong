package com.bluetrum.devicemanager.cmd.request;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MusicControlRequest extends TlvRequest {
    public static final byte CONTROL_TYPE_NEXT = 5;
    public static final byte CONTROL_TYPE_PAUSE = 3;
    public static final byte CONTROL_TYPE_PLAY = 2;
    public static final byte CONTROL_TYPE_PREVIOUS = 4;
    public static final byte CONTROL_TYPE_VOLUME = 1;
    public final byte d;
    public byte e;

    public MusicControlRequest(byte b) {
        super((byte) 33);
        this.d = b;
        generatePayload();
    }

    public static MusicControlRequest MusicControlNextRequest() {
        return new MusicControlRequest((byte) 5);
    }

    public static MusicControlRequest MusicControlPauseRequest() {
        return new MusicControlRequest((byte) 3);
    }

    public static MusicControlRequest MusicControlPlayRequest() {
        return new MusicControlRequest((byte) 2);
    }

    public static MusicControlRequest MusicControlPreviousRequest() {
        return new MusicControlRequest((byte) 4);
    }

    public static MusicControlRequest MusicControlVolumeRequest(byte b) {
        MusicControlRequest musicControlRequest = new MusicControlRequest((byte) 1);
        musicControlRequest.e = b;
        return musicControlRequest;
    }

    public byte getControlType() {
        return this.d;
    }

    public byte[] getPayload() {
        return getPreGeneratedPayload();
    }

    @Override // com.bluetrum.devicemanager.cmd.request.TlvRequest
    public Map<Byte, Object> getTlvObjectMap() {
        return new e(this);
    }

    public byte getVolume() {
        return this.e;
    }
}

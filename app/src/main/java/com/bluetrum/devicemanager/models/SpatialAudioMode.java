package com.bluetrum.devicemanager.models;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SpatialAudioMode {
    public static final byte MODE_FIXED = 1;
    public static final byte MODE_HEAD_TRACKING = 2;
    public static final byte MODE_OFF = 0;
    public final byte a;

    public SpatialAudioMode(byte b) {
        this.a = b;
    }

    public byte getMode() {
        return this.a;
    }

    public boolean isOn() {
        return this.a != 0;
    }

    public SpatialAudioMode(boolean z) {
        this(z ? (byte) 1 : (byte) 0);
    }
}

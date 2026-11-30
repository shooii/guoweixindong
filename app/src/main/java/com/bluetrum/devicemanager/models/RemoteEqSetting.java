package com.bluetrum.devicemanager.models;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class RemoteEqSetting {
    public static final byte CUSTOM_START_INDEX = 32;
    public static final byte DEFAULT_SEGMENT_NUMBER = 10;
    public final byte a;
    public final byte[] b;

    public RemoteEqSetting(byte b, byte[] bArr) {
        this.a = b;
        this.b = bArr;
    }

    public byte getCustomIndex() {
        return (byte) (this.a - 32);
    }

    public byte[] getGains() {
        return this.b;
    }

    public byte getMode() {
        return this.a;
    }

    public boolean isCustom() {
        return this.a >= 32;
    }

    public boolean isPreset() {
        return this.a < 32;
    }
}

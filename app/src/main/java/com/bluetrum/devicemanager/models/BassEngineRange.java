package com.bluetrum.devicemanager.models;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class BassEngineRange {
    public final byte a;
    public final byte b;

    public BassEngineRange(byte b, byte b2) {
        this.a = b;
        this.b = b2;
    }

    public byte getMaxValue() {
        return this.b;
    }

    public byte getMinValue() {
        return this.a;
    }
}

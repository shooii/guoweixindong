package com.bluetrum.devicemanager.models;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DeviceComponentPower {
    public final int a;
    public final boolean b;

    public DeviceComponentPower(byte b) {
        this.b = (b & 128) != 0;
        this.a = b & 127;
    }

    public int getPowerLevel() {
        return this.a;
    }

    public boolean isCharging() {
        return this.b;
    }

    public String toString() {
        return "DeviceComponentPower{powerLevel=" + this.a + ", isCharging=" + this.b + '}';
    }
}

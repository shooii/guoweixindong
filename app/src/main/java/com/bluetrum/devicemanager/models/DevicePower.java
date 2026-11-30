package com.bluetrum.devicemanager.models;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DevicePower {
    public final DeviceComponentPower a;
    public final DeviceComponentPower b;
    public final DeviceComponentPower c;

    public DevicePower(byte[] bArr) {
        if (bArr.length > 0) {
            this.a = new DeviceComponentPower(bArr[0]);
        }
        if (bArr.length > 1) {
            this.b = new DeviceComponentPower(bArr[1]);
        }
        if (bArr.length > 2) {
            this.c = new DeviceComponentPower(bArr[2]);
        }
    }

    public DeviceComponentPower getCasePower() {
        return this.c;
    }

    public DeviceComponentPower getLeftSidePower() {
        return this.a;
    }

    public DeviceComponentPower getRightSidePower() {
        return this.b;
    }

    public String toString() {
        return "DevicePower{leftSidePower=" + this.a + ", rightSidePower=" + this.b + ", casePower=" + this.c + '}';
    }
}

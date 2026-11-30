package com.bluetrum.devicemanager.models;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class DeviceBeacon {
    public final byte[] a;
    public final int b;
    protected int brandId = 0;
    protected ByteBuffer byteBuffer;
    public final int c;

    public DeviceBeacon(byte[] bArr) {
        this.a = bArr;
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        this.byteBuffer = byteBufferOrder;
        this.b = byteBufferOrder.get() & 15;
        this.c = this.byteBuffer.getShort() & 65535;
    }

    public static DeviceBeacon getDeviceBeacon(byte[] bArr) {
        if (!isDeviceBeacon(bArr)) {
            return null;
        }
        int deviceBeaconVersion = getDeviceBeaconVersion(bArr);
        if (deviceBeaconVersion == 1) {
            return new DeviceBeaconV1(bArr);
        }
        if (deviceBeaconVersion == 2) {
            return new DeviceBeaconV2(bArr);
        }
        return null;
    }

    public static int getDeviceBeaconVersion(byte[] bArr) {
        return bArr[0] & 15;
    }

    public static boolean isDeviceBeacon(byte[] bArr) {
        if (bArr != null) {
            return (bArr.length >= 13 && getDeviceBeaconVersion(bArr) == 1) || (bArr.length >= 13 && getDeviceBeaconVersion(bArr) == 2);
        }
        return false;
    }

    public int getAgentId() {
        return getBrandId() >> 16;
    }

    public byte[] getBeaconData() {
        return this.a;
    }

    public int getBeaconVersion() {
        return this.b;
    }

    public int getBrandId() {
        return this.brandId;
    }

    public int getProductId() {
        return this.c;
    }
}

package com.bluetrum.devicemanager.models;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DeviceProfile {
    public final Integer a;
    public final Integer b;
    public final Integer c;

    public DeviceProfile(byte[] bArr) {
        if (bArr.length > 1) {
            this.a = Integer.valueOf(((bArr[1] & 255) << 8) | (bArr[0] & 255));
        }
        if (bArr.length > 3) {
            this.b = Integer.valueOf(((bArr[3] & 255) << 8) | (bArr[2] & 255));
        }
        if (bArr.length > 5) {
            this.c = Integer.valueOf((bArr[4] & 255) | ((bArr[5] & 255) << 8));
        }
    }

    public Integer getBid() {
        return this.b;
    }

    public Integer getCid() {
        return this.a;
    }

    public Integer getPid() {
        return this.c;
    }

    public String toString() {
        return "DeviceProfile{cid=" + this.a + ", bid=" + this.b + ", pid=" + this.c + '}';
    }
}

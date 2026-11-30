package com.bluetrum.devicemanager.db;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class BaseDevice {
    public final String a;
    public final String b;
    public final byte[] c;

    public BaseDevice(String str, String str2, byte[] bArr) {
        this.a = str;
        this.b = str2;
        this.c = bArr;
    }

    public String getAddress() {
        return this.a;
    }

    public String getName() {
        return this.b;
    }

    public byte[] getRandom() {
        return this.c;
    }
}

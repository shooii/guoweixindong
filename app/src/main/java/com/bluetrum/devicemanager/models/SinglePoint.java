package com.bluetrum.devicemanager.models;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SinglePoint {
    public static final int CONNECTION_STATE_CONNECTED = 1;
    public static final int CONNECTION_STATE_DISCONNECTED = 0;
    public final byte[] a;
    public final String b;
    public final int c;

    public SinglePoint(byte[] bArr, String str, int i) {
        this.a = bArr;
        this.b = str;
        this.c = i;
    }

    public String getAddress() {
        return String.format("%02X:%02X:%02X:%02X:%02X:%02X", Byte.valueOf(this.a[0]), Byte.valueOf(this.a[1]), Byte.valueOf(this.a[2]), Byte.valueOf(this.a[3]), Byte.valueOf(this.a[4]), Byte.valueOf(this.a[5]));
    }

    public byte[] getAddressBytes() {
        return this.a;
    }

    public String getBluetoothName() {
        return this.b;
    }

    public boolean isConnected() {
        return this.c == 1;
    }
}

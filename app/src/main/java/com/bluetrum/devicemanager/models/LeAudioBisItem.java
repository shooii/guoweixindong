package com.bluetrum.devicemanager.models;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LeAudioBisItem {
    public static final byte TYPE_BROADCAST_ADDRESS = 2;
    public static final byte TYPE_BROADCAST_NAME = 4;
    public static final byte TYPE_CONNECTION_STATUS = 6;
    public static final byte TYPE_IDENTIFIER = 1;
    public static final byte TYPE_PROGRAM_INFO = 5;
    public static final byte TYPE_RSSI = 3;
    public final int a;
    public final byte[] b;
    public final Integer c;
    public final String d;
    public final String e;
    public final Boolean f;

    public LeAudioBisItem(int i, byte[] bArr, Integer num, String str, String str2, Boolean bool) {
        this.a = i;
        this.b = bArr;
        this.c = num;
        this.d = str;
        this.e = str2;
        this.f = bool;
    }

    public String getBroadcastAddress() {
        byte[] bArr = this.b;
        if (bArr != null) {
            return String.format("%02X:%02X:%02X:%02X:%02X:%02X", Byte.valueOf(bArr[0]), Byte.valueOf(this.b[1]), Byte.valueOf(this.b[2]), Byte.valueOf(this.b[3]), Byte.valueOf(this.b[4]), Byte.valueOf(this.b[5]));
        }
        return null;
    }

    public String getBroadcastName() {
        return this.d;
    }

    public int getIdentifier() {
        return this.a;
    }

    public String getProgramInfo() {
        return this.e;
    }

    public Integer getRssi() {
        return this.c;
    }

    public Boolean isConnected() {
        return this.f;
    }
}

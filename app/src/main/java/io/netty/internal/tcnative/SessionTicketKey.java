package io.netty.internal.tcnative;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SessionTicketKey {
    public static final int AES_KEY_SIZE = 16;
    public static final int HMAC_KEY_SIZE = 16;
    public static final int NAME_SIZE = 16;
    public static final int TICKET_KEY_SIZE = 48;
    final byte[] aesKey;
    final byte[] hmacKey;
    final byte[] name;

    public SessionTicketKey(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length != 16) {
            xm5.a("Length of name should be 16");
            throw null;
        }
        if (bArr2 == null || bArr2.length != 16) {
            xm5.a("Length of hmacKey should be 16");
            throw null;
        }
        if (bArr3 == null || bArr3.length != 16) {
            xm5.a("Length of aesKey should be 16");
            throw null;
        }
        this.name = bArr;
        this.hmacKey = bArr2;
        this.aesKey = bArr3;
    }

    public byte[] getAesKey() {
        return (byte[]) this.aesKey.clone();
    }

    public byte[] getHmacKey() {
        return (byte[]) this.hmacKey.clone();
    }

    public byte[] getName() {
        return (byte[]) this.name.clone();
    }
}

package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MultipointRequest extends TlvRequest {
    public static final byte MULTIPOINT_CONNECT = 2;
    public static final byte MULTIPOINT_DISCONNECT = 3;
    public static final byte MULTIPOINT_STATUS = 1;
    public static final byte MULTIPOINT_UNPAIR = 4;
    public final Boolean d;
    public final byte[] e;
    public final byte[] f;
    public final byte[] g;

    public MultipointRequest(Boolean bool, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(Command.COMMAND_MULTIPOINT);
        this.d = bool;
        this.e = bArr;
        this.f = bArr2;
        this.g = bArr3;
        generatePayload();
    }

    public static byte[] a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[6];
        for (int i = 0; i < bArr.length; i++) {
            bArr2[i] = (byte) ((bArr[i] & Command.INFO_MAX_PACKET_SIZE) ^ 173);
        }
        return bArr2;
    }

    public static MultipointRequest connectRequest(byte[] bArr) {
        return new MultipointRequest(null, bArr, null, null);
    }

    public static MultipointRequest disableRequest(byte[] bArr) {
        return new MultipointRequest(Boolean.FALSE, null, bArr, null);
    }

    public static MultipointRequest disconnectRequest(byte[] bArr) {
        return new MultipointRequest(null, null, bArr, null);
    }

    public static MultipointRequest enableRequest(boolean z) {
        return new MultipointRequest(Boolean.valueOf(z), null, null, null);
    }

    public static MultipointRequest unpairRequest(byte[] bArr) {
        return new MultipointRequest(null, null, null, bArr);
    }

    public byte[] getPayload() {
        return getPreGeneratedPayload();
    }

    @Override // com.bluetrum.devicemanager.cmd.request.TlvRequest
    public Map<Byte, Object> getTlvObjectMap() {
        return new d(this);
    }
}

package com.bluetrum.devicemanager.cmd.request;

import android.util.SparseArray;
import com.bluetrum.devicemanager.cmd.Request;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class EqRequest extends Request {
    public final byte c;
    public final byte d;
    public final SparseArray e;

    public EqRequest(byte b, byte b2, byte... bArr) {
        super((byte) 32);
        this.c = b;
        this.d = b2;
        this.e = new SparseArray(b);
        if (b <= bArr.length) {
            for (int i = 0; i < b; i++) {
                this.e.put(i, Byte.valueOf(bArr[i]));
            }
            return;
        }
        int i2 = 0;
        while (i2 < bArr.length) {
            this.e.put(i2, Byte.valueOf(bArr[i2]));
            i2++;
        }
        while (i2 < b) {
            this.e.put(i2, (byte) 0);
            i2++;
        }
    }

    public static EqRequest CustomEqRequest(byte b, byte... bArr) {
        return new EqRequest((byte) 10, (byte) (b + 32), bArr);
    }

    public static EqRequest PresetEqRequest(byte b, byte... bArr) {
        return new EqRequest((byte) 10, b, bArr);
    }

    public byte[] getPayload() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(this.c + 2);
        byteBufferAllocate.put(this.c);
        byteBufferAllocate.put(this.d);
        for (int i = 0; i < this.c; i++) {
            byteBufferAllocate.put(((Byte) this.e.get(i, (byte) 0)).byteValue());
        }
        return byteBufferAllocate.array();
    }

    public EqRequest(byte b, byte... bArr) {
        this((byte) 10, b, bArr);
    }
}

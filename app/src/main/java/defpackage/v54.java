package defpackage;

import com.bluetrum.devicemanager.cmd.Request;
import java.nio.ByteBuffer;
import java.util.Deque;
import java.util.concurrent.ConcurrentLinkedDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class v54 {
    public byte a = 0;
    public int b = 15;

    public byte[] a(byte[] bArr, int i) {
        int i2 = this.b;
        int i3 = i * i2;
        int iMin = Math.min(i2, bArr.length - i3);
        if (iMin <= 0) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[iMin];
        System.arraycopy(bArr, i3, bArr2, 0, iMin);
        return bArr2;
    }

    public int b(int i) {
        int i2 = this.b;
        return ((i + i2) - 1) / i2;
    }

    public synchronized Deque c(Request request) {
        ConcurrentLinkedDeque concurrentLinkedDeque;
        try {
            byte[] payload = request.getPayload();
            int length = payload.length;
            concurrentLinkedDeque = new ConcurrentLinkedDeque();
            if (length == 0) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
                byteBufferAllocate.put(this.a);
                byteBufferAllocate.put(request.getCommand());
                byteBufferAllocate.put(request.getCommandType());
                byteBufferAllocate.put((byte) 0);
                byteBufferAllocate.put((byte) 0);
                concurrentLinkedDeque.add(byteBufferAllocate.array());
                this.a = (byte) ((this.a + 1) & 15);
            } else {
                int iB = b(length);
                for (int i = 0; i < iB; i++) {
                    byte[] bArrA = a(payload, i);
                    int length2 = bArrA.length;
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(length2 + 5);
                    byteBufferAllocate2.put(this.a);
                    byteBufferAllocate2.put(request.getCommand());
                    byteBufferAllocate2.put(request.getCommandType());
                    byteBufferAllocate2.put((byte) ((((iB - 1) << 4) & 240) | (i & 15)));
                    byteBufferAllocate2.put((byte) length2);
                    byteBufferAllocate2.put(bArrA);
                    concurrentLinkedDeque.add(byteBufferAllocate2.array());
                    this.a = (byte) ((this.a + 1) & 15);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return concurrentLinkedDeque;
    }

    public void d(int i) {
        this.b = i;
    }
}

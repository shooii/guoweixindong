package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import java.nio.ByteBuffer;
import org.conscrypt.AllocatedBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ConscryptAlpnSslEngine$BufferAdapter extends AllocatedBuffer {
    private final ByteBuffer buffer;
    private final ByteBuf nettyBuffer;

    public ConscryptAlpnSslEngine$BufferAdapter(ByteBuf byteBuf) {
        this.nettyBuffer = byteBuf;
        this.buffer = byteBuf.nioBuffer(0, byteBuf.capacity());
    }

    public ByteBuffer nioBuffer() {
        return this.buffer;
    }

    public AllocatedBuffer release() {
        this.nettyBuffer.release();
        return this;
    }

    public AllocatedBuffer retain() {
        this.nettyBuffer.retain();
        return this;
    }
}

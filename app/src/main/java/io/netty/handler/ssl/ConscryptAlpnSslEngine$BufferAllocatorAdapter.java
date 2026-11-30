package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import org.conscrypt.AllocatedBuffer;
import org.conscrypt.BufferAllocator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ConscryptAlpnSslEngine$BufferAllocatorAdapter extends BufferAllocator {
    private final ByteBufAllocator alloc;

    public ConscryptAlpnSslEngine$BufferAllocatorAdapter(ByteBufAllocator byteBufAllocator) {
        this.alloc = byteBufAllocator;
    }

    public AllocatedBuffer allocateDirectBuffer(int i) {
        return new ConscryptAlpnSslEngine$BufferAdapter(this.alloc.directBuffer(i));
    }
}

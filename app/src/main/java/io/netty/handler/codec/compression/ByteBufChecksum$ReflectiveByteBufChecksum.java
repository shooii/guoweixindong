package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import java.lang.reflect.Method;
import java.util.zip.Checksum;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ByteBufChecksum$ReflectiveByteBufChecksum extends ByteBufChecksum$SlowByteBufChecksum {
    private final Method method;

    public ByteBufChecksum$ReflectiveByteBufChecksum(Checksum checksum, Method method) {
        super(checksum);
        this.method = method;
    }

    @Override // io.netty.handler.codec.compression.ByteBufChecksum
    public void update(ByteBuf byteBuf, int i, int i2) {
        if (byteBuf.hasArray()) {
            update(byteBuf.array(), byteBuf.arrayOffset() + i, i2);
            return;
        }
        try {
            this.method.invoke(this.checksum, CompressionUtil.safeNioBuffer(byteBuf, i, i2));
        } catch (Throwable unused) {
            nv3.a();
        }
    }
}

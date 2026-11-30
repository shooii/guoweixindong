package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.ByteToMessageDecoder$Cumulator;
import java.nio.ByteBuffer;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum SslHandler$SslEngineType$3 extends SslHandler$SslEngineType {
    public SslHandler$SslEngineType$3(String str, int i, boolean z, ByteToMessageDecoder$Cumulator byteToMessageDecoder$Cumulator) {
        super(str, i, z, byteToMessageDecoder$Cumulator, null);
    }

    @Override // io.netty.handler.ssl.SslHandler$SslEngineType
    public ByteBuf allocateWrapBuffer(SslHandler sslHandler, ByteBufAllocator byteBufAllocator, int i, int i2) {
        return byteBufAllocator.heapBuffer(SslHandler.access$100(sslHandler).getSession().getPacketBufferSize());
    }

    @Override // io.netty.handler.ssl.SslHandler$SslEngineType
    public boolean jdkCompatibilityMode(SSLEngine sSLEngine) {
        return true;
    }

    @Override // io.netty.handler.ssl.SslHandler$SslEngineType
    public SSLEngineResult unwrap(SslHandler sslHandler, ByteBuf byteBuf, int i, ByteBuf byteBuf2) throws SSLException {
        int iPosition;
        int iWriterIndex = byteBuf2.writerIndex();
        ByteBuffer byteBufferAccess$300 = SslHandler.access$300(byteBuf, byteBuf.readerIndex(), i);
        int iPosition2 = byteBufferAccess$300.position();
        SSLEngineResult sSLEngineResultUnwrap = SslHandler.access$100(sslHandler).unwrap(byteBufferAccess$300, SslHandler.access$300(byteBuf2, iWriterIndex, byteBuf2.writableBytes()));
        byteBuf2.writerIndex(iWriterIndex + sSLEngineResultUnwrap.bytesProduced());
        return (sSLEngineResultUnwrap.bytesConsumed() != 0 || (iPosition = byteBufferAccess$300.position() - iPosition2) == sSLEngineResultUnwrap.bytesConsumed()) ? sSLEngineResultUnwrap : new SSLEngineResult(sSLEngineResultUnwrap.getStatus(), sSLEngineResultUnwrap.getHandshakeStatus(), iPosition, sSLEngineResultUnwrap.bytesProduced());
    }

    @Override // io.netty.handler.ssl.SslHandler$SslEngineType
    public int calculatePendingData(SslHandler sslHandler, int i) {
        return i;
    }
}

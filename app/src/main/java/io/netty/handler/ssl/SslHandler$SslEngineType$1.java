package io.netty.handler.ssl;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.handler.codec.ByteToMessageDecoder$Cumulator;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum SslHandler$SslEngineType$1 extends SslHandler$SslEngineType {
    public SslHandler$SslEngineType$1(String str, int i, boolean z, ByteToMessageDecoder$Cumulator byteToMessageDecoder$Cumulator) {
        super(str, i, z, byteToMessageDecoder$Cumulator, null);
    }

    @Override // io.netty.handler.ssl.SslHandler$SslEngineType
    public ByteBuf allocateWrapBuffer(SslHandler sslHandler, ByteBufAllocator byteBufAllocator, int i, int i2) {
        return byteBufAllocator.directBuffer(((ReferenceCountedOpenSslEngine) SslHandler.access$100(sslHandler)).calculateMaxLengthForWrap(i, i2));
    }

    @Override // io.netty.handler.ssl.SslHandler$SslEngineType
    public int calculatePendingData(SslHandler sslHandler, int i) {
        int iSslPending = ((ReferenceCountedOpenSslEngine) SslHandler.access$100(sslHandler)).sslPending();
        return iSslPending > 0 ? iSslPending : i;
    }

    @Override // io.netty.handler.ssl.SslHandler$SslEngineType
    public boolean jdkCompatibilityMode(SSLEngine sSLEngine) {
        return ((ReferenceCountedOpenSslEngine) sSLEngine).jdkCompatibilityMode;
    }

    @Override // io.netty.handler.ssl.SslHandler$SslEngineType
    public SSLEngineResult unwrap(SslHandler sslHandler, ByteBuf byteBuf, int i, ByteBuf byteBuf2) throws SSLException {
        SSLEngineResult sSLEngineResultUnwrap;
        int iNioBufferCount = byteBuf.nioBufferCount();
        int iWriterIndex = byteBuf2.writerIndex();
        if (iNioBufferCount > 1) {
            ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = (ReferenceCountedOpenSslEngine) SslHandler.access$100(sslHandler);
            try {
                SslHandler.access$200(sslHandler)[0] = SslHandler.access$300(byteBuf2, iWriterIndex, byteBuf2.writableBytes());
                sSLEngineResultUnwrap = referenceCountedOpenSslEngine.unwrap(byteBuf.nioBuffers(byteBuf.readerIndex(), i), SslHandler.access$200(sslHandler));
                SslHandler.access$200(sslHandler)[0] = null;
            } catch (Throwable th) {
                SslHandler.access$200(sslHandler)[0] = null;
                throw th;
            }
        } else {
            sSLEngineResultUnwrap = SslHandler.access$100(sslHandler).unwrap(SslHandler.access$300(byteBuf, byteBuf.readerIndex(), i), SslHandler.access$300(byteBuf2, iWriterIndex, byteBuf2.writableBytes()));
        }
        byteBuf2.writerIndex(iWriterIndex + sSLEngineResultUnwrap.bytesProduced());
        return sSLEngineResultUnwrap;
    }
}

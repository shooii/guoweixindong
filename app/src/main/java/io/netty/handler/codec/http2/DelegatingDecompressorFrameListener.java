package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.compression.Brotli;
import io.netty.handler.codec.compression.BrotliDecoder;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.util.AsciiString;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DelegatingDecompressorFrameListener extends Http2FrameListenerDecorator {
    private final Http2Connection connection;
    private boolean flowControllerInitialized;
    private final Http2Connection$PropertyKey propertyKey;
    private final boolean strict;

    public DelegatingDecompressorFrameListener(Http2Connection http2Connection, Http2FrameListener http2FrameListener, boolean z) {
        super(http2FrameListener);
        this.connection = http2Connection;
        this.strict = z;
        this.propertyKey = http2Connection.newKey();
        http2Connection.addListener(new DelegatingDecompressorFrameListener$1(this));
    }

    public static /* synthetic */ void access$000(DelegatingDecompressorFrameListener$Http2Decompressor delegatingDecompressorFrameListener$Http2Decompressor) {
        cleanup(delegatingDecompressorFrameListener$Http2Decompressor);
    }

    private static void cleanup(DelegatingDecompressorFrameListener$Http2Decompressor delegatingDecompressorFrameListener$Http2Decompressor) {
        delegatingDecompressorFrameListener$Http2Decompressor.decompressor().finishAndReleaseAll();
    }

    private void initDecompressor(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, boolean z) throws Http2Exception {
        Http2Stream http2StreamStream = this.connection.stream(i);
        if (http2StreamStream == null) {
            return;
        }
        DelegatingDecompressorFrameListener$Http2Decompressor delegatingDecompressorFrameListener$Http2DecompressorDecompressor = decompressor(http2StreamStream);
        if (delegatingDecompressorFrameListener$Http2DecompressorDecompressor == null && !z) {
            AsciiString asciiString = HttpHeaderNames.CONTENT_ENCODING;
            CharSequence charSequence = http2Headers.get(asciiString);
            if (charSequence == null) {
                charSequence = HttpHeaderValues.IDENTITY;
            }
            EmbeddedChannel embeddedChannelNewContentDecompressor = newContentDecompressor(channelHandlerContext, charSequence);
            if (embeddedChannelNewContentDecompressor != null) {
                delegatingDecompressorFrameListener$Http2DecompressorDecompressor = new DelegatingDecompressorFrameListener$Http2Decompressor(embeddedChannelNewContentDecompressor);
                http2StreamStream.setProperty(this.propertyKey, delegatingDecompressorFrameListener$Http2DecompressorDecompressor);
                CharSequence targetContentEncoding = getTargetContentEncoding(charSequence);
                if (HttpHeaderValues.IDENTITY.contentEqualsIgnoreCase(targetContentEncoding)) {
                    http2Headers.remove(asciiString);
                } else {
                    http2Headers.set(asciiString, targetContentEncoding);
                }
            }
        }
        if (delegatingDecompressorFrameListener$Http2DecompressorDecompressor != null) {
            http2Headers.remove(HttpHeaderNames.CONTENT_LENGTH);
            if (this.flowControllerInitialized) {
                return;
            }
            this.flowControllerInitialized = true;
            this.connection.local().flowController(new DelegatingDecompressorFrameListener$ConsumedBytesConverter(this, (Http2LocalFlowController) this.connection.local().flowController()));
        }
    }

    private static ByteBuf nextReadableBuf(EmbeddedChannel embeddedChannel) {
        while (true) {
            ByteBuf byteBuf = (ByteBuf) embeddedChannel.readInbound();
            if (byteBuf == null) {
                return null;
            }
            if (byteBuf.isReadable()) {
                return byteBuf;
            }
            byteBuf.release();
        }
    }

    public DelegatingDecompressorFrameListener$Http2Decompressor decompressor(Http2Stream http2Stream) {
        if (http2Stream == null) {
            return null;
        }
        return (DelegatingDecompressorFrameListener$Http2Decompressor) http2Stream.getProperty(this.propertyKey);
    }

    public CharSequence getTargetContentEncoding(CharSequence charSequence) throws Http2Exception {
        return HttpHeaderValues.IDENTITY;
    }

    public EmbeddedChannel newContentDecompressor(ChannelHandlerContext channelHandlerContext, CharSequence charSequence) throws Http2Exception {
        if (HttpHeaderValues.GZIP.contentEqualsIgnoreCase(charSequence) || HttpHeaderValues.X_GZIP.contentEqualsIgnoreCase(charSequence)) {
            return new EmbeddedChannel(channelHandlerContext.channel().id(), channelHandlerContext.channel().metadata().hasDisconnect(), channelHandlerContext.channel().config(), new ChannelHandler[]{ZlibCodecFactory.newZlibDecoder(ZlibWrapper.GZIP)});
        }
        if (HttpHeaderValues.DEFLATE.contentEqualsIgnoreCase(charSequence) || HttpHeaderValues.X_DEFLATE.contentEqualsIgnoreCase(charSequence)) {
            return new EmbeddedChannel(channelHandlerContext.channel().id(), channelHandlerContext.channel().metadata().hasDisconnect(), channelHandlerContext.channel().config(), new ChannelHandler[]{ZlibCodecFactory.newZlibDecoder(this.strict ? ZlibWrapper.ZLIB : ZlibWrapper.ZLIB_OR_NONE)});
        }
        if (Brotli.isAvailable() && HttpHeaderValues.BR.contentEqualsIgnoreCase(charSequence)) {
            return new EmbeddedChannel(channelHandlerContext.channel().id(), channelHandlerContext.channel().metadata().hasDisconnect(), channelHandlerContext.channel().config(), new ChannelHandler[]{new BrotliDecoder()});
        }
        return null;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListenerDecorator, io.netty.handler.codec.http2.Http2FrameListener
    public int onDataRead(ChannelHandlerContext channelHandlerContext, int i, ByteBuf byteBuf, int i2, boolean z) throws Http2Exception {
        Throwable th;
        boolean z2;
        Http2Stream http2StreamStream = this.connection.stream(i);
        DelegatingDecompressorFrameListener$Http2Decompressor delegatingDecompressorFrameListener$Http2DecompressorDecompressor = decompressor(http2StreamStream);
        if (delegatingDecompressorFrameListener$Http2DecompressorDecompressor == null) {
            return this.listener.onDataRead(channelHandlerContext, i, byteBuf, i2, z);
        }
        EmbeddedChannel embeddedChannelDecompressor = delegatingDecompressorFrameListener$Http2DecompressorDecompressor.decompressor();
        int i3 = byteBuf.readableBytes() + i2;
        delegatingDecompressorFrameListener$Http2DecompressorDecompressor.incrementCompressedBytes(i3);
        try {
            embeddedChannelDecompressor.writeInbound(new Object[]{byteBuf.retain()});
            ByteBuf byteBufNextReadableBuf = nextReadableBuf(embeddedChannelDecompressor);
            if (byteBufNextReadableBuf == null && z && embeddedChannelDecompressor.finish()) {
                byteBufNextReadableBuf = nextReadableBuf(embeddedChannelDecompressor);
            }
            if (byteBufNextReadableBuf == null) {
                if (z) {
                    this.listener.onDataRead(channelHandlerContext, i, Unpooled.EMPTY_BUFFER, i2, true);
                }
                delegatingDecompressorFrameListener$Http2DecompressorDecompressor.incrementDecompressedBytes(i3);
                return i3;
            }
            try {
                Http2LocalFlowController http2LocalFlowController = (Http2LocalFlowController) this.connection.local().flowController();
                delegatingDecompressorFrameListener$Http2DecompressorDecompressor.incrementDecompressedBytes(i2);
                int i4 = i2;
                while (true) {
                    ByteBuf byteBuf2 = byteBufNextReadableBuf;
                    try {
                        byteBufNextReadableBuf = nextReadableBuf(embeddedChannelDecompressor);
                        boolean z3 = true;
                        boolean z4 = byteBufNextReadableBuf == null && z;
                        if (z4 && embeddedChannelDecompressor.finish()) {
                            byteBufNextReadableBuf = nextReadableBuf(embeddedChannelDecompressor);
                            if (byteBufNextReadableBuf != null) {
                                z3 = false;
                            }
                            z2 = z3;
                        } else {
                            z2 = z4;
                        }
                        delegatingDecompressorFrameListener$Http2DecompressorDecompressor.incrementDecompressedBytes(byteBuf2.readableBytes());
                        http2LocalFlowController.consumeBytes(http2StreamStream, this.listener.onDataRead(channelHandlerContext, i, byteBuf2, i4, z2));
                        if (byteBufNextReadableBuf == null) {
                            byteBuf2.release();
                            return 0;
                        }
                        byteBuf2.release();
                        i4 = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        byteBufNextReadableBuf = byteBuf2;
                        byteBufNextReadableBuf.release();
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Http2Exception e) {
            throw e;
        } catch (Throwable th4) {
            throw Http2Exception.streamError(http2StreamStream.id(), Http2Error.INTERNAL_ERROR, th4, "Decompressor error detected while delegating data read on streamId %d", Integer.valueOf(http2StreamStream.id()));
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListenerDecorator, io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, boolean z) throws Http2Exception {
        initDecompressor(channelHandlerContext, i, http2Headers, z);
        this.listener.onHeadersRead(channelHandlerContext, i, http2Headers, i2, z);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListenerDecorator, io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, short s, boolean z, int i3, boolean z2) throws Http2Exception {
        initDecompressor(channelHandlerContext, i, http2Headers, z2);
        this.listener.onHeadersRead(channelHandlerContext, i, http2Headers, i2, s, z, i3, z2);
    }

    public DelegatingDecompressorFrameListener(Http2Connection http2Connection, Http2FrameListener http2FrameListener) {
        this(http2Connection, http2FrameListener, true);
    }
}

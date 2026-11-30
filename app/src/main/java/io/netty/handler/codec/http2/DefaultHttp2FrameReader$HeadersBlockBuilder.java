package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2FrameReader$HeadersBlockBuilder {
    private ByteBuf headerBlock;
    final /* synthetic */ DefaultHttp2FrameReader this$0;

    public DefaultHttp2FrameReader$HeadersBlockBuilder(DefaultHttp2FrameReader defaultHttp2FrameReader) {
        this.this$0 = defaultHttp2FrameReader;
    }

    private void headerSizeExceeded() throws Http2Exception {
        close();
        Http2CodecUtil.headerListSizeExceeded(DefaultHttp2FrameReader.access$100(this.this$0).configuration().maxHeaderListSizeGoAway());
    }

    public final void addFragment(ByteBuf byteBuf, int i, ByteBufAllocator byteBufAllocator, boolean z) throws Http2Exception {
        ByteBuf byteBuf2 = this.headerBlock;
        DefaultHttp2FrameReader defaultHttp2FrameReader = this.this$0;
        if (byteBuf2 == null) {
            if (i > DefaultHttp2FrameReader.access$100(defaultHttp2FrameReader).configuration().maxHeaderListSizeGoAway()) {
                headerSizeExceeded();
            }
            if (z) {
                this.headerBlock = byteBuf.readRetainedSlice(i);
                return;
            } else {
                this.headerBlock = byteBufAllocator.buffer(i).writeBytes(byteBuf, i);
                return;
            }
        }
        if (DefaultHttp2FrameReader.access$100(defaultHttp2FrameReader).configuration().maxHeaderListSizeGoAway() - ((long) i) < this.headerBlock.readableBytes()) {
            headerSizeExceeded();
        }
        boolean zIsWritable = this.headerBlock.isWritable(i);
        ByteBuf byteBuf3 = this.headerBlock;
        if (zIsWritable) {
            byteBuf3.writeBytes(byteBuf, i);
            return;
        }
        ByteBuf byteBufBuffer = byteBufAllocator.buffer(byteBuf3.readableBytes() + i);
        byteBufBuffer.writeBytes(this.headerBlock).writeBytes(byteBuf, i);
        this.headerBlock.release();
        this.headerBlock = byteBufBuffer;
    }

    public void close() {
        ByteBuf byteBuf = this.headerBlock;
        if (byteBuf != null) {
            byteBuf.release();
            this.headerBlock = null;
        }
        DefaultHttp2FrameReader.access$302(this.this$0, null);
    }

    public Http2Headers headers() throws Http2Exception {
        try {
            return DefaultHttp2FrameReader.access$100(this.this$0).decodeHeaders(DefaultHttp2FrameReader.access$200(this.this$0), this.headerBlock);
        } finally {
            close();
        }
    }
}

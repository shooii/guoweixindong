package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class DefaultHttp2FrameReader$HeadersContinuation {
    private final DefaultHttp2FrameReader$HeadersBlockBuilder builder;
    final /* synthetic */ DefaultHttp2FrameReader this$0;

    private DefaultHttp2FrameReader$HeadersContinuation(DefaultHttp2FrameReader defaultHttp2FrameReader) {
        this.this$0 = defaultHttp2FrameReader;
        this.builder = new DefaultHttp2FrameReader$HeadersBlockBuilder(defaultHttp2FrameReader);
    }

    public final void close() {
        this.builder.close();
    }

    public abstract int getStreamId();

    public final DefaultHttp2FrameReader$HeadersBlockBuilder headersBlockBuilder() {
        return this.builder;
    }

    public abstract void processFragment(boolean z, ByteBuf byteBuf, int i, Http2FrameListener http2FrameListener) throws Http2Exception;

    public /* synthetic */ DefaultHttp2FrameReader$HeadersContinuation(DefaultHttp2FrameReader defaultHttp2FrameReader, DefaultHttp2FrameReader$1 defaultHttp2FrameReader$1) {
        this(defaultHttp2FrameReader);
    }
}

package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2ConnectionEncoder$FlowControlledHeaders extends DefaultHttp2ConnectionEncoder$FlowControlledBase {
    private final boolean exclusive;
    private final boolean hasPriority;
    private final Http2Headers headers;
    private final int streamDependency;
    final /* synthetic */ DefaultHttp2ConnectionEncoder this$0;
    private final short weight;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHttp2ConnectionEncoder$FlowControlledHeaders(DefaultHttp2ConnectionEncoder defaultHttp2ConnectionEncoder, Http2Stream http2Stream, Http2Headers http2Headers, boolean z, int i, short s, boolean z2, int i2, boolean z3, ChannelPromise channelPromise) {
        super(defaultHttp2ConnectionEncoder, http2Stream, i2, z3, channelPromise.unvoid());
        this.this$0 = defaultHttp2ConnectionEncoder;
        this.headers = http2Headers;
        this.hasPriority = z;
        this.streamDependency = i;
        this.weight = s;
        this.exclusive = z2;
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled
    public void error(ChannelHandlerContext channelHandlerContext, Throwable th) {
        if (channelHandlerContext != null) {
            DefaultHttp2ConnectionEncoder.access$000(this.this$0).onError(channelHandlerContext, true, th);
        }
        this.promise.tryFailure(th);
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled
    public boolean merge(ChannelHandlerContext channelHandlerContext, Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlled) {
        return false;
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled
    public int size() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled
    public void write(ChannelHandlerContext channelHandlerContext, int i) {
        boolean zAccess$200 = DefaultHttp2ConnectionEncoder.access$200(this.stream, this.headers, DefaultHttp2ConnectionEncoder.access$100(this.this$0).isServer(), this.endOfStream);
        this.promise.addListener(this);
        if (DefaultHttp2ConnectionEncoder.access$400(DefaultHttp2ConnectionEncoder.access$300(this.this$0), channelHandlerContext, this.stream.id(), this.headers, this.hasPriority, this.streamDependency, this.weight, this.exclusive, this.padding, this.endOfStream, this.promise).cause() == null) {
            this.stream.headersSent(zAccess$200);
        }
    }
}

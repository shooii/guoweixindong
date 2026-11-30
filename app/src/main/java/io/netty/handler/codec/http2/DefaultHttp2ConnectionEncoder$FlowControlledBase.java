package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class DefaultHttp2ConnectionEncoder$FlowControlledBase implements Http2RemoteFlowController$FlowControlled, ChannelFutureListener {
    protected boolean endOfStream;
    protected int padding;
    protected ChannelPromise promise;
    protected final Http2Stream stream;
    final /* synthetic */ DefaultHttp2ConnectionEncoder this$0;

    public DefaultHttp2ConnectionEncoder$FlowControlledBase(DefaultHttp2ConnectionEncoder defaultHttp2ConnectionEncoder, Http2Stream http2Stream, int i, boolean z, ChannelPromise channelPromise) {
        this.this$0 = defaultHttp2ConnectionEncoder;
        ObjectUtil.checkPositiveOrZero(i, "padding");
        this.padding = i;
        this.endOfStream = z;
        this.stream = http2Stream;
        this.promise = channelPromise;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isSuccess()) {
            return;
        }
        error(this.this$0.flowController().channelHandlerContext(), channelFuture.cause());
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled
    public void writeComplete() {
        if (this.endOfStream) {
            DefaultHttp2ConnectionEncoder.access$000(this.this$0).closeStreamLocal(this.stream, this.promise);
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}

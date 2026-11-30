package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Http2RemoteFlowController$FlowControlled {
    void error(ChannelHandlerContext channelHandlerContext, Throwable th);

    boolean merge(ChannelHandlerContext channelHandlerContext, Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlled);

    int size();

    void write(ChannelHandlerContext channelHandlerContext, int i);

    void writeComplete();
}

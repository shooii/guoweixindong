package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.CoalescingBufferQueue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2ConnectionEncoder$FlowControlledData extends DefaultHttp2ConnectionEncoder$FlowControlledBase {
    private int dataSize;
    private final CoalescingBufferQueue queue;
    final /* synthetic */ DefaultHttp2ConnectionEncoder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHttp2ConnectionEncoder$FlowControlledData(DefaultHttp2ConnectionEncoder defaultHttp2ConnectionEncoder, Http2Stream http2Stream, ByteBuf byteBuf, int i, boolean z, ChannelPromise channelPromise) {
        super(defaultHttp2ConnectionEncoder, http2Stream, i, z, channelPromise);
        this.this$0 = defaultHttp2ConnectionEncoder;
        CoalescingBufferQueue coalescingBufferQueue = new CoalescingBufferQueue(channelPromise.channel());
        this.queue = coalescingBufferQueue;
        coalescingBufferQueue.add(byteBuf, channelPromise);
        this.dataSize = coalescingBufferQueue.readableBytes();
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled
    public void error(ChannelHandlerContext channelHandlerContext, Throwable th) {
        this.queue.releaseAndFailAll(th);
        DefaultHttp2ConnectionEncoder.access$000(this.this$0).onError(channelHandlerContext, true, th);
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled
    public boolean merge(ChannelHandlerContext channelHandlerContext, Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlled) {
        if (DefaultHttp2ConnectionEncoder$FlowControlledData.class != http2RemoteFlowController$FlowControlled.getClass()) {
            return false;
        }
        DefaultHttp2ConnectionEncoder$FlowControlledData defaultHttp2ConnectionEncoder$FlowControlledData = (DefaultHttp2ConnectionEncoder$FlowControlledData) http2RemoteFlowController$FlowControlled;
        if (Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE - defaultHttp2ConnectionEncoder$FlowControlledData.size() < size()) {
            return false;
        }
        defaultHttp2ConnectionEncoder$FlowControlledData.queue.copyTo(this.queue);
        this.dataSize = this.queue.readableBytes();
        this.padding = Math.max(this.padding, defaultHttp2ConnectionEncoder$FlowControlledData.padding);
        this.endOfStream = defaultHttp2ConnectionEncoder$FlowControlledData.endOfStream;
        return true;
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled
    public int size() {
        return this.dataSize + this.padding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$FlowControlled
    public void write(ChannelHandlerContext channelHandlerContext, int i) {
        int i2 = this.queue.readableBytes();
        boolean z = false;
        if (!this.endOfStream) {
            if (i2 == 0) {
                if (this.queue.isEmpty()) {
                    this.dataSize = 0;
                    this.padding = 0;
                    return;
                } else {
                    ChannelPromise channelPromiseAddListener = channelHandlerContext.newPromise().addListener(this);
                    channelHandlerContext.write(this.queue.remove(0, channelPromiseAddListener), channelPromiseAddListener);
                    return;
                }
            }
            if (i == 0) {
                return;
            }
        }
        int iMin = Math.min(i2, i);
        ChannelPromise channelPromiseAddListener2 = channelHandlerContext.newPromise().addListener(this);
        ByteBuf byteBufRemove = this.queue.remove(iMin, channelPromiseAddListener2);
        this.dataSize = this.queue.readableBytes();
        int iMin2 = Math.min(i - iMin, this.padding);
        this.padding -= iMin2;
        Http2FrameWriter http2FrameWriterFrameWriter = this.this$0.frameWriter();
        int iId = this.stream.id();
        if (this.endOfStream && size() == 0) {
            z = true;
        }
        http2FrameWriterFrameWriter.writeData(channelHandlerContext, iId, byteBufRemove, iMin2, z, channelPromiseAddListener2);
    }
}

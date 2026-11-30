package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
@Deprecated
public class Http2MultiplexCodec extends Http2FrameCodec {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    volatile ChannelHandlerContext ctx;
    private int idCount;
    private final ChannelHandler inboundStreamHandler;
    private boolean parentReadInProgress;
    private final Queue<AbstractHttp2StreamChannel> readCompletePendingQueue;
    private final ChannelHandler upgradeStreamHandler;

    public Http2MultiplexCodec(Http2ConnectionEncoder http2ConnectionEncoder, Http2ConnectionDecoder http2ConnectionDecoder, Http2Settings http2Settings, ChannelHandler channelHandler, ChannelHandler channelHandler2, boolean z, boolean z2) {
        super(http2ConnectionEncoder, http2ConnectionDecoder, http2Settings, z, z2);
        this.readCompletePendingQueue = new MaxCapacityQueue(new ArrayDeque(8), 100);
        this.inboundStreamHandler = channelHandler;
        this.upgradeStreamHandler = channelHandler2;
    }

    public static /* synthetic */ int access$004(Http2MultiplexCodec http2MultiplexCodec) {
        int i = http2MultiplexCodec.idCount + 1;
        http2MultiplexCodec.idCount = i;
        return i;
    }

    public static /* synthetic */ boolean access$100(Http2MultiplexCodec http2MultiplexCodec) {
        return http2MultiplexCodec.parentReadInProgress;
    }

    public static /* synthetic */ Queue access$200(Http2MultiplexCodec http2MultiplexCodec) {
        return http2MultiplexCodec.readCompletePendingQueue;
    }

    public static /* synthetic */ void access$300(Http2MultiplexCodec http2MultiplexCodec) {
        http2MultiplexCodec.processPendingReadCompleteQueue();
    }

    private void onHttp2GoAwayFrame(ChannelHandlerContext channelHandlerContext, Http2GoAwayFrame http2GoAwayFrame) {
        if (http2GoAwayFrame.lastStreamId() == Integer.MAX_VALUE) {
            return;
        }
        try {
            forEachActiveStream(new Http2MultiplexCodec$1(this, http2GoAwayFrame));
        } catch (Http2Exception e) {
            channelHandlerContext.fireExceptionCaught(e);
            channelHandlerContext.close();
        }
    }

    private void processPendingReadCompleteQueue() {
        this.parentReadInProgress = true;
        while (true) {
            try {
                AbstractHttp2StreamChannel abstractHttp2StreamChannelPoll = this.readCompletePendingQueue.poll();
                if (abstractHttp2StreamChannelPoll == null) {
                    this.parentReadInProgress = false;
                    this.readCompletePendingQueue.clear();
                    flush0(this.ctx);
                    return;
                }
                abstractHttp2StreamChannelPoll.fireChildReadComplete();
            } catch (Throwable th) {
                this.parentReadInProgress = false;
                this.readCompletePendingQueue.clear();
                flush0(this.ctx);
                throw th;
            }
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public final void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        this.parentReadInProgress = true;
        super.channelRead(channelHandlerContext, obj);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public final void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        processPendingReadCompleteQueue();
        channelReadComplete0(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.channel.ChannelInboundHandlerAdapter
    public final void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.channel().isWritable()) {
            forEachActiveStream(AbstractHttp2StreamChannel.WRITABLE_VISITOR);
        }
        super.channelWritabilityChanged(channelHandlerContext);
    }

    public final void flush0(ChannelHandlerContext channelHandlerContext) {
        flush(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void handlerAdded0(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.executor() == channelHandlerContext.channel().eventLoop()) {
            this.ctx = channelHandlerContext;
        } else {
            uk5.a("EventExecutor must be EventLoop of Channel");
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.handler.codec.ByteToMessageDecoder
    public final void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.handlerRemoved0(channelHandlerContext);
        this.readCompletePendingQueue.clear();
    }

    public final Http2StreamChannel newOutboundStream() {
        return new Http2MultiplexCodec$Http2MultiplexCodecStreamChannel(this, newStream(), null);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2Frame(ChannelHandlerContext channelHandlerContext, Http2Frame http2Frame) {
        if (http2Frame instanceof Http2StreamFrame) {
            Http2StreamFrame http2StreamFrame = (Http2StreamFrame) http2Frame;
            ((AbstractHttp2StreamChannel) ((Http2FrameCodec$DefaultHttp2FrameStream) http2StreamFrame.stream()).attachment).fireChildRead(http2StreamFrame);
        } else {
            if (http2Frame instanceof Http2GoAwayFrame) {
                onHttp2GoAwayFrame(channelHandlerContext, (Http2GoAwayFrame) http2Frame);
            }
            channelHandlerContext.fireChannelRead(http2Frame);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2FrameStreamException(ChannelHandlerContext channelHandlerContext, Http2FrameStreamException http2FrameStreamException) {
        AbstractHttp2StreamChannel abstractHttp2StreamChannel = (AbstractHttp2StreamChannel) ((Http2FrameCodec$DefaultHttp2FrameStream) http2FrameStreamException.stream()).attachment;
        try {
            abstractHttp2StreamChannel.pipeline().fireExceptionCaught(http2FrameStreamException.getCause());
        } finally {
            abstractHttp2StreamChannel.unsafe().closeForcibly();
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameCodec
    public final void onHttp2StreamStateChanged(ChannelHandlerContext channelHandlerContext, Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream) {
        Http2MultiplexCodec$Http2MultiplexCodecStreamChannel http2MultiplexCodec$Http2MultiplexCodecStreamChannel;
        AbstractHttp2StreamChannel abstractHttp2StreamChannel;
        int i = Http2MultiplexCodec$2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2FrameCodec$DefaultHttp2FrameStream.state().ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4 && (abstractHttp2StreamChannel = (AbstractHttp2StreamChannel) http2FrameCodec$DefaultHttp2FrameStream.attachment) != null) {
                    abstractHttp2StreamChannel.streamClosed();
                    return;
                }
                return;
            }
        } else if (http2FrameCodec$DefaultHttp2FrameStream.id() != 1) {
            return;
        }
        if (http2FrameCodec$DefaultHttp2FrameStream.attachment != null) {
            return;
        }
        if (http2FrameCodec$DefaultHttp2FrameStream.id() != 1 || connection().isServer()) {
            http2MultiplexCodec$Http2MultiplexCodecStreamChannel = new Http2MultiplexCodec$Http2MultiplexCodecStreamChannel(this, http2FrameCodec$DefaultHttp2FrameStream, this.inboundStreamHandler);
        } else {
            http2MultiplexCodec$Http2MultiplexCodecStreamChannel = new Http2MultiplexCodec$Http2MultiplexCodecStreamChannel(this, http2FrameCodec$DefaultHttp2FrameStream, this.upgradeStreamHandler);
            http2MultiplexCodec$Http2MultiplexCodecStreamChannel.closeOutbound();
        }
        ChannelFuture channelFutureRegister = channelHandlerContext.channel().eventLoop().register(http2MultiplexCodec$Http2MultiplexCodecStreamChannel);
        if (channelFutureRegister.isDone()) {
            Http2MultiplexHandler.registerDone(channelFutureRegister);
        } else {
            channelFutureRegister.addListener(Http2MultiplexHandler.CHILD_CHANNEL_REGISTRATION_LISTENER);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler
    public void onHttpClientUpgrade() throws Http2Exception {
        if (this.upgradeStreamHandler == null) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Client is misconfigured for upgrade requests", new Object[0]);
        }
        super.onHttpClientUpgrade();
    }
}

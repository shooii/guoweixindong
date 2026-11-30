package io.netty.handler.codec.http2;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ServerChannel;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;
import java.util.Queue;
import javax.net.ssl.SSLException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2MultiplexHandler extends Http2ChannelDuplexHandler {
    static final ChannelFutureListener CHILD_CHANNEL_REGISTRATION_LISTENER = new Http2MultiplexHandler$1();
    private volatile ChannelHandlerContext ctx;
    private int idCount;
    private final ChannelHandler inboundStreamHandler;
    private boolean parentReadInProgress;
    private final Queue<AbstractHttp2StreamChannel> readCompletePendingQueue;
    private final ChannelHandler upgradeStreamHandler;

    public Http2MultiplexHandler(ChannelHandler channelHandler, ChannelHandler channelHandler2) {
        this.readCompletePendingQueue = new MaxCapacityQueue(new ArrayDeque(8), 100);
        this.inboundStreamHandler = (ChannelHandler) ObjectUtil.checkNotNull(channelHandler, "inboundStreamHandler");
        this.upgradeStreamHandler = channelHandler2;
    }

    public static /* synthetic */ int access$004(Http2MultiplexHandler http2MultiplexHandler) {
        int i = http2MultiplexHandler.idCount + 1;
        http2MultiplexHandler.idCount = i;
        return i;
    }

    public static /* synthetic */ boolean access$100(Http2MultiplexHandler http2MultiplexHandler) {
        return http2MultiplexHandler.parentReadInProgress;
    }

    public static /* synthetic */ Queue access$200(Http2MultiplexHandler http2MultiplexHandler) {
        return http2MultiplexHandler.readCompletePendingQueue;
    }

    public static /* synthetic */ void access$300(Http2MultiplexHandler http2MultiplexHandler) {
        http2MultiplexHandler.processPendingReadCompleteQueue();
    }

    public static /* synthetic */ ChannelHandlerContext access$400(Http2MultiplexHandler http2MultiplexHandler) {
        return http2MultiplexHandler.ctx;
    }

    private static boolean isServer(ChannelHandlerContext channelHandlerContext) {
        return channelHandlerContext.channel().parent() instanceof ServerChannel;
    }

    private void onHttp2GoAwayFrame(ChannelHandlerContext channelHandlerContext, Http2GoAwayFrame http2GoAwayFrame) {
        if (http2GoAwayFrame.lastStreamId() == Integer.MAX_VALUE) {
            return;
        }
        try {
            forEachActiveStream(new Http2MultiplexHandler$3(this, http2GoAwayFrame, isServer(channelHandlerContext)));
        } catch (Http2Exception e) {
            channelHandlerContext.fireExceptionCaught(e);
            channelHandlerContext.close();
        }
    }

    private void processPendingReadCompleteQueue() {
        this.parentReadInProgress = true;
        AbstractHttp2StreamChannel abstractHttp2StreamChannelPoll = this.readCompletePendingQueue.poll();
        if (abstractHttp2StreamChannelPoll == null) {
            this.parentReadInProgress = false;
            return;
        }
        do {
            try {
                abstractHttp2StreamChannelPoll.fireChildReadComplete();
                abstractHttp2StreamChannelPoll = this.readCompletePendingQueue.poll();
            } finally {
                this.parentReadInProgress = false;
                this.readCompletePendingQueue.clear();
                this.ctx.flush();
            }
        } while (abstractHttp2StreamChannelPoll != null);
    }

    public static void registerDone(ChannelFuture channelFuture) {
        if (channelFuture.isSuccess()) {
            return;
        }
        Channel channel = channelFuture.channel();
        if (channel.isRegistered()) {
            channel.close();
        } else {
            channel.unsafe().closeForcibly();
        }
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        this.parentReadInProgress = true;
        if (!(obj instanceof Http2StreamFrame)) {
            if (obj instanceof Http2GoAwayFrame) {
                onHttp2GoAwayFrame(channelHandlerContext, (Http2GoAwayFrame) obj);
            }
            channelHandlerContext.fireChannelRead(obj);
        } else {
            if (obj instanceof Http2WindowUpdateFrame) {
                return;
            }
            Http2StreamFrame http2StreamFrame = (Http2StreamFrame) obj;
            AbstractHttp2StreamChannel abstractHttp2StreamChannel = (AbstractHttp2StreamChannel) ((Http2FrameCodec$DefaultHttp2FrameStream) http2StreamFrame.stream()).attachment;
            if (obj instanceof Http2ResetFrame) {
                abstractHttp2StreamChannel.pipeline().fireUserEventTriggered(obj);
            } else {
                abstractHttp2StreamChannel.fireChildRead(http2StreamFrame);
            }
        }
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        processPendingReadCompleteQueue();
        channelHandlerContext.fireChannelReadComplete();
    }

    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (channelHandlerContext.channel().isWritable()) {
            forEachActiveStream(AbstractHttp2StreamChannel.WRITABLE_VISITOR);
        }
        channelHandlerContext.fireChannelWritabilityChanged();
    }

    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        if (!(th instanceof Http2FrameStreamException)) {
            if (th.getCause() instanceof SSLException) {
                forEachActiveStream(new Http2MultiplexHandler$2(this, th));
            }
            channelHandlerContext.fireExceptionCaught(th);
        } else {
            AbstractHttp2StreamChannel abstractHttp2StreamChannel = (AbstractHttp2StreamChannel) ((Http2FrameCodec$DefaultHttp2FrameStream) ((Http2FrameStreamException) th).stream()).attachment;
            try {
                abstractHttp2StreamChannel.pipeline().fireExceptionCaught(th.getCause());
            } finally {
                abstractHttp2StreamChannel.unsafe().closeForcibly();
            }
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ChannelDuplexHandler
    public void handlerAdded0(ChannelHandlerContext channelHandlerContext) {
        if (channelHandlerContext.executor() == channelHandlerContext.channel().eventLoop()) {
            this.ctx = channelHandlerContext;
        } else {
            uk5.a("EventExecutor must be EventLoop of Channel");
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ChannelDuplexHandler
    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) {
        this.readCompletePendingQueue.clear();
    }

    public Http2StreamChannel newOutboundStream() {
        return new Http2MultiplexHandler$Http2MultiplexHandlerStreamChannel(this, (Http2FrameCodec$DefaultHttp2FrameStream) newStream(), null);
    }

    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        Http2MultiplexHandler$Http2MultiplexHandlerStreamChannel http2MultiplexHandler$Http2MultiplexHandlerStreamChannel;
        AbstractHttp2StreamChannel abstractHttp2StreamChannel;
        if (!(obj instanceof Http2FrameStreamEvent)) {
            channelHandlerContext.fireUserEventTriggered(obj);
            return;
        }
        Http2FrameStreamEvent http2FrameStreamEvent = (Http2FrameStreamEvent) obj;
        Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream = (Http2FrameCodec$DefaultHttp2FrameStream) http2FrameStreamEvent.stream();
        if (http2FrameStreamEvent.type() == Http2FrameStreamEvent$Type.State) {
            int i = Http2MultiplexHandler$4.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2FrameCodec$DefaultHttp2FrameStream.state().ordinal()];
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
            if (http2FrameCodec$DefaultHttp2FrameStream.id() != 1 || isServer(channelHandlerContext)) {
                http2MultiplexHandler$Http2MultiplexHandlerStreamChannel = new Http2MultiplexHandler$Http2MultiplexHandlerStreamChannel(this, http2FrameCodec$DefaultHttp2FrameStream, this.inboundStreamHandler);
            } else {
                if (this.upgradeStreamHandler == null) {
                    throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Client is misconfigured for upgrade requests", new Object[0]);
                }
                http2MultiplexHandler$Http2MultiplexHandlerStreamChannel = new Http2MultiplexHandler$Http2MultiplexHandlerStreamChannel(this, http2FrameCodec$DefaultHttp2FrameStream, this.upgradeStreamHandler);
                http2MultiplexHandler$Http2MultiplexHandlerStreamChannel.closeOutbound();
            }
            ChannelFuture channelFutureRegister = channelHandlerContext.channel().eventLoop().register(http2MultiplexHandler$Http2MultiplexHandlerStreamChannel);
            if (channelFutureRegister.isDone()) {
                registerDone(channelFutureRegister);
            } else {
                channelFutureRegister.addListener(CHILD_CHANNEL_REGISTRATION_LISTENER);
            }
        }
    }

    public Http2MultiplexHandler(ChannelHandler channelHandler) {
        this(channelHandler, null);
    }
}

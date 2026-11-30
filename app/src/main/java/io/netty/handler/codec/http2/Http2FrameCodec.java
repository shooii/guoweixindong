package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.UnsupportedMessageTypeException;
import io.netty.handler.codec.http.HttpServerUpgradeHandler$UpgradeEvent;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.internal.logging.InternalLogLevel;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2FrameCodec extends Http2ConnectionHandler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final InternalLogger LOG = InternalLoggerFactory.getInstance((Class<?>) Http2FrameCodec.class);
    ChannelHandlerContext ctx;
    private final IntObjectMap<Http2FrameCodec$DefaultHttp2FrameStream> frameStreamToInitializeMap;
    private final Integer initialFlowControlWindowSize;
    private int numBufferedStreams;
    protected final Http2Connection$PropertyKey streamKey;
    private final Http2Connection$PropertyKey upgradeKey;

    public Http2FrameCodec(Http2ConnectionEncoder http2ConnectionEncoder, Http2ConnectionDecoder http2ConnectionDecoder, Http2Settings http2Settings, boolean z, boolean z2) {
        super(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings, z, z2);
        this.frameStreamToInitializeMap = new IntObjectHashMap(8);
        http2ConnectionDecoder.frameListener(new Http2FrameCodec$FrameListener(this, null));
        connection().addListener(new Http2FrameCodec$ConnectionListener(this, null));
        ((Http2RemoteFlowController) connection().remote().flowController()).listener(new Http2FrameCodec$Http2RemoteFlowControllerListener(this, null));
        this.streamKey = connection().newKey();
        this.upgradeKey = connection().newKey();
        this.initialFlowControlWindowSize = http2Settings.initialWindowSize();
    }

    public static /* synthetic */ int access$310(Http2FrameCodec http2FrameCodec) {
        int i = http2FrameCodec.numBufferedStreams;
        http2FrameCodec.numBufferedStreams = i - 1;
        return i;
    }

    public static /* synthetic */ void access$400(Http2FrameCodec http2FrameCodec, ChannelFuture channelFuture, int i) {
        http2FrameCodec.handleHeaderFuture(channelFuture, i);
    }

    public static /* synthetic */ IntObjectMap access$600(Http2FrameCodec http2FrameCodec) {
        return http2FrameCodec.frameStreamToInitializeMap;
    }

    public static /* synthetic */ void access$700(Http2FrameCodec http2FrameCodec, Http2Stream http2Stream) {
        http2FrameCodec.onStreamActive0(http2Stream);
    }

    public static /* synthetic */ void access$800(Http2FrameCodec http2FrameCodec, ChannelHandlerContext channelHandlerContext, Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream, boolean z) {
        http2FrameCodec.onHttp2StreamWritabilityChanged(channelHandlerContext, http2FrameCodec$DefaultHttp2FrameStream, z);
    }

    private void handleHeaderFuture(ChannelFuture channelFuture, int i) {
        if (channelFuture.isSuccess()) {
            return;
        }
        this.frameStreamToInitializeMap.remove(i);
    }

    private void increaseInitialConnectionWindow(int i) throws Http2Exception {
        ((Http2LocalFlowController) connection().local().flowController()).incrementWindowSize(connection().connectionStream(), i);
    }

    private boolean initializeNewStream(ChannelHandlerContext channelHandlerContext, Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream, ChannelPromise channelPromise) {
        Http2Connection http2ConnectionConnection = connection();
        int iIncrementAndGetNextStreamId = http2ConnectionConnection.local().incrementAndGetNextStreamId();
        if (iIncrementAndGetNextStreamId < 0) {
            channelPromise.setFailure(new Http2NoMoreStreamIdsException());
            onHttp2Frame(channelHandlerContext, new DefaultHttp2GoAwayFrame(http2ConnectionConnection.isServer() ? Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE : 2147483646, Http2Error.NO_ERROR.code(), ByteBufUtil.writeAscii(channelHandlerContext.alloc(), "Stream IDs exhausted on local stream creation")));
            return false;
        }
        Http2FrameCodec$DefaultHttp2FrameStream.access$502(http2FrameCodec$DefaultHttp2FrameStream, iIncrementAndGetNextStreamId);
        this.frameStreamToInitializeMap.put(iIncrementAndGetNextStreamId, http2FrameCodec$DefaultHttp2FrameStream);
        return true;
    }

    private void onHttp2StreamWritabilityChanged(ChannelHandlerContext channelHandlerContext, Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream, boolean z) {
        channelHandlerContext.fireUserEventTriggered(http2FrameCodec$DefaultHttp2FrameStream.writabilityChanged);
    }

    private static void onHttp2UnknownStreamError(ChannelHandlerContext channelHandlerContext, Throwable th, Http2Exception$StreamException http2Exception$StreamException) {
        LOG.log(InternalLogLevel.DEBUG, "Stream exception thrown for unknown stream {}.", Integer.valueOf(http2Exception$StreamException.streamId()), th);
    }

    private void onStreamActive0(Http2Stream http2Stream) {
        if (http2Stream.id() == 1 || !connection().local().isValidStreamId(http2Stream.id())) {
            onHttp2StreamStateChanged(this.ctx, newStream().setStreamAndProperty(this.streamKey, http2Stream));
        }
    }

    private void onUpgradeEvent(ChannelHandlerContext channelHandlerContext, HttpServerUpgradeHandler$UpgradeEvent httpServerUpgradeHandler$UpgradeEvent) {
        channelHandlerContext.fireUserEventTriggered(httpServerUpgradeHandler$UpgradeEvent);
    }

    private void tryExpandConnectionFlowControlWindow(Http2Connection http2Connection) throws Http2Exception {
        if (this.initialFlowControlWindowSize != null) {
            Http2Stream http2StreamConnectionStream = http2Connection.connectionStream();
            Http2LocalFlowController http2LocalFlowController = (Http2LocalFlowController) http2Connection.local().flowController();
            int iIntValue = this.initialFlowControlWindowSize.intValue() - http2LocalFlowController.initialWindowSize(http2StreamConnectionStream);
            if (iIntValue > 0) {
                http2LocalFlowController.incrementWindowSize(http2StreamConnectionStream, Math.max(iIntValue << 1, iIntValue));
                flush(this.ctx);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void writeGoAwayFrame(ChannelHandlerContext channelHandlerContext, Http2GoAwayFrame http2GoAwayFrame, ChannelPromise channelPromise) {
        if (http2GoAwayFrame.lastStreamId() > -1) {
            http2GoAwayFrame.release();
            xm5.a("Last stream id must not be set on GOAWAY frame");
        } else {
            long jLastStreamCreated = ((long) connection().remote().lastStreamCreated()) + (((long) http2GoAwayFrame.extraStreamIds()) * 2);
            if (jLastStreamCreated > 2147483647L) {
                jLastStreamCreated = 2147483647L;
            }
            goAway(channelHandlerContext, (int) jLastStreamCreated, http2GoAwayFrame.errorCode(), http2GoAwayFrame.content(), channelPromise);
        }
    }

    private void writeHeadersFrame(ChannelHandlerContext channelHandlerContext, Http2HeadersFrame http2HeadersFrame, ChannelPromise channelPromise) {
        if (Http2CodecUtil.isStreamIdValid(http2HeadersFrame.stream().id())) {
            encoder().writeHeaders(channelHandlerContext, http2HeadersFrame.stream().id(), http2HeadersFrame.headers(), http2HeadersFrame.padding(), http2HeadersFrame.isEndStream(), channelPromise);
            return;
        }
        if (initializeNewStream(channelHandlerContext, (Http2FrameCodec$DefaultHttp2FrameStream) http2HeadersFrame.stream(), channelPromise)) {
            int iId = http2HeadersFrame.stream().id();
            encoder().writeHeaders(channelHandlerContext, iId, http2HeadersFrame.headers(), http2HeadersFrame.padding(), http2HeadersFrame.isEndStream(), channelPromise);
            if (channelPromise.isDone()) {
                handleHeaderFuture(channelPromise, iId);
            } else {
                this.numBufferedStreams++;
                channelPromise.addListener(new Http2FrameCodec$3(this, iId));
            }
        }
    }

    private void writePushPromise(ChannelHandlerContext channelHandlerContext, Http2PushPromiseFrame http2PushPromiseFrame, ChannelPromise channelPromise) {
        if (Http2CodecUtil.isStreamIdValid(http2PushPromiseFrame.pushStream().id())) {
            encoder().writePushPromise(channelHandlerContext, http2PushPromiseFrame.stream().id(), http2PushPromiseFrame.pushStream().id(), http2PushPromiseFrame.http2Headers(), http2PushPromiseFrame.padding(), channelPromise);
            return;
        }
        if (initializeNewStream(channelHandlerContext, (Http2FrameCodec$DefaultHttp2FrameStream) http2PushPromiseFrame.pushStream(), channelPromise)) {
            int iId = http2PushPromiseFrame.stream().id();
            encoder().writePushPromise(channelHandlerContext, iId, http2PushPromiseFrame.pushStream().id(), http2PushPromiseFrame.http2Headers(), http2PushPromiseFrame.padding(), channelPromise);
            if (channelPromise.isDone()) {
                handleHeaderFuture(channelPromise, iId);
            } else {
                this.numBufferedStreams++;
                channelPromise.addListener(new Http2FrameCodec$4(this, iId));
            }
        }
    }

    public final boolean consumeBytes(int i, int i2) throws Http2Exception {
        Http2Stream http2StreamStream = connection().stream(i);
        if (http2StreamStream != null && i == 1) {
            if (Boolean.TRUE.equals((Boolean) http2StreamStream.getProperty(this.upgradeKey))) {
                return false;
            }
        }
        return ((Http2LocalFlowController) connection().local().flowController()).consumeBytes(http2StreamStream, i2);
    }

    public final void forEachActiveStream(Http2FrameStreamVisitor http2FrameStreamVisitor) throws Http2Exception {
        if (connection().numActiveStreams() > 0) {
            connection().forEachActiveStream(new Http2FrameCodec$1(this, http2FrameStreamVisitor));
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler, io.netty.channel.ChannelHandlerAdapter
    public final void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
        super.handlerAdded(channelHandlerContext);
        handlerAdded0(channelHandlerContext);
        Http2Connection http2ConnectionConnection = connection();
        if (http2ConnectionConnection.isServer()) {
            tryExpandConnectionFlowControlWindow(http2ConnectionConnection);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler
    public final boolean isGracefulShutdownComplete() {
        return super.isGracefulShutdownComplete() && this.numBufferedStreams == 0;
    }

    public Http2FrameCodec$DefaultHttp2FrameStream newStream() {
        return new Http2FrameCodec$DefaultHttp2FrameStream();
    }

    public int numInitializingStreams() {
        return this.frameStreamToInitializeMap.size();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler
    public void onConnectionError(ChannelHandlerContext channelHandlerContext, boolean z, Throwable th, Http2Exception http2Exception) {
        if (!z) {
            channelHandlerContext.fireExceptionCaught(th);
        }
        super.onConnectionError(channelHandlerContext, z, th, http2Exception);
    }

    public void onHttp2Frame(ChannelHandlerContext channelHandlerContext, Http2Frame http2Frame) {
        channelHandlerContext.fireChannelRead(http2Frame);
    }

    public void onHttp2FrameStreamException(ChannelHandlerContext channelHandlerContext, Http2FrameStreamException http2FrameStreamException) {
        channelHandlerContext.fireExceptionCaught(http2FrameStreamException);
    }

    public void onHttp2StreamStateChanged(ChannelHandlerContext channelHandlerContext, Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream) {
        channelHandlerContext.fireUserEventTriggered(http2FrameCodec$DefaultHttp2FrameStream.stateChanged);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler
    public final void onStreamError(ChannelHandlerContext channelHandlerContext, boolean z, Throwable th, Http2Exception$StreamException http2Exception$StreamException) throws Http2Exception {
        Http2Stream http2StreamStream = connection().stream(http2Exception$StreamException.streamId());
        if (http2StreamStream == null) {
            onHttp2UnknownStreamError(channelHandlerContext, th, http2Exception$StreamException);
            super.onStreamError(channelHandlerContext, z, th, http2Exception$StreamException);
            return;
        }
        Http2FrameStream http2FrameStream = (Http2FrameStream) http2StreamStream.getProperty(this.streamKey);
        if (http2FrameStream == null) {
            LOG.warn("Stream exception thrown without stream object attached.", th);
            super.onStreamError(channelHandlerContext, z, th, http2Exception$StreamException);
        } else {
            if (z) {
                return;
            }
            onHttp2FrameStreamException(channelHandlerContext, new Http2FrameStreamException(http2FrameStream, http2Exception$StreamException.error(), th));
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public final void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (obj == Http2ConnectionPrefaceAndSettingsFrameWrittenEvent.INSTANCE) {
            tryExpandConnectionFlowControlWindow(connection());
            channelHandlerContext.executor().execute(new Http2FrameCodec$2(this, channelHandlerContext, obj));
            return;
        }
        if (!(obj instanceof HttpServerUpgradeHandler$UpgradeEvent)) {
            channelHandlerContext.fireUserEventTriggered(obj);
            return;
        }
        HttpServerUpgradeHandler$UpgradeEvent httpServerUpgradeHandler$UpgradeEvent = (HttpServerUpgradeHandler$UpgradeEvent) obj;
        try {
            onUpgradeEvent(channelHandlerContext, httpServerUpgradeHandler$UpgradeEvent.retain());
            Http2Stream http2StreamStream = connection().stream(1);
            if (http2StreamStream.getProperty(this.streamKey) == null) {
                onStreamActive0(http2StreamStream);
            }
            httpServerUpgradeHandler$UpgradeEvent.upgradeRequest().headers().setInt(HttpConversionUtil$ExtensionHeaderNames.STREAM_ID.text(), 1);
            http2StreamStream.setProperty(this.upgradeKey, Boolean.TRUE);
            InboundHttpToHttp2Adapter.handle(channelHandlerContext, connection(), decoder().frameListener(), httpServerUpgradeHandler$UpgradeEvent.upgradeRequest().mo57retain());
        } finally {
            httpServerUpgradeHandler$UpgradeEvent.release();
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) {
        if (obj instanceof Http2DataFrame) {
            Http2DataFrame http2DataFrame = (Http2DataFrame) obj;
            encoder().writeData(channelHandlerContext, http2DataFrame.stream().id(), http2DataFrame.content(), http2DataFrame.padding(), http2DataFrame.isEndStream(), channelPromise);
            return;
        }
        if (obj instanceof Http2HeadersFrame) {
            writeHeadersFrame(channelHandlerContext, (Http2HeadersFrame) obj, channelPromise);
            return;
        }
        if (obj instanceof Http2WindowUpdateFrame) {
            Http2WindowUpdateFrame http2WindowUpdateFrame = (Http2WindowUpdateFrame) obj;
            Http2FrameStream http2FrameStreamStream = http2WindowUpdateFrame.stream();
            try {
                if (http2FrameStreamStream == null) {
                    increaseInitialConnectionWindow(http2WindowUpdateFrame.windowSizeIncrement());
                } else {
                    consumeBytes(http2FrameStreamStream.id(), http2WindowUpdateFrame.windowSizeIncrement());
                }
                channelPromise.setSuccess();
                return;
            } catch (Throwable th) {
                channelPromise.setFailure(th);
                return;
            }
        }
        if (obj instanceof Http2ResetFrame) {
            Http2ResetFrame http2ResetFrame = (Http2ResetFrame) obj;
            if (connection().streamMayHaveExisted(http2ResetFrame.stream().id())) {
                encoder().writeRstStream(channelHandlerContext, http2ResetFrame.stream().id(), http2ResetFrame.errorCode(), channelPromise);
                return;
            } else {
                ReferenceCountUtil.release(http2ResetFrame);
                channelPromise.setFailure(Http2Exception.streamError(http2ResetFrame.stream().id(), Http2Error.PROTOCOL_ERROR, "Stream never existed", new Object[0]));
                return;
            }
        }
        if (obj instanceof Http2PingFrame) {
            Http2PingFrame http2PingFrame = (Http2PingFrame) obj;
            encoder().writePing(channelHandlerContext, http2PingFrame.ack(), http2PingFrame.content(), channelPromise);
            return;
        }
        if (obj instanceof Http2SettingsFrame) {
            encoder().writeSettings(channelHandlerContext, ((Http2SettingsFrame) obj).settings(), channelPromise);
            return;
        }
        if (obj instanceof Http2SettingsAckFrame) {
            encoder().writeSettingsAck(channelHandlerContext, channelPromise);
            return;
        }
        if (obj instanceof Http2GoAwayFrame) {
            writeGoAwayFrame(channelHandlerContext, (Http2GoAwayFrame) obj, channelPromise);
            return;
        }
        if (obj instanceof Http2PushPromiseFrame) {
            writePushPromise(channelHandlerContext, (Http2PushPromiseFrame) obj, channelPromise);
            return;
        }
        if (obj instanceof Http2PriorityFrame) {
            Http2PriorityFrame http2PriorityFrame = (Http2PriorityFrame) obj;
            encoder().writePriority(channelHandlerContext, http2PriorityFrame.stream().id(), http2PriorityFrame.streamDependency(), http2PriorityFrame.weight(), http2PriorityFrame.exclusive(), channelPromise);
        } else if (obj instanceof Http2UnknownFrame) {
            Http2UnknownFrame http2UnknownFrame = (Http2UnknownFrame) obj;
            encoder().writeFrame(channelHandlerContext, http2UnknownFrame.frameType(), http2UnknownFrame.stream().id(), http2UnknownFrame.flags(), http2UnknownFrame.content(), channelPromise);
        } else {
            if (obj instanceof Http2Frame) {
                ReferenceCountUtil.release(obj);
                throw new UnsupportedMessageTypeException(obj, (Class<?>[]) new Class[0]);
            }
            channelHandlerContext.write(obj, channelPromise);
        }
    }

    public void handlerAdded0(ChannelHandlerContext channelHandlerContext) throws Exception {
    }
}

package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.netty.util.AsciiString;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2ConnectionHandler extends ByteToMessageDecoder implements Http2LifecycleManager, ChannelOutboundHandler {
    private Http2ConnectionHandler$BaseDecoder byteDecoder;
    private ChannelFutureListener closeListener;
    private final Http2ConnectionDecoder decoder;
    private final boolean decoupleCloseAndGoAway;
    private final Http2ConnectionEncoder encoder;
    private final boolean flushPreface;
    private long gracefulShutdownTimeoutMillis;
    private final Http2Settings initialSettings;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) Http2ConnectionHandler.class);
    private static final Http2Headers HEADERS_TOO_LARGE_HEADERS = ReadOnlyHttp2Headers.serverHeaders(false, HttpResponseStatus.REQUEST_HEADER_FIELDS_TOO_LARGE.codeAsText(), new AsciiString[0]);
    private static final ByteBuf HTTP_1_X_BUF = Unpooled.unreleasableBuffer(Unpooled.wrappedBuffer(new byte[]{72, 84, 84, 80, 47, 49, 46})).asReadOnly();

    public Http2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, boolean z, boolean z2) {
        this.initialSettings = (Http2Settings) ObjectUtil.checkNotNull(http2Settings, "initialSettings");
        this.decoder = (Http2ConnectionDecoder) ObjectUtil.checkNotNull(http2ConnectionDecoder, "decoder");
        this.encoder = (Http2ConnectionEncoder) ObjectUtil.checkNotNull(http2ConnectionEncoder, "encoder");
        this.decoupleCloseAndGoAway = z;
        this.flushPreface = z2;
        if (http2ConnectionEncoder.connection() == http2ConnectionDecoder.connection()) {
            return;
        }
        xm5.a("Encoder and Decoder do not share the same connection object");
        throw null;
    }

    public static /* synthetic */ Http2ConnectionEncoder access$100(Http2ConnectionHandler http2ConnectionHandler) {
        return http2ConnectionHandler.encoder;
    }

    public static /* synthetic */ void access$1000(Http2ConnectionHandler http2ConnectionHandler, ChannelHandlerContext channelHandlerContext, ChannelFuture channelFuture) {
        http2ConnectionHandler.closeConnectionOnError(channelHandlerContext, channelFuture);
    }

    public static /* synthetic */ void access$1100(Http2ConnectionHandler http2ConnectionHandler, ChannelHandlerContext channelHandlerContext, Http2Stream http2Stream, ChannelFuture channelFuture) {
        http2ConnectionHandler.processRstStreamWriteResult(channelHandlerContext, http2Stream, channelFuture);
    }

    public static /* synthetic */ void access$1200(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf, ChannelFuture channelFuture) {
        processGoAwayWriteResult(channelHandlerContext, i, j, byteBuf, channelFuture);
    }

    public static /* synthetic */ ByteBuf access$200(Http2Connection http2Connection) {
        return clientPrefaceString(http2Connection);
    }

    public static /* synthetic */ Http2ConnectionHandler$BaseDecoder access$300(Http2ConnectionHandler http2ConnectionHandler) {
        return http2ConnectionHandler.byteDecoder;
    }

    public static /* synthetic */ Http2ConnectionHandler$BaseDecoder access$302(Http2ConnectionHandler http2ConnectionHandler, Http2ConnectionHandler$BaseDecoder http2ConnectionHandler$BaseDecoder) {
        http2ConnectionHandler.byteDecoder = http2ConnectionHandler$BaseDecoder;
        return http2ConnectionHandler$BaseDecoder;
    }

    public static /* synthetic */ boolean access$500(Http2ConnectionHandler http2ConnectionHandler) {
        return http2ConnectionHandler.flushPreface;
    }

    public static /* synthetic */ ByteBuf access$600() {
        return HTTP_1_X_BUF;
    }

    public static /* synthetic */ Http2Settings access$700(Http2ConnectionHandler http2ConnectionHandler) {
        return http2ConnectionHandler.initialSettings;
    }

    public static /* synthetic */ Http2ConnectionDecoder access$800(Http2ConnectionHandler http2ConnectionHandler) {
        return http2ConnectionHandler.decoder;
    }

    public static /* synthetic */ void access$900(Http2ConnectionHandler http2ConnectionHandler, ChannelFuture channelFuture) {
        http2ConnectionHandler.checkCloseConnection(channelFuture);
    }

    private void checkCloseConnection(ChannelFuture channelFuture) {
        if (this.closeListener == null || !isGracefulShutdownComplete()) {
            return;
        }
        ChannelFutureListener channelFutureListener = this.closeListener;
        this.closeListener = null;
        try {
            channelFutureListener.operationComplete(channelFuture);
        } catch (Exception e) {
            wk0.a("Close listener threw an unexpected exception", e);
        }
    }

    private static ByteBuf clientPrefaceString(Http2Connection http2Connection) {
        if (http2Connection.isServer()) {
            return Http2CodecUtil.connectionPrefaceBuf();
        }
        return null;
    }

    private void closeConnectionOnError(ChannelHandlerContext channelHandlerContext, ChannelFuture channelFuture) {
        if (channelFuture.isSuccess()) {
            return;
        }
        onConnectionError(channelHandlerContext, true, channelFuture.cause(), null);
    }

    private void doGracefulShutdown(ChannelHandlerContext channelHandlerContext, ChannelFuture channelFuture, ChannelPromise channelPromise) {
        ChannelFutureListener channelFutureListenerNewClosingChannelFutureListener = newClosingChannelFutureListener(channelHandlerContext, channelPromise);
        if (isGracefulShutdownComplete()) {
            channelFuture.addListener(channelFutureListenerNewClosingChannelFutureListener);
            return;
        }
        ChannelFutureListener channelFutureListener = this.closeListener;
        if (channelFutureListener == null) {
            this.closeListener = channelFutureListenerNewClosingChannelFutureListener;
        } else if (channelPromise != null) {
            this.closeListener = new Http2ConnectionHandler$1(this, channelFutureListener, channelFutureListenerNewClosingChannelFutureListener);
        }
    }

    private ChannelFutureListener newClosingChannelFutureListener(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        long j = this.gracefulShutdownTimeoutMillis;
        return j < 0 ? new Http2ConnectionHandler$ClosingChannelFutureListener(channelHandlerContext, channelPromise) : new Http2ConnectionHandler$ClosingChannelFutureListener(channelHandlerContext, channelPromise, j, TimeUnit.MILLISECONDS);
    }

    private boolean prefaceSent() {
        Http2ConnectionHandler$BaseDecoder http2ConnectionHandler$BaseDecoder = this.byteDecoder;
        return http2ConnectionHandler$BaseDecoder != null && http2ConnectionHandler$BaseDecoder.prefaceSent();
    }

    private static void processGoAwayWriteResult(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf, ChannelFuture channelFuture) {
        try {
            if (!channelFuture.isSuccess()) {
                InternalLogger internalLogger = logger;
                if (internalLogger.isDebugEnabled()) {
                    internalLogger.debug("{} Sending GOAWAY failed: lastStreamId '{}', errorCode '{}', debugData '{}'. Forcing shutdown of the connection.", channelHandlerContext.channel(), Integer.valueOf(i), Long.valueOf(j), byteBuf.toString(CharsetUtil.UTF_8), channelFuture.cause());
                }
                channelHandlerContext.close();
            } else if (j != Http2Error.NO_ERROR.code()) {
                InternalLogger internalLogger2 = logger;
                if (internalLogger2.isDebugEnabled()) {
                    internalLogger2.debug("{} Sent GOAWAY: lastStreamId '{}', errorCode '{}', debugData '{}'. Forcing shutdown of the connection.", channelHandlerContext.channel(), Integer.valueOf(i), Long.valueOf(j), byteBuf.toString(CharsetUtil.UTF_8), channelFuture.cause());
                }
                channelHandlerContext.close();
            }
        } finally {
            byteBuf.release();
        }
    }

    private void processRstStreamWriteResult(ChannelHandlerContext channelHandlerContext, Http2Stream http2Stream, ChannelFuture channelFuture) {
        if (channelFuture.isSuccess()) {
            closeStream(http2Stream, channelFuture);
        } else {
            onConnectionError(channelHandlerContext, true, channelFuture.cause(), null);
        }
    }

    private ChannelFuture resetStream(ChannelHandlerContext channelHandlerContext, Http2Stream http2Stream, long j, ChannelPromise channelPromise) {
        ChannelHandlerContext channelHandlerContext2;
        ChannelFuture success;
        ChannelPromise channelPromiseUnvoid = channelPromise.unvoid();
        if (http2Stream.isResetSent()) {
            return channelPromiseUnvoid.setSuccess();
        }
        http2Stream.resetSent();
        if (http2Stream.state() == Http2Stream$State.IDLE || !(!connection().local().created(http2Stream) || http2Stream.isHeadersSent() || http2Stream.isPushPromiseSent())) {
            channelHandlerContext2 = channelHandlerContext;
            success = channelPromiseUnvoid.setSuccess();
        } else {
            channelHandlerContext2 = channelHandlerContext;
            success = frameWriter().writeRstStream(channelHandlerContext2, http2Stream.id(), j, channelPromiseUnvoid);
        }
        if (success.isDone()) {
            processRstStreamWriteResult(channelHandlerContext2, http2Stream, success);
            return success;
        }
        success.addListener(new Http2ConnectionHandler$4(this, channelHandlerContext2, http2Stream));
        return success;
    }

    private ChannelFuture resetUnknownStream(ChannelHandlerContext channelHandlerContext, int i, long j, ChannelPromise channelPromise) {
        ChannelFuture channelFutureWriteRstStream = frameWriter().writeRstStream(channelHandlerContext, i, j, channelPromise);
        if (channelFutureWriteRstStream.isDone()) {
            closeConnectionOnError(channelHandlerContext, channelFutureWriteRstStream);
            return channelFutureWriteRstStream;
        }
        channelFutureWriteRstStream.addListener(new Http2ConnectionHandler$3(this, channelHandlerContext));
        return channelFutureWriteRstStream;
    }

    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.bind(socketAddress, channelPromise);
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        Http2ConnectionHandler$BaseDecoder http2ConnectionHandler$PrefaceDecoder = this.byteDecoder;
        if (http2ConnectionHandler$PrefaceDecoder == null) {
            http2ConnectionHandler$PrefaceDecoder = new Http2ConnectionHandler$PrefaceDecoder(this, channelHandlerContext);
            this.byteDecoder = http2ConnectionHandler$PrefaceDecoder;
        }
        http2ConnectionHandler$PrefaceDecoder.channelActive(channelHandlerContext);
        super.channelActive(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.channelInactive(channelHandlerContext);
        Http2ConnectionHandler$BaseDecoder http2ConnectionHandler$BaseDecoder = this.byteDecoder;
        if (http2ConnectionHandler$BaseDecoder != null) {
            http2ConnectionHandler$BaseDecoder.channelInactive(channelHandlerContext);
            this.byteDecoder = null;
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            channelReadComplete0(channelHandlerContext);
        } finally {
            flush(channelHandlerContext);
        }
    }

    public final void channelReadComplete0(ChannelHandlerContext channelHandlerContext) {
        discardSomeReadBytes();
        if (!channelHandlerContext.channel().config().isAutoRead()) {
            channelHandlerContext.read();
        }
        channelHandlerContext.fireChannelReadComplete();
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter
    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            if (channelHandlerContext.channel().isWritable()) {
                flush(channelHandlerContext);
            }
            this.encoder.flowController().channelWritabilityChanged();
        } finally {
            super.channelWritabilityChanged(channelHandlerContext);
        }
    }

    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        if (this.decoupleCloseAndGoAway) {
            channelHandlerContext.close(channelPromise);
            return;
        }
        ChannelPromise channelPromiseUnvoid = channelPromise.unvoid();
        if (!channelHandlerContext.channel().isActive() || !prefaceSent()) {
            channelHandlerContext.close(channelPromiseUnvoid);
            return;
        }
        ChannelFuture channelFutureWrite = connection().goAwaySent() ? channelHandlerContext.write(Unpooled.EMPTY_BUFFER) : goAway(channelHandlerContext, null, channelHandlerContext.newPromise());
        channelHandlerContext.flush();
        doGracefulShutdown(channelHandlerContext, channelFutureWrite, channelPromiseUnvoid);
    }

    @Override // io.netty.handler.codec.http2.Http2LifecycleManager
    public void closeStream(Http2Stream http2Stream, ChannelFuture channelFuture) {
        http2Stream.close();
        if (channelFuture.isDone()) {
            checkCloseConnection(channelFuture);
        } else {
            channelFuture.addListener(new Http2ConnectionHandler$2(this));
        }
    }

    @Override // io.netty.handler.codec.http2.Http2LifecycleManager
    public void closeStreamLocal(Http2Stream http2Stream, ChannelFuture channelFuture) {
        int i = Http2ConnectionHandler$6.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2Stream.state().ordinal()];
        if (i == 1 || i == 2) {
            http2Stream.closeLocalSide();
        } else {
            closeStream(http2Stream, channelFuture);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2LifecycleManager
    public void closeStreamRemote(Http2Stream http2Stream, ChannelFuture channelFuture) {
        int i = Http2ConnectionHandler$6.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2Stream.state().ordinal()];
        if (i == 2 || i == 3) {
            http2Stream.closeRemoteSide();
        } else {
            closeStream(http2Stream, channelFuture);
        }
    }

    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
    }

    public Http2Connection connection() {
        return this.encoder.connection();
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        this.byteDecoder.decode(channelHandlerContext, byteBuf, list);
    }

    public Http2ConnectionDecoder decoder() {
        return this.decoder;
    }

    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.deregister(channelPromise);
    }

    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.disconnect(channelPromise);
    }

    public Http2ConnectionEncoder encoder() {
        return this.encoder;
    }

    @Override // io.netty.channel.ChannelInboundHandlerAdapter, io.netty.channel.ChannelHandlerAdapter
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        if (Http2CodecUtil.getEmbeddedHttp2Exception(th) != null) {
            onError(channelHandlerContext, false, th);
        } else {
            super.exceptionCaught(channelHandlerContext, th);
        }
    }

    public void flush(ChannelHandlerContext channelHandlerContext) {
        try {
            this.encoder.flowController().writePendingBytes();
            channelHandlerContext.flush();
        } catch (Http2Exception e) {
            onError(channelHandlerContext, true, e);
        } catch (Throwable th) {
            onError(channelHandlerContext, true, Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, th, "Error flushing", new Object[0]));
        }
    }

    public Http2FrameWriter frameWriter() {
        return encoder().frameWriter();
    }

    @Override // io.netty.handler.codec.http2.Http2LifecycleManager
    public ChannelFuture goAway(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf, ChannelPromise channelPromise) {
        ChannelPromise channelPromiseUnvoid = channelPromise.unvoid();
        try {
            if (!connection().goAwaySent(i, j, byteBuf)) {
                byteBuf.release();
                channelPromiseUnvoid.trySuccess();
                return channelPromiseUnvoid;
            }
            byteBuf.retain();
            ChannelFuture channelFutureWriteGoAway = frameWriter().writeGoAway(channelHandlerContext, i, j, byteBuf, channelPromiseUnvoid);
            if (channelFutureWriteGoAway.isDone()) {
                processGoAwayWriteResult(channelHandlerContext, i, j, byteBuf, channelFutureWriteGoAway);
                return channelFutureWriteGoAway;
            }
            channelFutureWriteGoAway.addListener(new Http2ConnectionHandler$5(this, channelHandlerContext, i, j, byteBuf));
            return channelFutureWriteGoAway;
        } catch (Throwable th) {
            byteBuf.release();
            channelPromiseUnvoid.tryFailure(th);
            return channelPromiseUnvoid;
        }
    }

    public void gracefulShutdownTimeoutMillis(long j) {
        if (j >= -1) {
            this.gracefulShutdownTimeoutMillis = j;
            return;
        }
        throw new IllegalArgumentException("gracefulShutdownTimeoutMillis: " + j + " (expected: -1 for indefinite or >= 0)");
    }

    public void handleServerHeaderDecodeSizeError(ChannelHandlerContext channelHandlerContext, Http2Stream http2Stream) {
        encoder().writeHeaders(channelHandlerContext, http2Stream.id(), HEADERS_TOO_LARGE_HEADERS, 0, true, channelHandlerContext.newPromise());
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.encoder.lifecycleManager(this);
        this.decoder.lifecycleManager(this);
        this.encoder.flowController().channelHandlerContext(channelHandlerContext);
        this.decoder.flowController().channelHandlerContext(channelHandlerContext);
        this.byteDecoder = new Http2ConnectionHandler$PrefaceDecoder(this, channelHandlerContext);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void handlerRemoved0(ChannelHandlerContext channelHandlerContext) throws Exception {
        Http2ConnectionHandler$BaseDecoder http2ConnectionHandler$BaseDecoder = this.byteDecoder;
        if (http2ConnectionHandler$BaseDecoder != null) {
            http2ConnectionHandler$BaseDecoder.handlerRemoved(channelHandlerContext);
            this.byteDecoder = null;
        }
    }

    public boolean isGracefulShutdownComplete() {
        return connection().numActiveStreams() == 0;
    }

    public void onConnectionError(ChannelHandlerContext channelHandlerContext, boolean z, Throwable th, Http2Exception http2Exception) {
        if (http2Exception == null) {
            http2Exception = new Http2Exception(Http2Error.INTERNAL_ERROR, th.getMessage(), th);
        }
        ChannelPromise channelPromiseNewPromise = channelHandlerContext.newPromise();
        ChannelFuture channelFutureGoAway = goAway(channelHandlerContext, http2Exception, channelHandlerContext.newPromise());
        if (http2Exception.shutdownHint() == Http2Exception$ShutdownHint.GRACEFUL_SHUTDOWN) {
            doGracefulShutdown(channelHandlerContext, channelFutureGoAway, channelPromiseNewPromise);
        } else {
            channelFutureGoAway.addListener(newClosingChannelFutureListener(channelHandlerContext, channelPromiseNewPromise));
        }
    }

    @Override // io.netty.handler.codec.http2.Http2LifecycleManager
    public void onError(ChannelHandlerContext channelHandlerContext, boolean z, Throwable th) throws Http2Exception {
        Http2Exception embeddedHttp2Exception = Http2CodecUtil.getEmbeddedHttp2Exception(th);
        if (Http2Exception.isStreamError(embeddedHttp2Exception)) {
            onStreamError(channelHandlerContext, z, th, (Http2Exception$StreamException) embeddedHttp2Exception);
        } else if (embeddedHttp2Exception instanceof Http2Exception$CompositeStreamException) {
            Iterator<Http2Exception$StreamException> it = ((Http2Exception$CompositeStreamException) embeddedHttp2Exception).iterator();
            while (it.hasNext()) {
                onStreamError(channelHandlerContext, z, th, it.next());
            }
        } else {
            onConnectionError(channelHandlerContext, z, th, embeddedHttp2Exception);
        }
        channelHandlerContext.flush();
    }

    public void onHttpClientUpgrade() throws Http2Exception {
        if (connection().isServer()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Client-side HTTP upgrade requested for a server", new Object[0]);
        }
        if (!prefaceSent()) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "HTTP upgrade must occur after preface was sent", new Object[0]);
        }
        if (this.decoder.prefaceReceived()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "HTTP upgrade must occur before HTTP/2 preface is received", new Object[0]);
        }
        connection().local().createStream(1, true);
    }

    public void onHttpServerUpgrade(Http2Settings http2Settings) throws Http2Exception {
        if (!connection().isServer()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server-side HTTP upgrade requested for a client", new Object[0]);
        }
        if (!prefaceSent()) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "HTTP upgrade must occur after preface was sent", new Object[0]);
        }
        if (this.decoder.prefaceReceived()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "HTTP upgrade must occur before HTTP/2 preface is received", new Object[0]);
        }
        this.encoder.remoteSettings(http2Settings);
        connection().remote().createStream(1, true);
    }

    public void onStreamError(ChannelHandlerContext channelHandlerContext, boolean z, Throwable th, Http2Exception$StreamException http2Exception$StreamException) throws Http2Exception {
        Http2Stream http2StreamCreateStream;
        int iStreamId = http2Exception$StreamException.streamId();
        Http2Stream http2StreamStream = connection().stream(iStreamId);
        if ((http2Exception$StreamException instanceof Http2Exception$HeaderListSizeException) && ((Http2Exception$HeaderListSizeException) http2Exception$StreamException).duringDecode() && connection().isServer()) {
            if (http2StreamStream == null) {
                try {
                    http2StreamCreateStream = this.encoder.connection().remote().createStream(iStreamId, true);
                } catch (Http2Exception unused) {
                    resetUnknownStream(channelHandlerContext, iStreamId, http2Exception$StreamException.error().code(), channelHandlerContext.newPromise());
                    return;
                }
            } else {
                http2StreamCreateStream = http2StreamStream;
            }
            if (http2StreamCreateStream != null && !http2StreamCreateStream.isHeadersSent()) {
                try {
                    handleServerHeaderDecodeSizeError(channelHandlerContext, http2StreamCreateStream);
                } catch (Throwable th2) {
                    onError(channelHandlerContext, z, Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, th2, "Error DecodeSizeError", new Object[0]));
                }
            }
            http2StreamStream = http2StreamCreateStream;
        } else {
            iStreamId = iStreamId;
        }
        if (http2StreamStream != null) {
            resetStream(channelHandlerContext, http2StreamStream, http2Exception$StreamException.error().code(), channelHandlerContext.newPromise());
        } else if (!z || connection().local().mayHaveCreatedStream(iStreamId)) {
            resetUnknownStream(channelHandlerContext, iStreamId, http2Exception$StreamException.error().code(), channelHandlerContext.newPromise());
        }
    }

    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.read();
    }

    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        channelHandlerContext.write(obj, channelPromise);
    }

    public long gracefulShutdownTimeoutMillis() {
        return this.gracefulShutdownTimeoutMillis;
    }

    public Http2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings, boolean z) {
        this(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings, z, true);
    }

    public Http2ConnectionHandler(Http2ConnectionDecoder http2ConnectionDecoder, Http2ConnectionEncoder http2ConnectionEncoder, Http2Settings http2Settings) {
        this(http2ConnectionDecoder, http2ConnectionEncoder, http2Settings, false);
    }

    private ChannelFuture goAway(ChannelHandlerContext channelHandlerContext, Http2Exception http2Exception, ChannelPromise channelPromise) {
        return goAway(channelHandlerContext, (http2Exception == null || http2Exception.shutdownHint() != Http2Exception$ShutdownHint.HARD_SHUTDOWN) ? connection().remote().lastStreamCreated() : Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE, (http2Exception != null ? http2Exception.error() : Http2Error.NO_ERROR).code(), Http2CodecUtil.toByteBuf(channelHandlerContext, http2Exception), channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2LifecycleManager
    public ChannelFuture resetStream(ChannelHandlerContext channelHandlerContext, int i, long j, ChannelPromise channelPromise) {
        Http2Stream http2StreamStream = connection().stream(i);
        if (http2StreamStream == null) {
            return resetUnknownStream(channelHandlerContext, i, j, channelPromise.unvoid());
        }
        return resetStream(channelHandlerContext, http2StreamStream, j, channelPromise);
    }
}

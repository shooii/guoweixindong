package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpStatusClass;
import io.netty.util.internal.ObjectUtil;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2ConnectionEncoder implements Http2ConnectionEncoder, Http2SettingsReceivedConsumer {
    private final Http2Connection connection;
    private final Http2FrameWriter frameWriter;
    private Http2LifecycleManager lifecycleManager;
    private final Queue<Http2Settings> outstandingLocalSettingsQueue = new ArrayDeque(4);
    private Queue<Http2Settings> outstandingRemoteSettingsQueue;

    public DefaultHttp2ConnectionEncoder(Http2Connection http2Connection, Http2FrameWriter http2FrameWriter) {
        this.connection = (Http2Connection) ObjectUtil.checkNotNull(http2Connection, "connection");
        this.frameWriter = (Http2FrameWriter) ObjectUtil.checkNotNull(http2FrameWriter, "frameWriter");
        if (http2Connection.remote().flowController() == null) {
            http2Connection.remote().flowController(new DefaultHttp2RemoteFlowController(http2Connection));
        }
    }

    public static /* synthetic */ Http2LifecycleManager access$000(DefaultHttp2ConnectionEncoder defaultHttp2ConnectionEncoder) {
        return defaultHttp2ConnectionEncoder.lifecycleManager;
    }

    public static /* synthetic */ Http2Connection access$100(DefaultHttp2ConnectionEncoder defaultHttp2ConnectionEncoder) {
        return defaultHttp2ConnectionEncoder.connection;
    }

    public static /* synthetic */ boolean access$200(Http2Stream http2Stream, Http2Headers http2Headers, boolean z, boolean z2) {
        return validateHeadersSentState(http2Stream, http2Headers, z, z2);
    }

    public static /* synthetic */ Http2FrameWriter access$300(DefaultHttp2ConnectionEncoder defaultHttp2ConnectionEncoder) {
        return defaultHttp2ConnectionEncoder.frameWriter;
    }

    public static /* synthetic */ ChannelFuture access$400(Http2FrameWriter http2FrameWriter, ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, boolean z, int i2, short s, boolean z2, int i3, boolean z3, ChannelPromise channelPromise) {
        return sendHeaders(http2FrameWriter, channelHandlerContext, i, http2Headers, z, i2, s, z2, i3, z3, channelPromise);
    }

    private void notifyLifecycleManagerOnError(ChannelFuture channelFuture, ChannelHandlerContext channelHandlerContext) {
        channelFuture.addListener(new DefaultHttp2ConnectionEncoder$1(this, channelHandlerContext));
    }

    private Http2Stream requireStream(int i) {
        String str;
        Http2Stream http2StreamStream = this.connection.stream(i);
        if (http2StreamStream != null) {
            return http2StreamStream;
        }
        if (this.connection.streamMayHaveExisted(i)) {
            str = "Stream no longer exists: " + i;
        } else {
            str = "Stream does not exist: " + i;
        }
        xm5.a(str);
        return null;
    }

    private static ChannelFuture sendHeaders(Http2FrameWriter http2FrameWriter, ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, boolean z, int i2, short s, boolean z2, int i3, boolean z3, ChannelPromise channelPromise) {
        return z ? http2FrameWriter.writeHeaders(channelHandlerContext, i, http2Headers, i2, s, z2, i3, z3, channelPromise) : http2FrameWriter.writeHeaders(channelHandlerContext, i, http2Headers, i3, z3, channelPromise);
    }

    private static boolean validateHeadersSentState(Http2Stream http2Stream, Http2Headers http2Headers, boolean z, boolean z2) {
        boolean z3 = z && HttpStatusClass.valueOf(http2Headers.status()) == HttpStatusClass.INFORMATIONAL;
        if (((!z3 && z2) || !http2Stream.isHeadersSent()) && !http2Stream.isTrailersSent()) {
            return z3;
        }
        throw new IllegalStateException("Stream " + http2Stream.id() + " sent too many headers EOS: " + z2);
    }

    private ChannelFuture writeHeaders0(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, boolean z, int i2, short s, boolean z2, int i3, boolean z3, ChannelPromise channelPromise) {
        ChannelPromise channelPromiseUnvoid = channelPromise;
        try {
            Http2Stream http2StreamStream = this.connection.stream(i);
            try {
                if (http2StreamStream == null) {
                    try {
                        http2StreamStream = this.connection.local().createStream(i, false);
                    } catch (Http2Exception e) {
                        if (!this.connection.remote().mayHaveCreatedStream(i)) {
                            throw e;
                        }
                        channelPromiseUnvoid.tryFailure(new IllegalStateException("Stream no longer exists: " + i, e));
                        return channelPromiseUnvoid;
                    }
                } else {
                    int i4 = DefaultHttp2ConnectionEncoder$2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2StreamStream.state().ordinal()];
                    if (i4 != 1 && i4 != 2) {
                        if (i4 != 3) {
                            throw new IllegalStateException("Stream " + http2StreamStream.id() + " in unexpected state " + http2StreamStream.state());
                        }
                        http2StreamStream.open(z3);
                    }
                }
                Http2RemoteFlowController http2RemoteFlowControllerFlowController = flowController();
                if (z3 && http2RemoteFlowControllerFlowController.hasFlowControlled(http2StreamStream)) {
                    Http2Stream http2Stream = http2StreamStream;
                    http2RemoteFlowControllerFlowController.addFlowControlled(http2Stream, new DefaultHttp2ConnectionEncoder$FlowControlledHeaders(this, http2Stream, http2Headers, z, i2, s, z2, i3, true, channelPromiseUnvoid));
                    return channelPromise;
                }
                Http2Stream http2Stream2 = http2StreamStream;
                channelPromiseUnvoid = channelPromise.unvoid();
                boolean zValidateHeadersSentState = validateHeadersSentState(http2Stream2, http2Headers, this.connection.isServer(), z3);
                try {
                    ChannelFuture channelFutureSendHeaders = sendHeaders(this.frameWriter, channelHandlerContext, i, http2Headers, z, i2, s, z2, i3, z3, channelPromiseUnvoid);
                    Throwable thCause = channelFutureSendHeaders.cause();
                    if (thCause == null) {
                        http2Stream2.headersSent(zValidateHeadersSentState);
                        if (!channelFutureSendHeaders.isSuccess()) {
                            notifyLifecycleManagerOnError(channelFutureSendHeaders, channelHandlerContext);
                        }
                    } else {
                        this.lifecycleManager.onError(channelHandlerContext, true, thCause);
                    }
                    if (z3) {
                        this.lifecycleManager.closeStreamLocal(http2Stream2, channelFutureSendHeaders);
                    }
                    return channelFutureSendHeaders;
                } catch (Throwable th) {
                    th = th;
                    this.lifecycleManager.onError(channelHandlerContext, true, th);
                    channelPromiseUnvoid.tryFailure(th);
                    return channelPromiseUnvoid;
                }
            } catch (Throwable th2) {
                th = th2;
                this.lifecycleManager.onError(channelHandlerContext, true, th);
                channelPromiseUnvoid.tryFailure(th);
                return channelPromiseUnvoid;
            }
        } catch (Throwable th3) {
            th = th3;
            channelPromiseUnvoid = channelPromise;
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.frameWriter.close();
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public Http2FrameWriter$Configuration configuration() {
        return this.frameWriter.configuration();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionEncoder
    public Http2Connection connection() {
        return this.connection;
    }

    @Override // io.netty.handler.codec.http2.Http2SettingsReceivedConsumer
    public void consumeReceivedSettings(Http2Settings http2Settings) {
        Queue arrayDeque = this.outstandingRemoteSettingsQueue;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque(2);
            this.outstandingRemoteSettingsQueue = arrayDeque;
        }
        arrayDeque.add(http2Settings);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionEncoder
    public final Http2RemoteFlowController flowController() {
        return (Http2RemoteFlowController) connection().remote().flowController();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionEncoder
    public Http2FrameWriter frameWriter() {
        return this.frameWriter;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionEncoder
    public void lifecycleManager(Http2LifecycleManager http2LifecycleManager) {
        this.lifecycleManager = (Http2LifecycleManager) ObjectUtil.checkNotNull(http2LifecycleManager, "lifecycleManager");
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionEncoder
    public Http2Settings pollSentSettings() {
        return this.outstandingLocalSettingsQueue.poll();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionEncoder
    public void remoteSettings(Http2Settings http2Settings) throws Http2Exception {
        Boolean boolPushEnabled = http2Settings.pushEnabled();
        Http2FrameWriter$Configuration http2FrameWriter$ConfigurationConfiguration = configuration();
        Http2HeadersEncoder$Configuration http2HeadersEncoder$ConfigurationHeadersConfiguration = http2FrameWriter$ConfigurationConfiguration.headersConfiguration();
        Http2FrameSizePolicy http2FrameSizePolicyFrameSizePolicy = http2FrameWriter$ConfigurationConfiguration.frameSizePolicy();
        if (boolPushEnabled != null) {
            if (!this.connection.isServer() && boolPushEnabled.booleanValue()) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Client received a value of ENABLE_PUSH specified to other than 0", new Object[0]);
            }
            this.connection.remote().allowPushTo(boolPushEnabled.booleanValue());
        }
        Long lMaxConcurrentStreams = http2Settings.maxConcurrentStreams();
        if (lMaxConcurrentStreams != null) {
            this.connection.local().maxActiveStreams((int) Math.min(lMaxConcurrentStreams.longValue(), 2147483647L));
        }
        Long lHeaderTableSize = http2Settings.headerTableSize();
        if (lHeaderTableSize != null) {
            http2HeadersEncoder$ConfigurationHeadersConfiguration.maxHeaderTableSize((int) Math.min(lHeaderTableSize.longValue(), 2147483647L));
        }
        Long lMaxHeaderListSize = http2Settings.maxHeaderListSize();
        if (lMaxHeaderListSize != null) {
            http2HeadersEncoder$ConfigurationHeadersConfiguration.maxHeaderListSize(lMaxHeaderListSize.longValue());
        }
        Integer numMaxFrameSize = http2Settings.maxFrameSize();
        if (numMaxFrameSize != null) {
            http2FrameSizePolicyFrameSizePolicy.maxFrameSize(numMaxFrameSize.intValue());
        }
        Integer numInitialWindowSize = http2Settings.initialWindowSize();
        if (numInitialWindowSize != null) {
            flowController().initialWindowSize(numInitialWindowSize.intValue());
        }
    }

    @Override // io.netty.handler.codec.http2.Http2DataWriter
    public ChannelFuture writeData(ChannelHandlerContext channelHandlerContext, int i, ByteBuf byteBuf, int i2, boolean z, ChannelPromise channelPromise) {
        Throwable th;
        ChannelPromise channelPromiseUnvoid = channelPromise.unvoid();
        try {
            Http2Stream http2StreamRequireStream = requireStream(i);
            int i3 = DefaultHttp2ConnectionEncoder$2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2StreamRequireStream.state().ordinal()];
            if (i3 == 1 || i3 == 2) {
                flowController().addFlowControlled(http2StreamRequireStream, new DefaultHttp2ConnectionEncoder$FlowControlledData(this, http2StreamRequireStream, byteBuf, i2, z, channelPromiseUnvoid));
                return channelPromiseUnvoid;
            }
            try {
                throw new IllegalStateException("Stream " + http2StreamRequireStream.id() + " in unexpected state " + http2StreamRequireStream.state());
            } catch (Throwable th2) {
                th = th2;
                byteBuf.release();
                return channelPromiseUnvoid.setFailure(th);
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionEncoder, io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeFrame(ChannelHandlerContext channelHandlerContext, byte b, int i, Http2Flags http2Flags, ByteBuf byteBuf, ChannelPromise channelPromise) {
        return this.frameWriter.writeFrame(channelHandlerContext, b, i, http2Flags, byteBuf, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeGoAway(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf, ChannelPromise channelPromise) {
        return this.lifecycleManager.goAway(channelHandlerContext, i, j, byteBuf, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, short s, boolean z, int i3, boolean z2, ChannelPromise channelPromise) {
        return writeHeaders0(channelHandlerContext, i, http2Headers, true, i2, s, z, i3, z2, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePing(ChannelHandlerContext channelHandlerContext, boolean z, long j, ChannelPromise channelPromise) {
        return this.frameWriter.writePing(channelHandlerContext, z, j, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePriority(ChannelHandlerContext channelHandlerContext, int i, int i2, short s, boolean z, ChannelPromise channelPromise) {
        return this.frameWriter.writePriority(channelHandlerContext, i, i2, s, z, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePushPromise(ChannelHandlerContext channelHandlerContext, int i, int i2, Http2Headers http2Headers, int i3, ChannelPromise channelPromise) {
        Throwable th;
        ChannelPromise channelPromiseUnvoid;
        try {
            if (this.connection.goAwayReceived()) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Sending PUSH_PROMISE after GO_AWAY received.", new Object[0]);
            }
            Http2Stream http2StreamRequireStream = requireStream(i);
            this.connection.local().reservePushStream(i2, http2StreamRequireStream);
            channelPromiseUnvoid = channelPromise.unvoid();
            try {
                ChannelFuture channelFutureWritePushPromise = this.frameWriter.writePushPromise(channelHandlerContext, i, i2, http2Headers, i3, channelPromiseUnvoid);
                Throwable thCause = channelFutureWritePushPromise.cause();
                if (thCause != null) {
                    this.lifecycleManager.onError(channelHandlerContext, true, thCause);
                    return channelFutureWritePushPromise;
                }
                http2StreamRequireStream.pushPromiseSent();
                if (channelFutureWritePushPromise.isSuccess()) {
                    return channelFutureWritePushPromise;
                }
                notifyLifecycleManagerOnError(channelFutureWritePushPromise, channelHandlerContext);
                return channelFutureWritePushPromise;
            } catch (Throwable th2) {
                th = th2;
                this.lifecycleManager.onError(channelHandlerContext, true, th);
                channelPromiseUnvoid.tryFailure(th);
                return channelPromiseUnvoid;
            }
        } catch (Throwable th3) {
            th = th3;
            channelPromiseUnvoid = channelPromise;
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeRstStream(ChannelHandlerContext channelHandlerContext, int i, long j, ChannelPromise channelPromise) {
        return this.lifecycleManager.resetStream(channelHandlerContext, i, j, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeSettings(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings, ChannelPromise channelPromise) {
        this.outstandingLocalSettingsQueue.add(http2Settings);
        try {
            if (http2Settings.pushEnabled() != null && this.connection.isServer()) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server sending SETTINGS frame with ENABLE_PUSH specified", new Object[0]);
            }
            return this.frameWriter.writeSettings(channelHandlerContext, http2Settings, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeSettingsAck(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        Queue<Http2Settings> queue = this.outstandingRemoteSettingsQueue;
        if (queue == null) {
            return this.frameWriter.writeSettingsAck(channelHandlerContext, channelPromise);
        }
        Http2Settings http2SettingsPoll = queue.poll();
        if (http2SettingsPoll == null) {
            return channelPromise.setFailure(new Http2Exception(Http2Error.INTERNAL_ERROR, "attempted to write a SETTINGS ACK with no  pending SETTINGS"));
        }
        Http2CodecUtil$SimpleChannelPromiseAggregator http2CodecUtil$SimpleChannelPromiseAggregator = new Http2CodecUtil$SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        this.frameWriter.writeSettingsAck(channelHandlerContext, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
        ChannelPromise channelPromiseNewPromise = http2CodecUtil$SimpleChannelPromiseAggregator.newPromise();
        try {
            remoteSettings(http2SettingsPoll);
            channelPromiseNewPromise.setSuccess();
        } catch (Throwable th) {
            channelPromiseNewPromise.setFailure(th);
            this.lifecycleManager.onError(channelHandlerContext, true, th);
        }
        return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeWindowUpdate(ChannelHandlerContext channelHandlerContext, int i, int i2, ChannelPromise channelPromise) {
        return channelPromise.setFailure(new UnsupportedOperationException("Use the Http2[Inbound|Outbound]FlowController objects to control window sizes"));
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, boolean z, ChannelPromise channelPromise) {
        return writeHeaders0(channelHandlerContext, i, http2Headers, false, 0, (short) 0, false, i2, z, channelPromise);
    }
}

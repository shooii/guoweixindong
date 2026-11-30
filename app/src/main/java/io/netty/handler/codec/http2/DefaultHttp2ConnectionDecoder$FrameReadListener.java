package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpStatusClass;
import io.netty.handler.codec.http.HttpUtil;
import io.netty.util.AsciiString;
import io.netty.util.internal.logging.InternalLogger;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2ConnectionDecoder$FrameReadListener implements Http2FrameListener {
    final /* synthetic */ DefaultHttp2ConnectionDecoder this$0;

    private DefaultHttp2ConnectionDecoder$FrameReadListener(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        this.this$0 = defaultHttp2ConnectionDecoder;
    }

    private void applyLocalSettings(Http2Settings http2Settings) throws Http2Exception {
        Boolean boolPushEnabled = http2Settings.pushEnabled();
        Http2FrameReader$Configuration http2FrameReader$ConfigurationConfiguration = DefaultHttp2ConnectionDecoder.access$800(this.this$0).configuration();
        Http2HeadersDecoder$Configuration http2HeadersDecoder$ConfigurationHeadersConfiguration = http2FrameReader$ConfigurationConfiguration.headersConfiguration();
        Http2FrameSizePolicy http2FrameSizePolicyFrameSizePolicy = http2FrameReader$ConfigurationConfiguration.frameSizePolicy();
        if (boolPushEnabled != null) {
            if (DefaultHttp2ConnectionDecoder.access$100(this.this$0).isServer()) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server sending SETTINGS frame with ENABLE_PUSH specified", new Object[0]);
            }
            DefaultHttp2ConnectionDecoder.access$100(this.this$0).local().allowPushTo(boolPushEnabled.booleanValue());
        }
        Long lMaxConcurrentStreams = http2Settings.maxConcurrentStreams();
        if (lMaxConcurrentStreams != null) {
            DefaultHttp2ConnectionDecoder.access$100(this.this$0).remote().maxActiveStreams((int) Math.min(lMaxConcurrentStreams.longValue(), 2147483647L));
        }
        Long lHeaderTableSize = http2Settings.headerTableSize();
        if (lHeaderTableSize != null) {
            http2HeadersDecoder$ConfigurationHeadersConfiguration.maxHeaderTableSize(lHeaderTableSize.longValue());
        }
        Long lMaxHeaderListSize = http2Settings.maxHeaderListSize();
        if (lMaxHeaderListSize != null) {
            http2HeadersDecoder$ConfigurationHeadersConfiguration.maxHeaderListSize(lMaxHeaderListSize.longValue(), this.this$0.calculateMaxHeaderListSizeGoAway(lMaxHeaderListSize.longValue()));
        }
        Integer numMaxFrameSize = http2Settings.maxFrameSize();
        if (numMaxFrameSize != null) {
            http2FrameSizePolicyFrameSizePolicy.maxFrameSize(numMaxFrameSize.intValue());
        }
        Integer numInitialWindowSize = http2Settings.initialWindowSize();
        if (numInitialWindowSize != null) {
            this.this$0.flowController().initialWindowSize(numInitialWindowSize.intValue());
        }
    }

    private boolean shouldIgnoreHeadersOrDataFrame(ChannelHandlerContext channelHandlerContext, int i, Http2Stream http2Stream, String str) throws Http2Exception {
        String str2;
        if (http2Stream == null) {
            if (streamCreatedAfterGoAwaySent(i)) {
                DefaultHttp2ConnectionDecoder.access$1200().info("{} ignoring {} frame for stream {}. Stream sent after GOAWAY sent", channelHandlerContext.channel(), str, Integer.valueOf(i));
                return true;
            }
            verifyStreamMayHaveExisted(i);
            throw Http2Exception.streamError(i, Http2Error.STREAM_CLOSED, "Received %s frame for an unknown stream %d", str, Integer.valueOf(i));
        }
        if (!http2Stream.isResetSent() && !streamCreatedAfterGoAwaySent(i)) {
            return false;
        }
        if (DefaultHttp2ConnectionDecoder.access$1200().isInfoEnabled()) {
            InternalLogger internalLoggerAccess$1200 = DefaultHttp2ConnectionDecoder.access$1200();
            Channel channel = channelHandlerContext.channel();
            if (http2Stream.isResetSent()) {
                str2 = "RST_STREAM sent.";
            } else {
                str2 = "Stream created after GOAWAY sent. Last known stream by peer " + DefaultHttp2ConnectionDecoder.access$100(this.this$0).remote().lastStreamKnownByPeer();
            }
            internalLoggerAccess$1200.info("{} ignoring {} frame for stream {}", channel, str, str2);
        }
        return true;
    }

    private boolean streamCreatedAfterGoAwaySent(int i) {
        Http2Connection$Endpoint<Http2RemoteFlowController> http2Connection$EndpointRemote = DefaultHttp2ConnectionDecoder.access$100(this.this$0).remote();
        return DefaultHttp2ConnectionDecoder.access$100(this.this$0).goAwaySent() && http2Connection$EndpointRemote.isValidStreamId(i) && i > http2Connection$EndpointRemote.lastStreamKnownByPeer();
    }

    private void verifyStreamMayHaveExisted(int i) throws Http2Exception {
        if (!DefaultHttp2ConnectionDecoder.access$100(this.this$0).streamMayHaveExisted(i)) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d does not exist", Integer.valueOf(i));
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public int onDataRead(ChannelHandlerContext channelHandlerContext, int i, ByteBuf byteBuf, int i2, boolean z) throws Http2Exception {
        Http2Exception http2ExceptionStreamError;
        Http2Stream http2StreamStream = DefaultHttp2ConnectionDecoder.access$100(this.this$0).stream(i);
        Http2LocalFlowController http2LocalFlowControllerFlowController = this.this$0.flowController();
        int i3 = byteBuf.readableBytes();
        int i4 = i3 + i2;
        try {
            if (shouldIgnoreHeadersOrDataFrame(channelHandlerContext, i, http2StreamStream, "DATA")) {
                http2LocalFlowControllerFlowController.receiveFlowControlledFrame(http2StreamStream, byteBuf, i2, z);
                http2LocalFlowControllerFlowController.consumeBytes(http2StreamStream, i4);
                verifyStreamMayHaveExisted(i);
                return i4;
            }
            int i5 = DefaultHttp2ConnectionDecoder$1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2StreamStream.state().ordinal()];
            if (i5 == 1 || i5 == 2) {
                http2ExceptionStreamError = null;
            } else {
                http2ExceptionStreamError = (i5 == 3 || i5 == 4) ? Http2Exception.streamError(http2StreamStream.id(), Http2Error.STREAM_CLOSED, "Stream %d in unexpected state: %s", Integer.valueOf(http2StreamStream.id()), http2StreamStream.state()) : Http2Exception.streamError(http2StreamStream.id(), Http2Error.PROTOCOL_ERROR, "Stream %d in unexpected state: %s", Integer.valueOf(http2StreamStream.id()), http2StreamStream.state());
            }
            int iAccess$200 = DefaultHttp2ConnectionDecoder.access$200(this.this$0, http2StreamStream);
            try {
                try {
                    try {
                        http2LocalFlowControllerFlowController.receiveFlowControlledFrame(http2StreamStream, byteBuf, i2, z);
                        DefaultHttp2ConnectionDecoder.access$200(this.this$0, http2StreamStream);
                        if (http2ExceptionStreamError != null) {
                            throw http2ExceptionStreamError;
                        }
                        DefaultHttp2ConnectionDecoder.access$300(this.this$0, http2StreamStream, i3, z);
                        int iOnDataRead = DefaultHttp2ConnectionDecoder.access$400(this.this$0).onDataRead(channelHandlerContext, i, byteBuf, i2, z);
                        if (z) {
                            DefaultHttp2ConnectionDecoder.access$500(this.this$0).closeStreamRemote(http2StreamStream, channelHandlerContext.newSucceededFuture());
                        }
                        http2LocalFlowControllerFlowController.consumeBytes(http2StreamStream, iOnDataRead);
                        return iOnDataRead;
                    } catch (Http2Exception e) {
                        int iAccess$201 = i4 - (iAccess$200 - DefaultHttp2ConnectionDecoder.access$200(this.this$0, http2StreamStream));
                        throw e;
                    }
                } catch (RuntimeException e2) {
                    int iAccess$202 = i4 - (iAccess$200 - DefaultHttp2ConnectionDecoder.access$200(this.this$0, http2StreamStream));
                    throw e2;
                }
            } catch (Throwable th) {
                http2LocalFlowControllerFlowController.consumeBytes(http2StreamStream, i4);
                throw th;
            }
        } catch (Http2Exception e3) {
            http2LocalFlowControllerFlowController.receiveFlowControlledFrame(http2StreamStream, byteBuf, i2, z);
            http2LocalFlowControllerFlowController.consumeBytes(http2StreamStream, i4);
            throw e3;
        } catch (Throwable th2) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, th2, "Unhandled error on data stream id %d", Integer.valueOf(i));
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onGoAwayRead(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf) throws Http2Exception {
        this.this$0.onGoAwayRead0(channelHandlerContext, i, j, byteBuf);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, short s, boolean z, int i3, boolean z2) throws Http2Exception {
        Http2Stream http2Stream;
        boolean zIsHeadersReceived;
        boolean z3;
        AsciiString asciiString;
        List<CharSequence> all;
        Http2Stream http2StreamStream = DefaultHttp2ConnectionDecoder.access$100(this.this$0).stream(i);
        if (http2StreamStream == null && !DefaultHttp2ConnectionDecoder.access$100(this.this$0).streamMayHaveExisted(i)) {
            Http2Stream http2StreamCreateStream = DefaultHttp2ConnectionDecoder.access$100(this.this$0).remote().createStream(i, z2);
            z3 = http2StreamCreateStream.state() == Http2Stream$State.HALF_CLOSED_REMOTE;
            http2Stream = http2StreamCreateStream;
            zIsHeadersReceived = false;
        } else if (http2StreamStream != null) {
            http2Stream = http2StreamStream;
            zIsHeadersReceived = http2StreamStream.isHeadersReceived();
            z3 = false;
        } else {
            http2Stream = http2StreamStream;
            zIsHeadersReceived = false;
            z3 = false;
        }
        if (shouldIgnoreHeadersOrDataFrame(channelHandlerContext, i, http2Stream, "HEADERS")) {
            return;
        }
        boolean z4 = !DefaultHttp2ConnectionDecoder.access$100(this.this$0).isServer() && HttpStatusClass.valueOf(http2Headers.status()) == HttpStatusClass.INFORMATIONAL;
        if (((z4 || !z2) && http2Stream.isHeadersReceived()) || http2Stream.isTrailersReceived()) {
            throw Http2Exception.streamError(i, Http2Error.PROTOCOL_ERROR, "Stream %d received too many headers EOS: %s state: %s", Integer.valueOf(i), Boolean.valueOf(z2), http2Stream.state());
        }
        int i4 = DefaultHttp2ConnectionDecoder$1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2Stream.state().ordinal()];
        if (i4 != 1 && i4 != 2) {
            if (i4 != 3) {
                if (i4 == 4) {
                    throw Http2Exception.streamError(http2Stream.id(), Http2Error.STREAM_CLOSED, "Stream %d in unexpected state: %s", Integer.valueOf(http2Stream.id()), http2Stream.state());
                }
                if (i4 != 5) {
                    throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d in unexpected state: %s", Integer.valueOf(http2Stream.id()), http2Stream.state());
                }
                http2Stream.open(z2);
            } else if (!z3) {
                throw Http2Exception.streamError(http2Stream.id(), Http2Error.STREAM_CLOSED, "Stream %d in unexpected state: %s", Integer.valueOf(http2Stream.id()), http2Stream.state());
            }
        }
        if (!zIsHeadersReceived && (all = http2Headers.getAll((asciiString = HttpHeaderNames.CONTENT_LENGTH))) != null && !all.isEmpty()) {
            try {
                long jNormalizeAndGetContentLength = HttpUtil.normalizeAndGetContentLength(all, false, true);
                if (jNormalizeAndGetContentLength != -1) {
                    http2Headers.setLong(asciiString, jNormalizeAndGetContentLength);
                    http2Stream.setProperty(DefaultHttp2ConnectionDecoder.access$600(this.this$0), new DefaultHttp2ConnectionDecoder$ContentLength(jNormalizeAndGetContentLength));
                }
            } catch (IllegalArgumentException e) {
                throw Http2Exception.streamError(http2Stream.id(), Http2Error.PROTOCOL_ERROR, e, "Multiple content-length headers received", new Object[0]);
            }
        }
        http2Stream.headersReceived(z4);
        DefaultHttp2ConnectionDecoder.access$300(this.this$0, http2Stream, 0, z2);
        DefaultHttp2ConnectionDecoder.access$700(this.this$0).flowController().updateDependencyTree(i, i2, s, z);
        DefaultHttp2ConnectionDecoder.access$400(this.this$0).onHeadersRead(channelHandlerContext, i, http2Headers, i2, s, z, i3, z2);
        if (z2) {
            DefaultHttp2ConnectionDecoder.access$500(this.this$0).closeStreamRemote(http2Stream, channelHandlerContext.newSucceededFuture());
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingAckRead(ChannelHandlerContext channelHandlerContext, long j) throws Http2Exception {
        DefaultHttp2ConnectionDecoder.access$400(this.this$0).onPingAckRead(channelHandlerContext, j);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPingRead(ChannelHandlerContext channelHandlerContext, long j) throws Http2Exception {
        ChannelHandlerContext channelHandlerContext2;
        long j2;
        if (DefaultHttp2ConnectionDecoder.access$1000(this.this$0)) {
            channelHandlerContext2 = channelHandlerContext;
            j2 = j;
            DefaultHttp2ConnectionDecoder.access$700(this.this$0).writePing(channelHandlerContext2, true, j2, channelHandlerContext.newPromise());
        } else {
            channelHandlerContext2 = channelHandlerContext;
            j2 = j;
        }
        DefaultHttp2ConnectionDecoder.access$400(this.this$0).onPingRead(channelHandlerContext2, j2);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPriorityRead(ChannelHandlerContext channelHandlerContext, int i, int i2, short s, boolean z) throws Http2Exception {
        DefaultHttp2ConnectionDecoder.access$700(this.this$0).flowController().updateDependencyTree(i, i2, s, z);
        DefaultHttp2ConnectionDecoder.access$400(this.this$0).onPriorityRead(channelHandlerContext, i, i2, s, z);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onPushPromiseRead(ChannelHandlerContext channelHandlerContext, int i, int i2, Http2Headers http2Headers, int i3) throws Http2Exception {
        if (this.this$0.connection().isServer()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "A client cannot push.", new Object[0]);
        }
        Http2Stream http2StreamStream = DefaultHttp2ConnectionDecoder.access$100(this.this$0).stream(i);
        if (shouldIgnoreHeadersOrDataFrame(channelHandlerContext, i, http2StreamStream, "PUSH_PROMISE")) {
            return;
        }
        int i4 = DefaultHttp2ConnectionDecoder$1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2StreamStream.state().ordinal()];
        if (i4 != 1 && i4 != 2) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d in unexpected state for receiving push promise: %s", Integer.valueOf(http2StreamStream.id()), http2StreamStream.state());
        }
        if (!DefaultHttp2ConnectionDecoder.access$1100(this.this$0).isAuthoritative(channelHandlerContext, http2Headers)) {
            throw Http2Exception.streamError(i2, Http2Error.PROTOCOL_ERROR, "Promised request on stream %d for promised stream %d is not authoritative", Integer.valueOf(i), Integer.valueOf(i2));
        }
        if (!DefaultHttp2ConnectionDecoder.access$1100(this.this$0).isCacheable(http2Headers)) {
            throw Http2Exception.streamError(i2, Http2Error.PROTOCOL_ERROR, "Promised request on stream %d for promised stream %d is not known to be cacheable", Integer.valueOf(i), Integer.valueOf(i2));
        }
        if (!DefaultHttp2ConnectionDecoder.access$1100(this.this$0).isSafe(http2Headers)) {
            throw Http2Exception.streamError(i2, Http2Error.PROTOCOL_ERROR, "Promised request on stream %d for promised stream %d is not known to be safe", Integer.valueOf(i), Integer.valueOf(i2));
        }
        DefaultHttp2ConnectionDecoder.access$100(this.this$0).remote().reservePushStream(i2, http2StreamStream);
        DefaultHttp2ConnectionDecoder.access$400(this.this$0).onPushPromiseRead(channelHandlerContext, i, i2, http2Headers, i3);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onRstStreamRead(ChannelHandlerContext channelHandlerContext, int i, long j) throws Http2Exception {
        Http2Stream http2StreamStream = DefaultHttp2ConnectionDecoder.access$100(this.this$0).stream(i);
        if (http2StreamStream == null) {
            verifyStreamMayHaveExisted(i);
            return;
        }
        int i2 = DefaultHttp2ConnectionDecoder$1.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2StreamStream.state().ordinal()];
        if (i2 != 4) {
            if (i2 == 6) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "RST_STREAM received for IDLE stream %d", Integer.valueOf(i));
            }
            DefaultHttp2ConnectionDecoder.access$400(this.this$0).onRstStreamRead(channelHandlerContext, i, j);
            DefaultHttp2ConnectionDecoder.access$500(this.this$0).closeStream(http2StreamStream, channelHandlerContext.newSucceededFuture());
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsAckRead(ChannelHandlerContext channelHandlerContext) throws Http2Exception {
        Http2Settings http2SettingsPollSentSettings = DefaultHttp2ConnectionDecoder.access$700(this.this$0).pollSentSettings();
        if (http2SettingsPollSentSettings != null) {
            applyLocalSettings(http2SettingsPollSentSettings);
        }
        DefaultHttp2ConnectionDecoder.access$400(this.this$0).onSettingsAckRead(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onSettingsRead(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings) throws Http2Exception {
        Http2SettingsReceivedConsumer http2SettingsReceivedConsumerAccess$900 = DefaultHttp2ConnectionDecoder.access$900(this.this$0);
        DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder = this.this$0;
        if (http2SettingsReceivedConsumerAccess$900 == null) {
            DefaultHttp2ConnectionDecoder.access$700(defaultHttp2ConnectionDecoder).writeSettingsAck(channelHandlerContext, channelHandlerContext.newPromise());
            DefaultHttp2ConnectionDecoder.access$700(this.this$0).remoteSettings(http2Settings);
        } else {
            DefaultHttp2ConnectionDecoder.access$900(defaultHttp2ConnectionDecoder).consumeReceivedSettings(http2Settings);
        }
        DefaultHttp2ConnectionDecoder.access$400(this.this$0).onSettingsRead(channelHandlerContext, http2Settings);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onUnknownFrame(ChannelHandlerContext channelHandlerContext, byte b, int i, Http2Flags http2Flags, ByteBuf byteBuf) throws Http2Exception {
        this.this$0.onUnknownFrame0(channelHandlerContext, b, i, http2Flags, byteBuf);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onWindowUpdateRead(ChannelHandlerContext channelHandlerContext, int i, int i2) throws Http2Exception {
        Http2Stream http2StreamStream = DefaultHttp2ConnectionDecoder.access$100(this.this$0).stream(i);
        if (http2StreamStream == null || http2StreamStream.state() == Http2Stream$State.CLOSED || streamCreatedAfterGoAwaySent(i)) {
            verifyStreamMayHaveExisted(i);
        } else {
            DefaultHttp2ConnectionDecoder.access$700(this.this$0).flowController().incrementWindowSize(http2StreamStream, i2);
            DefaultHttp2ConnectionDecoder.access$400(this.this$0).onWindowUpdateRead(channelHandlerContext, i, i2);
        }
    }

    public /* synthetic */ DefaultHttp2ConnectionDecoder$FrameReadListener(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder, DefaultHttp2ConnectionDecoder$1 defaultHttp2ConnectionDecoder$1) {
        this(defaultHttp2ConnectionDecoder);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameListener
    public void onHeadersRead(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, boolean z) throws Http2Exception {
        onHeadersRead(channelHandlerContext, i, http2Headers, 0, (short) 16, false, i2, z);
    }
}

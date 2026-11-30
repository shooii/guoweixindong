package io.netty.handler.codec.http2;

import defpackage.yt;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2ConnectionDecoder implements Http2ConnectionDecoder {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DefaultHttp2ConnectionDecoder.class);
    private final boolean autoAckPing;
    private final Http2Connection connection;
    private final Http2Connection$PropertyKey contentLengthKey;
    private final Http2ConnectionEncoder encoder;
    private final Http2FrameReader frameReader;
    private Http2FrameListener internalFrameListener;
    private Http2LifecycleManager lifecycleManager;
    private Http2FrameListener listener;
    private final Http2PromisedRequestVerifier requestVerifier;
    private final Http2SettingsReceivedConsumer settingsReceivedConsumer;

    public DefaultHttp2ConnectionDecoder(Http2Connection http2Connection, Http2ConnectionEncoder http2ConnectionEncoder, Http2FrameReader http2FrameReader, Http2PromisedRequestVerifier http2PromisedRequestVerifier, boolean z, boolean z2) {
        this.internalFrameListener = new DefaultHttp2ConnectionDecoder$PrefaceFrameListener(this, null);
        this.autoAckPing = z2;
        if (z) {
            this.settingsReceivedConsumer = null;
        } else {
            if (!(http2ConnectionEncoder instanceof Http2SettingsReceivedConsumer)) {
                yt.a("disabling autoAckSettings requires the encoder to be a ", Http2SettingsReceivedConsumer.class);
                throw null;
            }
            this.settingsReceivedConsumer = (Http2SettingsReceivedConsumer) http2ConnectionEncoder;
        }
        Http2Connection http2Connection2 = (Http2Connection) ObjectUtil.checkNotNull(http2Connection, "connection");
        this.connection = http2Connection2;
        this.contentLengthKey = http2Connection2.newKey();
        this.frameReader = (Http2FrameReader) ObjectUtil.checkNotNull(http2FrameReader, "frameReader");
        this.encoder = (Http2ConnectionEncoder) ObjectUtil.checkNotNull(http2ConnectionEncoder, "encoder");
        this.requestVerifier = (Http2PromisedRequestVerifier) ObjectUtil.checkNotNull(http2PromisedRequestVerifier, "requestVerifier");
        if (http2Connection.local().flowController() == null) {
            http2Connection.local().flowController(new DefaultHttp2LocalFlowController(http2Connection));
        }
        ((Http2LocalFlowController) http2Connection.local().flowController()).frameWriter(http2ConnectionEncoder.frameWriter());
    }

    public static /* synthetic */ Http2Connection access$100(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.connection;
    }

    public static /* synthetic */ boolean access$1000(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.autoAckPing;
    }

    public static /* synthetic */ Http2PromisedRequestVerifier access$1100(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.requestVerifier;
    }

    public static /* synthetic */ InternalLogger access$1200() {
        return logger;
    }

    public static /* synthetic */ Http2FrameListener access$1300(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.internalFrameListener;
    }

    public static /* synthetic */ Http2FrameListener access$1302(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder, Http2FrameListener http2FrameListener) {
        defaultHttp2ConnectionDecoder.internalFrameListener = http2FrameListener;
        return http2FrameListener;
    }

    public static /* synthetic */ int access$200(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder, Http2Stream http2Stream) {
        return defaultHttp2ConnectionDecoder.unconsumedBytes(http2Stream);
    }

    public static /* synthetic */ void access$300(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder, Http2Stream http2Stream, int i, boolean z) throws Http2Exception {
        defaultHttp2ConnectionDecoder.verifyContentLength(http2Stream, i, z);
    }

    public static /* synthetic */ Http2FrameListener access$400(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.listener;
    }

    public static /* synthetic */ Http2LifecycleManager access$500(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.lifecycleManager;
    }

    public static /* synthetic */ Http2Connection$PropertyKey access$600(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.contentLengthKey;
    }

    public static /* synthetic */ Http2ConnectionEncoder access$700(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.encoder;
    }

    public static /* synthetic */ Http2FrameReader access$800(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.frameReader;
    }

    public static /* synthetic */ Http2SettingsReceivedConsumer access$900(DefaultHttp2ConnectionDecoder defaultHttp2ConnectionDecoder) {
        return defaultHttp2ConnectionDecoder.settingsReceivedConsumer;
    }

    private int unconsumedBytes(Http2Stream http2Stream) {
        return flowController().unconsumedBytes(http2Stream);
    }

    private void verifyContentLength(Http2Stream http2Stream, int i, boolean z) throws Http2Exception {
        DefaultHttp2ConnectionDecoder$ContentLength defaultHttp2ConnectionDecoder$ContentLength = (DefaultHttp2ConnectionDecoder$ContentLength) http2Stream.getProperty(this.contentLengthKey);
        if (defaultHttp2ConnectionDecoder$ContentLength != null) {
            try {
                defaultHttp2ConnectionDecoder$ContentLength.increaseReceivedBytes(this.connection.isServer(), http2Stream.id(), i, z);
            } finally {
                if (z) {
                    http2Stream.removeProperty(this.contentLengthKey);
                }
            }
        }
    }

    public long calculateMaxHeaderListSizeGoAway(long j) {
        return Http2CodecUtil.calculateMaxHeaderListSizeGoAway(j);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionDecoder, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.frameReader.close();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionDecoder
    public Http2Connection connection() {
        return this.connection;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionDecoder
    public void decodeFrame(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Http2Exception {
        this.frameReader.readFrame(channelHandlerContext, byteBuf, this.internalFrameListener);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionDecoder
    public final Http2LocalFlowController flowController() {
        return (Http2LocalFlowController) this.connection.local().flowController();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionDecoder
    public void frameListener(Http2FrameListener http2FrameListener) {
        this.listener = (Http2FrameListener) ObjectUtil.checkNotNull(http2FrameListener, "listener");
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionDecoder
    public void lifecycleManager(Http2LifecycleManager http2LifecycleManager) {
        this.lifecycleManager = (Http2LifecycleManager) ObjectUtil.checkNotNull(http2LifecycleManager, "lifecycleManager");
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionDecoder
    public Http2Settings localSettings() {
        Http2Settings http2Settings = new Http2Settings();
        Http2FrameReader$Configuration http2FrameReader$ConfigurationConfiguration = this.frameReader.configuration();
        Http2HeadersDecoder$Configuration http2HeadersDecoder$ConfigurationHeadersConfiguration = http2FrameReader$ConfigurationConfiguration.headersConfiguration();
        Http2FrameSizePolicy http2FrameSizePolicyFrameSizePolicy = http2FrameReader$ConfigurationConfiguration.frameSizePolicy();
        http2Settings.initialWindowSize(flowController().initialWindowSize());
        http2Settings.maxConcurrentStreams(this.connection.remote().maxActiveStreams());
        http2Settings.headerTableSize(http2HeadersDecoder$ConfigurationHeadersConfiguration.maxHeaderTableSize());
        http2Settings.maxFrameSize(http2FrameSizePolicyFrameSizePolicy.maxFrameSize());
        http2Settings.maxHeaderListSize(http2HeadersDecoder$ConfigurationHeadersConfiguration.maxHeaderListSize());
        if (!this.connection.isServer()) {
            http2Settings.pushEnabled(this.connection.local().allowPushTo());
        }
        return http2Settings;
    }

    public void onGoAwayRead0(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf) throws Http2Exception {
        this.listener.onGoAwayRead(channelHandlerContext, i, j, byteBuf);
        this.connection.goAwayReceived(i, j, byteBuf);
    }

    public void onUnknownFrame0(ChannelHandlerContext channelHandlerContext, byte b, int i, Http2Flags http2Flags, ByteBuf byteBuf) throws Http2Exception {
        this.listener.onUnknownFrame(channelHandlerContext, b, i, http2Flags, byteBuf);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionDecoder
    public boolean prefaceReceived() {
        return DefaultHttp2ConnectionDecoder$FrameReadListener.class == this.internalFrameListener.getClass();
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionDecoder
    public Http2FrameListener frameListener() {
        return this.listener;
    }

    public DefaultHttp2ConnectionDecoder(Http2Connection http2Connection, Http2ConnectionEncoder http2ConnectionEncoder, Http2FrameReader http2FrameReader, Http2PromisedRequestVerifier http2PromisedRequestVerifier) {
        this(http2Connection, http2ConnectionEncoder, http2FrameReader, http2PromisedRequestVerifier, true);
    }

    public DefaultHttp2ConnectionDecoder(Http2Connection http2Connection, Http2ConnectionEncoder http2ConnectionEncoder, Http2FrameReader http2FrameReader, Http2PromisedRequestVerifier http2PromisedRequestVerifier, boolean z) {
        this(http2Connection, http2ConnectionEncoder, http2FrameReader, http2PromisedRequestVerifier, z, true);
    }

    public DefaultHttp2ConnectionDecoder(Http2Connection http2Connection, Http2ConnectionEncoder http2ConnectionEncoder, Http2FrameReader http2FrameReader) {
        this(http2Connection, http2ConnectionEncoder, http2FrameReader, Http2PromisedRequestVerifier.ALWAYS_VERIFY);
    }
}

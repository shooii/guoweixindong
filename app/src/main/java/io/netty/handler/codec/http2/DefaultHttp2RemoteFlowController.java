package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2RemoteFlowController implements Http2RemoteFlowController {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int MIN_WRITABLE_CHUNK = 32768;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DefaultHttp2RemoteFlowController.class);
    private final Http2Connection connection;
    private final DefaultHttp2RemoteFlowController$FlowState connectionState;
    private ChannelHandlerContext ctx;
    private int initialWindowSize;
    private DefaultHttp2RemoteFlowController$WritabilityMonitor monitor;
    private final Http2Connection$PropertyKey stateKey;
    private final StreamByteDistributor streamByteDistributor;

    public DefaultHttp2RemoteFlowController(Http2Connection http2Connection, StreamByteDistributor streamByteDistributor, Http2RemoteFlowController$Listener http2RemoteFlowController$Listener) {
        this.initialWindowSize = 65535;
        this.connection = (Http2Connection) ObjectUtil.checkNotNull(http2Connection, "connection");
        this.streamByteDistributor = (StreamByteDistributor) ObjectUtil.checkNotNull(streamByteDistributor, "streamWriteDistributor");
        Http2Connection$PropertyKey http2Connection$PropertyKeyNewKey = http2Connection.newKey();
        this.stateKey = http2Connection$PropertyKeyNewKey;
        DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState = new DefaultHttp2RemoteFlowController$FlowState(this, http2Connection.connectionStream());
        this.connectionState = defaultHttp2RemoteFlowController$FlowState;
        http2Connection.connectionStream().setProperty(http2Connection$PropertyKeyNewKey, defaultHttp2RemoteFlowController$FlowState);
        listener(http2RemoteFlowController$Listener);
        this.monitor.windowSize(defaultHttp2RemoteFlowController$FlowState, this.initialWindowSize);
        http2Connection.addListener(new DefaultHttp2RemoteFlowController$1(this));
    }

    public static /* synthetic */ Http2Connection$PropertyKey access$000(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.stateKey;
    }

    public static /* synthetic */ DefaultHttp2RemoteFlowController$FlowState access$100(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController, Http2Stream http2Stream) {
        return defaultHttp2RemoteFlowController.state(http2Stream);
    }

    public static /* synthetic */ boolean access$1000(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.isChannelWritable0();
    }

    public static /* synthetic */ Http2Connection access$1100(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.connection;
    }

    public static /* synthetic */ boolean access$1200(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.isChannelWritable();
    }

    public static /* synthetic */ InternalLogger access$1400() {
        return logger;
    }

    public static /* synthetic */ int access$200(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.initialWindowSize;
    }

    public static /* synthetic */ int access$202(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController, int i) {
        defaultHttp2RemoteFlowController.initialWindowSize = i;
        return i;
    }

    public static /* synthetic */ DefaultHttp2RemoteFlowController$WritabilityMonitor access$300(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.monitor;
    }

    public static /* synthetic */ ChannelHandlerContext access$500(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.ctx;
    }

    public static /* synthetic */ StreamByteDistributor access$600(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.streamByteDistributor;
    }

    public static /* synthetic */ int access$700(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.connectionWindowSize();
    }

    public static /* synthetic */ DefaultHttp2RemoteFlowController$FlowState access$800(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.connectionState;
    }

    public static /* synthetic */ int access$900(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        return defaultHttp2RemoteFlowController.writableBytes();
    }

    private int connectionWindowSize() {
        return this.connectionState.windowSize();
    }

    private boolean isChannelWritable() {
        return this.ctx != null && isChannelWritable0();
    }

    private boolean isChannelWritable0() {
        return this.ctx.channel().isWritable();
    }

    private int maxUsableChannelBytes() {
        int iMin = (int) Math.min(2147483647L, this.ctx.channel().bytesBeforeUnwritable());
        return Math.min(this.connectionState.windowSize(), iMin > 0 ? Math.max(iMin, minUsableChannelBytes()) : 0);
    }

    private int minUsableChannelBytes() {
        return Math.max(this.ctx.channel().config().getWriteBufferLowWaterMark(), MIN_WRITABLE_CHUNK);
    }

    private DefaultHttp2RemoteFlowController$FlowState state(Http2Stream http2Stream) {
        return (DefaultHttp2RemoteFlowController$FlowState) http2Stream.getProperty(this.stateKey);
    }

    private int writableBytes() {
        return Math.min(connectionWindowSize(), maxUsableChannelBytes());
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController
    public void addFlowControlled(Http2Stream http2Stream, Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlled) {
        ObjectUtil.checkNotNull(http2RemoteFlowController$FlowControlled, "frame");
        try {
            this.monitor.enqueueFrame(state(http2Stream), http2RemoteFlowController$FlowControlled);
        } catch (Throwable th) {
            http2RemoteFlowController$FlowControlled.error(this.ctx, th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public void channelHandlerContext(ChannelHandlerContext channelHandlerContext) throws Http2Exception {
        this.ctx = (ChannelHandlerContext) ObjectUtil.checkNotNull(channelHandlerContext, "ctx");
        channelWritabilityChanged();
        if (isChannelWritable()) {
            writePendingBytes();
        }
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController
    public void channelWritabilityChanged() throws Http2Exception {
        this.monitor.channelWritabilityChange();
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController
    public boolean hasFlowControlled(Http2Stream http2Stream) {
        return state(http2Stream).hasFrame();
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public void incrementWindowSize(Http2Stream http2Stream, int i) throws Http2Exception {
        this.monitor.incrementWindowSize(state(http2Stream), i);
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public void initialWindowSize(int i) throws Http2Exception {
        this.monitor.initialWindowSize(i);
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController
    public boolean isWritable(Http2Stream http2Stream) {
        return this.monitor.isWritable(state(http2Stream));
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController
    public void listener(Http2RemoteFlowController$Listener http2RemoteFlowController$Listener) {
        this.monitor = http2RemoteFlowController$Listener == null ? new DefaultHttp2RemoteFlowController$WritabilityMonitor(this, null) : new DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor(this, http2RemoteFlowController$Listener);
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController
    public void updateDependencyTree(int i, int i2, short s, boolean z) {
        this.streamByteDistributor.updateDependencyTree(i, i2, s, z);
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public int windowSize(Http2Stream http2Stream) {
        return state(http2Stream).windowSize();
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController
    public void writePendingBytes() throws Http2Exception {
        this.monitor.writePendingBytes();
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public int initialWindowSize() {
        return this.initialWindowSize;
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController
    public ChannelHandlerContext channelHandlerContext() {
        return this.ctx;
    }

    public DefaultHttp2RemoteFlowController(Http2Connection http2Connection, StreamByteDistributor streamByteDistributor) {
        this(http2Connection, streamByteDistributor, null);
    }

    public DefaultHttp2RemoteFlowController(Http2Connection http2Connection, Http2RemoteFlowController$Listener http2RemoteFlowController$Listener) {
        this(http2Connection, new WeightedFairQueueByteDistributor(http2Connection), http2RemoteFlowController$Listener);
    }

    public DefaultHttp2RemoteFlowController(Http2Connection http2Connection) {
        this(http2Connection, (Http2RemoteFlowController$Listener) null);
    }
}

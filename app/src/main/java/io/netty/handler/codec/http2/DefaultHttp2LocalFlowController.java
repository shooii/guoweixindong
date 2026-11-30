package io.netty.handler.codec.http2;

import defpackage.zu;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2LocalFlowController implements Http2LocalFlowController {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final float DEFAULT_WINDOW_UPDATE_RATIO = 0.5f;
    private static final DefaultHttp2LocalFlowController$FlowState REDUCED_FLOW_STATE = new DefaultHttp2LocalFlowController$2();
    private final Http2Connection connection;
    private ChannelHandlerContext ctx;
    private Http2FrameWriter frameWriter;
    private int initialWindowSize;
    private final Http2Connection$PropertyKey stateKey;
    private float windowUpdateRatio;

    public DefaultHttp2LocalFlowController(Http2Connection http2Connection, float f, boolean z) {
        this.initialWindowSize = 65535;
        this.connection = (Http2Connection) ObjectUtil.checkNotNull(http2Connection, "connection");
        windowUpdateRatio(f);
        Http2Connection$PropertyKey http2Connection$PropertyKeyNewKey = http2Connection.newKey();
        this.stateKey = http2Connection$PropertyKeyNewKey;
        http2Connection.connectionStream().setProperty(http2Connection$PropertyKeyNewKey, z ? new DefaultHttp2LocalFlowController$AutoRefillState(this, http2Connection.connectionStream(), this.initialWindowSize) : new DefaultHttp2LocalFlowController$DefaultState(this, http2Connection.connectionStream(), this.initialWindowSize));
        http2Connection.addListener(new DefaultHttp2LocalFlowController$1(this));
    }

    public static /* synthetic */ Http2Connection$PropertyKey access$000(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController) {
        return defaultHttp2LocalFlowController.stateKey;
    }

    public static /* synthetic */ DefaultHttp2LocalFlowController$FlowState access$100() {
        return REDUCED_FLOW_STATE;
    }

    public static /* synthetic */ int access$200(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController) {
        return defaultHttp2LocalFlowController.initialWindowSize;
    }

    public static /* synthetic */ DefaultHttp2LocalFlowController$FlowState access$300(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController, Http2Stream http2Stream) {
        return defaultHttp2LocalFlowController.state(http2Stream);
    }

    public static /* synthetic */ ChannelHandlerContext access$400(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController) {
        return defaultHttp2LocalFlowController.ctx;
    }

    public static /* synthetic */ boolean access$500(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController, DefaultHttp2LocalFlowController$FlowState defaultHttp2LocalFlowController$FlowState, int i) throws Http2Exception {
        return defaultHttp2LocalFlowController.consumeAllBytes(defaultHttp2LocalFlowController$FlowState, i);
    }

    public static /* synthetic */ float access$600(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController) {
        return defaultHttp2LocalFlowController.windowUpdateRatio;
    }

    public static /* synthetic */ boolean access$700(Http2Stream http2Stream) {
        return isClosed(http2Stream);
    }

    public static /* synthetic */ Http2FrameWriter access$800(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController) {
        return defaultHttp2LocalFlowController.frameWriter;
    }

    private static void checkValidRatio(float f) {
        double d = f;
        if (Double.compare(d, 0.0d) <= 0 || Double.compare(d, 1.0d) >= 0) {
            oh2.a("Invalid ratio: ", f);
        }
    }

    private DefaultHttp2LocalFlowController$FlowState connectionState() {
        return (DefaultHttp2LocalFlowController$FlowState) this.connection.connectionStream().getProperty(this.stateKey);
    }

    private boolean consumeAllBytes(DefaultHttp2LocalFlowController$FlowState defaultHttp2LocalFlowController$FlowState, int i) throws Http2Exception {
        return connectionState().consumeBytes(i) | defaultHttp2LocalFlowController$FlowState.consumeBytes(i);
    }

    private static boolean isClosed(Http2Stream http2Stream) {
        return http2Stream.state() == Http2Stream$State.CLOSED;
    }

    private DefaultHttp2LocalFlowController$FlowState state(Http2Stream http2Stream) {
        return (DefaultHttp2LocalFlowController$FlowState) http2Stream.getProperty(this.stateKey);
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public void channelHandlerContext(ChannelHandlerContext channelHandlerContext) {
        this.ctx = (ChannelHandlerContext) ObjectUtil.checkNotNull(channelHandlerContext, "ctx");
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public boolean consumeBytes(Http2Stream http2Stream, int i) throws Http2Exception {
        ObjectUtil.checkPositiveOrZero(i, "numBytes");
        if (i != 0 && http2Stream != null && !isClosed(http2Stream)) {
            if (http2Stream.id() != 0) {
                return consumeAllBytes(state(http2Stream), i);
            }
            zu.a("Returning bytes for the connection window is not supported");
        }
        return false;
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public DefaultHttp2LocalFlowController frameWriter(Http2FrameWriter http2FrameWriter) {
        this.frameWriter = (Http2FrameWriter) ObjectUtil.checkNotNull(http2FrameWriter, "frameWriter");
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public void incrementWindowSize(Http2Stream http2Stream, int i) throws Http2Exception {
        DefaultHttp2LocalFlowController$FlowState defaultHttp2LocalFlowController$FlowStateState = state(http2Stream);
        defaultHttp2LocalFlowController$FlowStateState.incrementInitialStreamWindow(i);
        defaultHttp2LocalFlowController$FlowStateState.writeWindowUpdateIfNeeded();
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public void initialWindowSize(int i) throws Http2Exception {
        int i2 = i - this.initialWindowSize;
        this.initialWindowSize = i;
        DefaultHttp2LocalFlowController$WindowUpdateVisitor defaultHttp2LocalFlowController$WindowUpdateVisitor = new DefaultHttp2LocalFlowController$WindowUpdateVisitor(this, i2);
        this.connection.forEachActiveStream(defaultHttp2LocalFlowController$WindowUpdateVisitor);
        defaultHttp2LocalFlowController$WindowUpdateVisitor.throwIfError();
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public void receiveFlowControlledFrame(Http2Stream http2Stream, ByteBuf byteBuf, int i, boolean z) throws Http2Exception {
        int i2 = byteBuf.readableBytes() + i;
        DefaultHttp2LocalFlowController$FlowState defaultHttp2LocalFlowController$FlowStateConnectionState = connectionState();
        defaultHttp2LocalFlowController$FlowStateConnectionState.receiveFlowControlledFrame(i2);
        if (http2Stream == null || isClosed(http2Stream)) {
            if (i2 > 0) {
                defaultHttp2LocalFlowController$FlowStateConnectionState.consumeBytes(i2);
            }
        } else {
            DefaultHttp2LocalFlowController$FlowState defaultHttp2LocalFlowController$FlowStateState = state(http2Stream);
            defaultHttp2LocalFlowController$FlowStateState.endOfStream(z);
            defaultHttp2LocalFlowController$FlowStateState.receiveFlowControlledFrame(i2);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public int unconsumedBytes(Http2Stream http2Stream) {
        return state(http2Stream).unconsumedBytes();
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public int windowSize(Http2Stream http2Stream) {
        return state(http2Stream).windowSize();
    }

    public void windowUpdateRatio(Http2Stream http2Stream, float f) throws Http2Exception {
        checkValidRatio(f);
        DefaultHttp2LocalFlowController$FlowState defaultHttp2LocalFlowController$FlowStateState = state(http2Stream);
        defaultHttp2LocalFlowController$FlowStateState.windowUpdateRatio(f);
        defaultHttp2LocalFlowController$FlowStateState.writeWindowUpdateIfNeeded();
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public /* bridge */ /* synthetic */ Http2LocalFlowController frameWriter(Http2FrameWriter http2FrameWriter) {
        return frameWriter(http2FrameWriter);
    }

    public float windowUpdateRatio() {
        return this.windowUpdateRatio;
    }

    public void windowUpdateRatio(float f) {
        checkValidRatio(f);
        this.windowUpdateRatio = f;
    }

    public float windowUpdateRatio(Http2Stream http2Stream) throws Http2Exception {
        return state(http2Stream).windowUpdateRatio();
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public int initialWindowSize() {
        return this.initialWindowSize;
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public int initialWindowSize(Http2Stream http2Stream) {
        return state(http2Stream).initialWindowSize();
    }

    public DefaultHttp2LocalFlowController(Http2Connection http2Connection) {
        this(http2Connection, 0.5f, false);
    }
}

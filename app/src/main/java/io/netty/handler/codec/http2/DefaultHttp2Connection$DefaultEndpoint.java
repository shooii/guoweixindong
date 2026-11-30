package io.netty.handler.codec.http2;

import io.netty.handler.codec.http2.Http2FlowController;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2Connection$DefaultEndpoint<F extends Http2FlowController> implements Http2Connection$Endpoint<F> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private F flowController;
    private int lastStreamKnownByPeer = -1;
    private int maxActiveStreams;
    private final int maxReservedStreams;
    private int maxStreams;
    private int nextReservationStreamId;
    private int nextStreamIdToCreate;
    int numActiveStreams;
    int numStreams;
    private boolean pushToAllowed;
    private final boolean server;
    final /* synthetic */ DefaultHttp2Connection this$0;

    public DefaultHttp2Connection$DefaultEndpoint(DefaultHttp2Connection defaultHttp2Connection, boolean z, int i) {
        this.this$0 = defaultHttp2Connection;
        this.server = z;
        if (z) {
            this.nextStreamIdToCreate = 2;
            this.nextReservationStreamId = 0;
        } else {
            this.nextStreamIdToCreate = 1;
            this.nextReservationStreamId = 1;
        }
        this.pushToAllowed = true ^ z;
        this.maxActiveStreams = Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE;
        this.maxReservedStreams = ObjectUtil.checkPositiveOrZero(i, "maxReservedStreams");
        updateMaxStreams();
    }

    public static /* synthetic */ int access$100(DefaultHttp2Connection$DefaultEndpoint defaultHttp2Connection$DefaultEndpoint) {
        return defaultHttp2Connection$DefaultEndpoint.lastStreamKnownByPeer;
    }

    public static /* synthetic */ void access$200(DefaultHttp2Connection$DefaultEndpoint defaultHttp2Connection$DefaultEndpoint, int i) {
        defaultHttp2Connection$DefaultEndpoint.lastStreamKnownByPeer(i);
    }

    private void addStream(DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream) {
        this.this$0.streamMap.put(defaultHttp2Connection$DefaultStream.id(), defaultHttp2Connection$DefaultStream);
        for (int i = 0; i < this.this$0.listeners.size(); i++) {
            try {
                this.this$0.listeners.get(i).onStreamAdded(defaultHttp2Connection$DefaultStream);
            } catch (Throwable th) {
                DefaultHttp2Connection.access$400().error("Caught Throwable from listener onStreamAdded.", th);
            }
        }
    }

    private void checkNewStreamAllowed(int i, Http2Stream$State http2Stream$State) throws Http2Exception {
        int i2 = this.lastStreamKnownByPeer;
        if (i2 >= 0 && i > i2) {
            throw Http2Exception.streamError(i, Http2Error.REFUSED_STREAM, "Cannot create stream %d greater than Last-Stream-ID %d from GOAWAY.", Integer.valueOf(i), Integer.valueOf(this.lastStreamKnownByPeer));
        }
        if (!isValidStreamId(i)) {
            if (i < 0) {
                throw new Http2NoMoreStreamIdsException();
            }
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Request stream %d is not correct for %s connection", Integer.valueOf(i), this.server ? "server" : "client");
        }
        int i3 = this.nextStreamIdToCreate;
        if (i < i3) {
            throw Http2Exception.closedStreamError(Http2Error.PROTOCOL_ERROR, "Request stream %d is behind the next expected stream %d", Integer.valueOf(i), Integer.valueOf(this.nextStreamIdToCreate));
        }
        if (i3 <= 0) {
            throw new Http2Exception(Http2Error.REFUSED_STREAM, "Stream IDs are exhausted for this endpoint.", Http2Exception$ShutdownHint.GRACEFUL_SHUTDOWN);
        }
        boolean z = http2Stream$State == Http2Stream$State.RESERVED_LOCAL || http2Stream$State == Http2Stream$State.RESERVED_REMOTE;
        if ((z || canOpenStream()) && (!z || this.numStreams < this.maxStreams)) {
            if (this.this$0.isClosed()) {
                throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, "Attempted to create stream id %d after connection was closed", Integer.valueOf(i));
            }
        } else {
            Http2Error http2Error = Http2Error.REFUSED_STREAM;
            StringBuilder sb = new StringBuilder("Maximum active streams violated for this endpoint: ");
            sb.append(z ? this.maxStreams : this.maxActiveStreams);
            throw Http2Exception.streamError(i, http2Error, sb.toString(), new Object[0]);
        }
    }

    private void incrementExpectedStreamId(int i) {
        int i2 = this.nextReservationStreamId;
        if (i > i2 && i2 >= 0) {
            this.nextReservationStreamId = i;
        }
        this.nextStreamIdToCreate = i + 2;
        this.numStreams++;
    }

    private boolean isLocal() {
        return this == this.this$0.localEndpoint;
    }

    private void updateMaxStreams() {
        this.maxStreams = (int) Math.min(2147483647L, ((long) this.maxActiveStreams) + ((long) this.maxReservedStreams));
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public void allowPushTo(boolean z) {
        if (z && this.server) {
            xm5.a("Servers do not allow push");
        } else {
            this.pushToAllowed = z;
        }
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public boolean canOpenStream() {
        return this.numActiveStreams < this.maxActiveStreams;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public DefaultHttp2Connection$DefaultStream createStream(int i, boolean z) throws Http2Exception {
        Http2Stream$State http2Stream$StateActiveState = DefaultHttp2Connection.activeState(i, Http2Stream$State.IDLE, isLocal(), z);
        checkNewStreamAllowed(i, http2Stream$StateActiveState);
        DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream = new DefaultHttp2Connection$DefaultStream(this.this$0, i, http2Stream$StateActiveState);
        incrementExpectedStreamId(i);
        addStream(defaultHttp2Connection$DefaultStream);
        defaultHttp2Connection$DefaultStream.activate();
        return defaultHttp2Connection$DefaultStream;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public boolean created(Http2Stream http2Stream) {
        return (http2Stream instanceof DefaultHttp2Connection$DefaultStream) && ((DefaultHttp2Connection$DefaultStream) http2Stream).createdBy() == this;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public void flowController(F f) {
        this.flowController = (F) ObjectUtil.checkNotNull(f, "flowController");
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public int incrementAndGetNextStreamId() {
        int i = this.nextReservationStreamId;
        if (i < 0) {
            return i;
        }
        int i2 = i + 2;
        this.nextReservationStreamId = i2;
        return i2;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public boolean isServer() {
        return this.server;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public boolean isValidStreamId(int i) {
        if (i > 0) {
            if (this.server == ((i & 1) == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public int lastStreamCreated() {
        int i = this.nextStreamIdToCreate;
        if (i > 1) {
            return i - 2;
        }
        return 0;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public int lastStreamKnownByPeer() {
        return this.lastStreamKnownByPeer;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public void maxActiveStreams(int i) {
        this.maxActiveStreams = i;
        updateMaxStreams();
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public boolean mayHaveCreatedStream(int i) {
        return isValidStreamId(i) && i <= lastStreamCreated();
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public int numActiveStreams() {
        return this.numActiveStreams;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public Http2Connection$Endpoint<? extends Http2FlowController> opposite() {
        boolean zIsLocal = isLocal();
        DefaultHttp2Connection defaultHttp2Connection = this.this$0;
        return zIsLocal ? defaultHttp2Connection.remoteEndpoint : defaultHttp2Connection.localEndpoint;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public DefaultHttp2Connection$DefaultStream reservePushStream(int i, Http2Stream http2Stream) throws Http2Exception {
        if (http2Stream == null) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Parent stream missing", new Object[0]);
        }
        if (!isLocal() ? http2Stream.state().remoteSideOpen() : http2Stream.state().localSideOpen()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream %d is not open for sending push promise", Integer.valueOf(http2Stream.id()));
        }
        if (!opposite().allowPushTo()) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Server push not allowed to opposite endpoint", new Object[0]);
        }
        Http2Stream$State http2Stream$State = isLocal() ? Http2Stream$State.RESERVED_LOCAL : Http2Stream$State.RESERVED_REMOTE;
        checkNewStreamAllowed(i, http2Stream$State);
        DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream = new DefaultHttp2Connection$DefaultStream(this.this$0, i, http2Stream$State);
        incrementExpectedStreamId(i);
        addStream(defaultHttp2Connection$DefaultStream);
        return defaultHttp2Connection$DefaultStream;
    }

    private void lastStreamKnownByPeer(int i) {
        this.lastStreamKnownByPeer = i;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public int maxActiveStreams() {
        return this.maxActiveStreams;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public F flowController() {
        return this.flowController;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public boolean allowPushTo() {
        return this.pushToAllowed;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public /* bridge */ /* synthetic */ Http2Stream createStream(int i, boolean z) throws Http2Exception {
        return createStream(i, z);
    }

    @Override // io.netty.handler.codec.http2.Http2Connection$Endpoint
    public /* bridge */ /* synthetic */ Http2Stream reservePushStream(int i, Http2Stream http2Stream) throws Http2Exception {
        return reservePushStream(i, http2Stream);
    }
}

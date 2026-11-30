package io.netty.handler.codec.http2;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2Connection$DefaultStream implements Http2Stream {
    private static final byte META_STATE_RECV_HEADERS = 16;
    private static final byte META_STATE_RECV_TRAILERS = 32;
    private static final byte META_STATE_SENT_HEADERS = 2;
    private static final byte META_STATE_SENT_PUSHPROMISE = 8;
    private static final byte META_STATE_SENT_RST = 1;
    private static final byte META_STATE_SENT_TRAILERS = 4;
    private final int id;
    private byte metaState;
    private final DefaultHttp2Connection$DefaultStream$PropertyMap properties = new DefaultHttp2Connection$DefaultStream$PropertyMap(this, null);
    private Http2Stream$State state;
    final /* synthetic */ DefaultHttp2Connection this$0;

    public DefaultHttp2Connection$DefaultStream(DefaultHttp2Connection defaultHttp2Connection, int i, Http2Stream$State http2Stream$State) {
        this.this$0 = defaultHttp2Connection;
        this.id = i;
        this.state = http2Stream$State;
    }

    public void activate() {
        Http2Stream$State http2Stream$State = this.state;
        if (http2Stream$State == Http2Stream$State.HALF_CLOSED_LOCAL) {
            headersSent(false);
        } else if (http2Stream$State == Http2Stream$State.HALF_CLOSED_REMOTE) {
            headersReceived(false);
        }
        this.this$0.activeStreams.activate(this);
    }

    public Http2Stream close(Iterator<?> it) {
        Http2Stream$State http2Stream$State = this.state;
        Http2Stream$State http2Stream$State2 = Http2Stream$State.CLOSED;
        if (http2Stream$State == http2Stream$State2) {
            return this;
        }
        this.state = http2Stream$State2;
        createdBy().numStreams--;
        this.this$0.activeStreams.deactivate(this, it);
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public Http2Stream closeLocalSide() {
        int i = DefaultHttp2Connection$2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[this.state.ordinal()];
        if (i != 4) {
            if (i != 5) {
                close();
            }
            return this;
        }
        this.state = Http2Stream$State.HALF_CLOSED_LOCAL;
        this.this$0.notifyHalfClosed(this);
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public Http2Stream closeRemoteSide() {
        int i = DefaultHttp2Connection$2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[this.state.ordinal()];
        if (i != 4) {
            if (i != 6) {
                close();
            }
            return this;
        }
        this.state = Http2Stream$State.HALF_CLOSED_REMOTE;
        this.this$0.notifyHalfClosed(this);
        return this;
    }

    public DefaultHttp2Connection$DefaultEndpoint<? extends Http2FlowController> createdBy() {
        boolean zIsValidStreamId = this.this$0.localEndpoint.isValidStreamId(this.id);
        DefaultHttp2Connection defaultHttp2Connection = this.this$0;
        return zIsValidStreamId ? defaultHttp2Connection.localEndpoint : defaultHttp2Connection.remoteEndpoint;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public final <V> V getProperty(Http2Connection$PropertyKey http2Connection$PropertyKey) {
        return (V) this.properties.get(this.this$0.verifyKey(http2Connection$PropertyKey));
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public Http2Stream headersReceived(boolean z) {
        if (!z) {
            this.metaState = (byte) (this.metaState | (isHeadersReceived() ? (byte) 32 : META_STATE_RECV_HEADERS));
        }
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public Http2Stream headersSent(boolean z) {
        if (!z) {
            this.metaState = (byte) (this.metaState | (isHeadersSent() ? (byte) 4 : (byte) 2));
        }
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public final int id() {
        return this.id;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public boolean isHeadersReceived() {
        return (this.metaState & META_STATE_RECV_HEADERS) != 0;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public boolean isHeadersSent() {
        return (this.metaState & 2) != 0;
    }

    public final boolean isLocal() {
        return this.this$0.localEndpoint.isValidStreamId(this.id);
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public boolean isPushPromiseSent() {
        return (this.metaState & 8) != 0;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public boolean isResetSent() {
        return (this.metaState & 1) != 0;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public boolean isTrailersReceived() {
        return (this.metaState & 32) != 0;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public boolean isTrailersSent() {
        return (this.metaState & 4) != 0;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public Http2Stream open(boolean z) throws Http2Exception {
        this.state = DefaultHttp2Connection.activeState(this.id, this.state, isLocal(), z);
        DefaultHttp2Connection$DefaultEndpoint<? extends Http2FlowController> defaultHttp2Connection$DefaultEndpointCreatedBy = createdBy();
        if (defaultHttp2Connection$DefaultEndpointCreatedBy.canOpenStream()) {
            activate();
            return this;
        }
        throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Maximum active streams violated for this endpoint: " + defaultHttp2Connection$DefaultEndpointCreatedBy.maxActiveStreams(), new Object[0]);
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public Http2Stream pushPromiseSent() {
        this.metaState = (byte) (this.metaState | 8);
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public final <V> V removeProperty(Http2Connection$PropertyKey http2Connection$PropertyKey) {
        return (V) this.properties.remove(this.this$0.verifyKey(http2Connection$PropertyKey));
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public Http2Stream resetSent() {
        this.metaState = (byte) (this.metaState | 1);
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public final <V> V setProperty(Http2Connection$PropertyKey http2Connection$PropertyKey, V v) {
        return (V) this.properties.add(this.this$0.verifyKey(http2Connection$PropertyKey), v);
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public final Http2Stream$State state() {
        return this.state;
    }

    @Override // io.netty.handler.codec.http2.Http2Stream
    public Http2Stream close() {
        return close(null);
    }
}

package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelPromise;
import io.netty.util.collection.IntObjectHashMap;
import io.netty.util.collection.IntObjectMap;
import io.netty.util.collection.IntObjectMap$PrimitiveEntry;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.concurrent.PromiseNotifier;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2Connection implements Http2Connection {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) DefaultHttp2Connection.class);
    final DefaultHttp2Connection$ActiveStreams activeStreams;
    Promise<Void> closePromise;
    final DefaultHttp2Connection$ConnectionStream connectionStream;
    final List<Http2Connection$Listener> listeners;
    final DefaultHttp2Connection$DefaultEndpoint<Http2LocalFlowController> localEndpoint;
    final DefaultHttp2Connection$PropertyKeyRegistry propertyKeyRegistry;
    final DefaultHttp2Connection$DefaultEndpoint<Http2RemoteFlowController> remoteEndpoint;
    final IntObjectMap<Http2Stream> streamMap;

    public DefaultHttp2Connection(boolean z, int i) {
        IntObjectHashMap intObjectHashMap = new IntObjectHashMap();
        this.streamMap = intObjectHashMap;
        this.propertyKeyRegistry = new DefaultHttp2Connection$PropertyKeyRegistry(this, null);
        DefaultHttp2Connection$ConnectionStream defaultHttp2Connection$ConnectionStream = new DefaultHttp2Connection$ConnectionStream(this);
        this.connectionStream = defaultHttp2Connection$ConnectionStream;
        ArrayList arrayList = new ArrayList(4);
        this.listeners = arrayList;
        this.activeStreams = new DefaultHttp2Connection$ActiveStreams(this, arrayList);
        this.localEndpoint = new DefaultHttp2Connection$DefaultEndpoint<>(this, z, z ? Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE : i);
        this.remoteEndpoint = new DefaultHttp2Connection$DefaultEndpoint<>(this, !z, i);
        intObjectHashMap.put(defaultHttp2Connection$ConnectionStream.id(), defaultHttp2Connection$ConnectionStream);
    }

    public static /* synthetic */ InternalLogger access$400() {
        return logger;
    }

    public static Http2Stream$State activeState(int i, Http2Stream$State http2Stream$State, boolean z, boolean z2) throws Http2Exception {
        int i2 = DefaultHttp2Connection$2.$SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[http2Stream$State.ordinal()];
        if (i2 == 1) {
            if (z2) {
                return z ? Http2Stream$State.HALF_CLOSED_LOCAL : Http2Stream$State.HALF_CLOSED_REMOTE;
            }
            return Http2Stream$State.OPEN;
        }
        if (i2 == 2) {
            return Http2Stream$State.HALF_CLOSED_REMOTE;
        }
        if (i2 == 3) {
            return Http2Stream$State.HALF_CLOSED_LOCAL;
        }
        throw Http2Exception.streamError(i, Http2Error.PROTOCOL_ERROR, "Attempting to open a stream in an invalid state: " + http2Stream$State, new Object[0]);
    }

    private void closeStreamsGreaterThanLastKnownStreamId(int i, DefaultHttp2Connection$DefaultEndpoint<?> defaultHttp2Connection$DefaultEndpoint) throws Http2Exception {
        forEachActiveStream(new DefaultHttp2Connection$1(this, i, defaultHttp2Connection$DefaultEndpoint));
    }

    private boolean isStreamMapEmpty() {
        return this.streamMap.size() == 1;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public void addListener(Http2Connection$Listener http2Connection$Listener) {
        this.listeners.add(http2Connection$Listener);
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public Future<Void> close(Promise<Void> promise) {
        ObjectUtil.checkNotNull(promise, "promise");
        ChannelFuture channelFuture = this.closePromise;
        if (channelFuture == null) {
            this.closePromise = promise;
        } else if (channelFuture != promise) {
            if ((promise instanceof ChannelPromise) && channelFuture.isVoid()) {
                this.closePromise = promise;
            } else {
                PromiseNotifier.cascade(this.closePromise, promise);
            }
        }
        if (isStreamMapEmpty()) {
            promise.trySuccess(null);
            return promise;
        }
        Iterator<IntObjectMap$PrimitiveEntry<Http2Stream>> it = this.streamMap.entries().iterator();
        if (this.activeStreams.allowModifications()) {
            this.activeStreams.incrementPendingIterations();
            while (it.hasNext()) {
                try {
                    DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream = (DefaultHttp2Connection$DefaultStream) it.next().value();
                    if (defaultHttp2Connection$DefaultStream.id() != 0) {
                        defaultHttp2Connection$DefaultStream.close(it);
                    }
                } finally {
                    this.activeStreams.decrementPendingIterations();
                }
            }
        } else {
            while (it.hasNext()) {
                Http2Stream http2StreamValue = it.next().value();
                if (http2StreamValue.id() != 0) {
                    http2StreamValue.close();
                }
            }
        }
        return this.closePromise;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public Http2Stream connectionStream() {
        return this.connectionStream;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public Http2Stream forEachActiveStream(Http2StreamVisitor http2StreamVisitor) throws Http2Exception {
        return this.activeStreams.forEachActiveStream(http2StreamVisitor);
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public void goAwayReceived(int i, long j, ByteBuf byteBuf) throws Http2Exception {
        if (this.localEndpoint.lastStreamKnownByPeer() >= 0 && this.localEndpoint.lastStreamKnownByPeer() < i) {
            throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "lastStreamId MUST NOT increase. Current value: %d new value: %d", Integer.valueOf(this.localEndpoint.lastStreamKnownByPeer()), Integer.valueOf(i));
        }
        DefaultHttp2Connection$DefaultEndpoint.access$200(this.localEndpoint, i);
        for (int i2 = 0; i2 < this.listeners.size(); i2++) {
            try {
                this.listeners.get(i2).onGoAwayReceived(i, j, byteBuf);
            } catch (Throwable th) {
                logger.error("Caught Throwable from listener onGoAwayReceived.", th);
            }
        }
        closeStreamsGreaterThanLastKnownStreamId(i, this.localEndpoint);
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public boolean goAwaySent(int i, long j, ByteBuf byteBuf) throws Http2Exception {
        if (this.remoteEndpoint.lastStreamKnownByPeer() >= 0) {
            if (i == this.remoteEndpoint.lastStreamKnownByPeer()) {
                return false;
            }
            if (i > this.remoteEndpoint.lastStreamKnownByPeer()) {
                throw Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Last stream identifier must not increase between sending multiple GOAWAY frames (was '%d', is '%d').", Integer.valueOf(this.remoteEndpoint.lastStreamKnownByPeer()), Integer.valueOf(i));
            }
        }
        DefaultHttp2Connection$DefaultEndpoint.access$200(this.remoteEndpoint, i);
        for (int i2 = 0; i2 < this.listeners.size(); i2++) {
            try {
                this.listeners.get(i2).onGoAwaySent(i, j, byteBuf);
            } catch (Throwable th) {
                logger.error("Caught Throwable from listener onGoAwaySent.", th);
            }
        }
        closeStreamsGreaterThanLastKnownStreamId(i, this.remoteEndpoint);
        return true;
    }

    public final boolean isClosed() {
        return this.closePromise != null;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public boolean isServer() {
        return this.localEndpoint.isServer();
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public Http2Connection$Endpoint<Http2LocalFlowController> local() {
        return this.localEndpoint;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public Http2Connection$PropertyKey newKey() {
        return this.propertyKeyRegistry.newKey();
    }

    public void notifyClosed(Http2Stream http2Stream) {
        for (int i = 0; i < this.listeners.size(); i++) {
            try {
                this.listeners.get(i).onStreamClosed(http2Stream);
            } catch (Throwable th) {
                logger.error("Caught Throwable from listener onStreamClosed.", th);
            }
        }
    }

    public void notifyHalfClosed(Http2Stream http2Stream) {
        for (int i = 0; i < this.listeners.size(); i++) {
            try {
                this.listeners.get(i).onStreamHalfClosed(http2Stream);
            } catch (Throwable th) {
                logger.error("Caught Throwable from listener onStreamHalfClosed.", th);
            }
        }
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public int numActiveStreams() {
        return this.activeStreams.size();
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public Http2Connection$Endpoint<Http2RemoteFlowController> remote() {
        return this.remoteEndpoint;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public void removeListener(Http2Connection$Listener http2Connection$Listener) {
        this.listeners.remove(http2Connection$Listener);
    }

    public void removeStream(DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream, Iterator<?> it) {
        if (it != null) {
            it.remove();
        } else if (this.streamMap.remove(defaultHttp2Connection$DefaultStream.id()) == null) {
            return;
        }
        for (int i = 0; i < this.listeners.size(); i++) {
            try {
                this.listeners.get(i).onStreamRemoved(defaultHttp2Connection$DefaultStream);
            } catch (Throwable th) {
                logger.error("Caught Throwable from listener onStreamRemoved.", th);
            }
        }
        if (this.closePromise == null || !isStreamMapEmpty()) {
            return;
        }
        this.closePromise.trySuccess(null);
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public Http2Stream stream(int i) {
        return this.streamMap.get(i);
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public boolean streamMayHaveExisted(int i) {
        return this.remoteEndpoint.mayHaveCreatedStream(i) || this.localEndpoint.mayHaveCreatedStream(i);
    }

    public final DefaultHttp2Connection$DefaultPropertyKey verifyKey(Http2Connection$PropertyKey http2Connection$PropertyKey) {
        return ((DefaultHttp2Connection$DefaultPropertyKey) ObjectUtil.checkNotNull((DefaultHttp2Connection$DefaultPropertyKey) http2Connection$PropertyKey, "key")).verifyConnection(this);
    }

    public DefaultHttp2Connection(boolean z) {
        this(z, 100);
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public boolean goAwayReceived() {
        return DefaultHttp2Connection$DefaultEndpoint.access$100(this.localEndpoint) >= 0;
    }

    @Override // io.netty.handler.codec.http2.Http2Connection
    public boolean goAwaySent() {
        return DefaultHttp2Connection$DefaultEndpoint.access$100(this.remoteEndpoint) >= 0;
    }
}

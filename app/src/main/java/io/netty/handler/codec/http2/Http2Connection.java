package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Http2Connection {
    void addListener(Http2Connection$Listener http2Connection$Listener);

    Future<Void> close(Promise<Void> promise);

    Http2Stream connectionStream();

    Http2Stream forEachActiveStream(Http2StreamVisitor http2StreamVisitor) throws Http2Exception;

    void goAwayReceived(int i, long j, ByteBuf byteBuf) throws Http2Exception;

    boolean goAwayReceived();

    boolean goAwaySent();

    boolean goAwaySent(int i, long j, ByteBuf byteBuf) throws Http2Exception;

    boolean isServer();

    Http2Connection$Endpoint<Http2LocalFlowController> local();

    Http2Connection$PropertyKey newKey();

    int numActiveStreams();

    Http2Connection$Endpoint<Http2RemoteFlowController> remote();

    void removeListener(Http2Connection$Listener http2Connection$Listener);

    Http2Stream stream(int i);

    boolean streamMayHaveExisted(int i);
}

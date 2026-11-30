package io.netty.handler.codec.http2;

import io.netty.handler.codec.http2.Http2FlowController;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Http2Connection$Endpoint<F extends Http2FlowController> {
    void allowPushTo(boolean z);

    boolean allowPushTo();

    boolean canOpenStream();

    Http2Stream createStream(int i, boolean z) throws Http2Exception;

    boolean created(Http2Stream http2Stream);

    F flowController();

    void flowController(F f);

    int incrementAndGetNextStreamId();

    boolean isServer();

    boolean isValidStreamId(int i);

    int lastStreamCreated();

    int lastStreamKnownByPeer();

    int maxActiveStreams();

    void maxActiveStreams(int i);

    boolean mayHaveCreatedStream(int i);

    int numActiveStreams();

    Http2Connection$Endpoint<? extends Http2FlowController> opposite();

    Http2Stream reservePushStream(int i, Http2Stream http2Stream) throws Http2Exception;
}

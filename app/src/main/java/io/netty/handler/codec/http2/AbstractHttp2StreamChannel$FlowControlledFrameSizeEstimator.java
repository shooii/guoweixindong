package io.netty.handler.codec.http2;

import io.netty.channel.MessageSizeEstimator;
import io.netty.channel.MessageSizeEstimator$Handle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AbstractHttp2StreamChannel$FlowControlledFrameSizeEstimator implements MessageSizeEstimator {
    static final AbstractHttp2StreamChannel$FlowControlledFrameSizeEstimator INSTANCE = new AbstractHttp2StreamChannel$FlowControlledFrameSizeEstimator();
    private static final MessageSizeEstimator$Handle HANDLE_INSTANCE = new AbstractHttp2StreamChannel$FlowControlledFrameSizeEstimator$1();

    private AbstractHttp2StreamChannel$FlowControlledFrameSizeEstimator() {
    }

    public static /* synthetic */ MessageSizeEstimator$Handle access$1900() {
        return HANDLE_INSTANCE;
    }

    public MessageSizeEstimator$Handle newHandle() {
        return HANDLE_INSTANCE;
    }
}

package io.netty.handler.codec.http2;

import io.netty.channel.MessageSizeEstimator$Handle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractHttp2StreamChannel$FlowControlledFrameSizeEstimator$1 implements MessageSizeEstimator$Handle {
    public int size(Object obj) {
        if (obj instanceof Http2DataFrame) {
            return (int) Math.min(2147483647L, ((long) ((Http2DataFrame) obj).initialFlowControlledBytes()) + 9);
        }
        return 9;
    }
}

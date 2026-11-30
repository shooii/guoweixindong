package io.netty.handler.codec.http;

import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpContentEncoder$Result {
    private final EmbeddedChannel contentEncoder;
    private final String targetContentEncoding;

    public HttpContentEncoder$Result(String str, EmbeddedChannel embeddedChannel) {
        this.targetContentEncoding = (String) ObjectUtil.checkNotNull(str, "targetContentEncoding");
        this.contentEncoder = (EmbeddedChannel) ObjectUtil.checkNotNull(embeddedChannel, "contentEncoder");
    }

    public EmbeddedChannel contentEncoder() {
        return this.contentEncoder;
    }

    public String targetContentEncoding() {
        return this.targetContentEncoding;
    }
}

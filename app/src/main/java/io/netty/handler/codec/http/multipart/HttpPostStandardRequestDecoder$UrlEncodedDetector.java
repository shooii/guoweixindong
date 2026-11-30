package io.netty.handler.codec.http.multipart;

import io.netty.util.ByteProcessor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpPostStandardRequestDecoder$UrlEncodedDetector implements ByteProcessor {
    private HttpPostStandardRequestDecoder$UrlEncodedDetector() {
    }

    @Override // io.netty.util.ByteProcessor
    public boolean process(byte b) throws Exception {
        return (b == 37 || b == 43) ? false : true;
    }

    public /* synthetic */ HttpPostStandardRequestDecoder$UrlEncodedDetector(HttpPostStandardRequestDecoder$1 httpPostStandardRequestDecoder$1) {
        this();
    }
}

package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.handler.codec.compression.ZstdEncoder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpContentCompressor$ZstdEncoderFactory implements CompressionEncoderFactory {
    final /* synthetic */ HttpContentCompressor this$0;

    private HttpContentCompressor$ZstdEncoderFactory(HttpContentCompressor httpContentCompressor) {
        this.this$0 = httpContentCompressor;
    }

    @Override // io.netty.handler.codec.http.CompressionEncoderFactory
    public MessageToByteEncoder<ByteBuf> createEncoder() {
        return new ZstdEncoder(HttpContentCompressor.access$700(this.this$0).compressionLevel(), HttpContentCompressor.access$700(this.this$0).blockSize(), HttpContentCompressor.access$700(this.this$0).maxEncodeSize());
    }

    public /* synthetic */ HttpContentCompressor$ZstdEncoderFactory(HttpContentCompressor httpContentCompressor, HttpContentCompressor$1 httpContentCompressor$1) {
        this(httpContentCompressor);
    }
}

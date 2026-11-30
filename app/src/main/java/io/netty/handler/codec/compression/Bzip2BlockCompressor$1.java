package io.netty.handler.codec.compression;

import io.netty.util.ByteProcessor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Bzip2BlockCompressor$1 implements ByteProcessor {
    final /* synthetic */ Bzip2BlockCompressor this$0;

    public Bzip2BlockCompressor$1(Bzip2BlockCompressor bzip2BlockCompressor) {
        this.this$0 = bzip2BlockCompressor;
    }

    @Override // io.netty.util.ByteProcessor
    public boolean process(byte b) throws Exception {
        return this.this$0.write(b);
    }
}

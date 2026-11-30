package io.netty.handler.codec.compression;

import io.netty.util.ByteProcessor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ByteBufChecksum$1 implements ByteProcessor {
    final /* synthetic */ ByteBufChecksum this$0;

    public ByteBufChecksum$1(ByteBufChecksum byteBufChecksum) {
        this.this$0 = byteBufChecksum;
    }

    @Override // io.netty.util.ByteProcessor
    public boolean process(byte b) throws Exception {
        this.this$0.update(b);
        return true;
    }
}

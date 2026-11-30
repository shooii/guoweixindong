package io.netty.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ByteProcessor$1 implements ByteProcessor {
    @Override // io.netty.util.ByteProcessor
    public boolean process(byte b) {
        return (b == 13 || b == 10) ? false : true;
    }
}

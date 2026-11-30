package io.netty.buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ByteBufProcessor$7 implements ByteBufProcessor {
    public boolean process(byte b) throws Exception {
        return (b == 13 || b == 10) ? false : true;
    }
}

package defpackage;

import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class uf0 {
    public static int a(int i, int i2) {
        return (i & Http2CodecUtil.MAX_FRAME_SIZE_UPPER_BOUND) | (i2 << 24);
    }
}

package io.netty.handler.codec.http;

import io.netty.handler.codec.compression.ZlibWrapper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class HttpContentCompressor$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper;

    static {
        int[] iArr = new int[ZlibWrapper.values().length];
        $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper = iArr;
        try {
            iArr[ZlibWrapper.GZIP.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.ZLIB.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

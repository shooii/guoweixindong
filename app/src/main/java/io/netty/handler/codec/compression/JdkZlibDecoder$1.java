package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class JdkZlibDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper;

    static {
        int[] iArr = new int[JdkZlibDecoder$GzipState.values().length];
        $SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState = iArr;
        try {
            iArr[JdkZlibDecoder$GzipState.HEADER_START.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState[JdkZlibDecoder$GzipState.FLG_READ.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState[JdkZlibDecoder$GzipState.XLEN_READ.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState[JdkZlibDecoder$GzipState.SKIP_FNAME.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState[JdkZlibDecoder$GzipState.SKIP_COMMENT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState[JdkZlibDecoder$GzipState.PROCESS_FHCRC.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$JdkZlibDecoder$GzipState[JdkZlibDecoder$GzipState.HEADER_END.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr2 = new int[ZlibWrapper.values().length];
        $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper = iArr2;
        try {
            iArr2[ZlibWrapper.GZIP.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.NONE.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.ZLIB.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[ZlibWrapper.ZLIB_OR_NONE.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
    }
}

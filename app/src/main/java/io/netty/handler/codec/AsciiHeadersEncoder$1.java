package io.netty.handler.codec;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class AsciiHeadersEncoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$NewlineType;
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$SeparatorType;

    static {
        int[] iArr = new int[AsciiHeadersEncoder$NewlineType.values().length];
        $SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$NewlineType = iArr;
        try {
            iArr[AsciiHeadersEncoder$NewlineType.LF.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$NewlineType[AsciiHeadersEncoder$NewlineType.CRLF.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        int[] iArr2 = new int[AsciiHeadersEncoder$SeparatorType.values().length];
        $SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$SeparatorType = iArr2;
        try {
            iArr2[AsciiHeadersEncoder$SeparatorType.COLON.ordinal()] = 1;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$AsciiHeadersEncoder$SeparatorType[AsciiHeadersEncoder$SeparatorType.COLON_SPACE.ordinal()] = 2;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

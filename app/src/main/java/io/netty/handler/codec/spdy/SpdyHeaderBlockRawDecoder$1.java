package io.netty.handler.codec.spdy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class SpdyHeaderBlockRawDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State;

    static {
        int[] iArr = new int[SpdyHeaderBlockRawDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State = iArr;
        try {
            iArr[SpdyHeaderBlockRawDecoder$State.READ_NUM_HEADERS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[SpdyHeaderBlockRawDecoder$State.READ_NAME_LENGTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[SpdyHeaderBlockRawDecoder$State.READ_NAME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[SpdyHeaderBlockRawDecoder$State.SKIP_NAME.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[SpdyHeaderBlockRawDecoder$State.READ_VALUE_LENGTH.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[SpdyHeaderBlockRawDecoder$State.READ_VALUE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[SpdyHeaderBlockRawDecoder$State.SKIP_VALUE.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[SpdyHeaderBlockRawDecoder$State.END_HEADER_BLOCK.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[SpdyHeaderBlockRawDecoder$State.ERROR.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
    }
}

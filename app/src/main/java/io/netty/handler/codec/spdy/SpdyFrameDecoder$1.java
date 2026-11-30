package io.netty.handler.codec.spdy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class SpdyFrameDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State;

    static {
        int[] iArr = new int[SpdyFrameDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State = iArr;
        try {
            iArr[SpdyFrameDecoder$State.READ_COMMON_HEADER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_DATA_FRAME.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_SYN_STREAM_FRAME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_SYN_REPLY_FRAME.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_RST_STREAM_FRAME.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_SETTINGS_FRAME.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_SETTING.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_PING_FRAME.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_GOAWAY_FRAME.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_HEADERS_FRAME.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_WINDOW_UPDATE_FRAME.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.READ_HEADER_BLOCK.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.DISCARD_FRAME.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[SpdyFrameDecoder$State.FRAME_ERROR.ordinal()] = 14;
        } catch (NoSuchFieldError unused14) {
        }
    }
}

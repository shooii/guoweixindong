package io.netty.handler.codec.http.websocketx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class WebSocket08FrameDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State;

    static {
        int[] iArr = new int[WebSocket08FrameDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State = iArr;
        try {
            iArr[WebSocket08FrameDecoder$State.READING_FIRST.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[WebSocket08FrameDecoder$State.READING_SECOND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[WebSocket08FrameDecoder$State.READING_SIZE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[WebSocket08FrameDecoder$State.MASKING_KEY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[WebSocket08FrameDecoder$State.PAYLOAD.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$websocketx$WebSocket08FrameDecoder$State[WebSocket08FrameDecoder$State.CORRUPT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}

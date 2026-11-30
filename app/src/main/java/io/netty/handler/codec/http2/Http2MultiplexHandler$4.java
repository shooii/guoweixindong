package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class Http2MultiplexHandler$4 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State;

    static {
        int[] iArr = new int[Http2Stream$State.values().length];
        $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State = iArr;
        try {
            iArr[Http2Stream$State.HALF_CLOSED_LOCAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[Http2Stream$State.HALF_CLOSED_REMOTE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[Http2Stream$State.OPEN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http2$Http2Stream$State[Http2Stream$State.CLOSED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

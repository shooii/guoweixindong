package io.netty.handler.codec.http;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class HttpContentEncoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State;

    static {
        int[] iArr = new int[HttpContentEncoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State = iArr;
        try {
            iArr[HttpContentEncoder$State.AWAIT_HEADERS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State[HttpContentEncoder$State.AWAIT_CONTENT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpContentEncoder$State[HttpContentEncoder$State.PASS_THROUGH.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

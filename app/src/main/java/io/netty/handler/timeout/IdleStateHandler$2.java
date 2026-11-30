package io.netty.handler.timeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class IdleStateHandler$2 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$timeout$IdleState;

    static {
        int[] iArr = new int[IdleState.values().length];
        $SwitchMap$io$netty$handler$timeout$IdleState = iArr;
        try {
            iArr[IdleState.ALL_IDLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$timeout$IdleState[IdleState.READER_IDLE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$timeout$IdleState[IdleState.WRITER_IDLE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

package io.netty.channel.epoll;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class EpollChannelConfig$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$channel$epoll$EpollMode;

    static {
        int[] iArr = new int[EpollMode.values().length];
        $SwitchMap$io$netty$channel$epoll$EpollMode = iArr;
        try {
            iArr[EpollMode.EDGE_TRIGGERED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$channel$epoll$EpollMode[EpollMode.LEVEL_TRIGGERED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

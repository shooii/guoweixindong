package io.netty.channel.local;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class LocalChannel$6 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$channel$local$LocalChannel$State;

    static {
        int[] iArr = new int[LocalChannel$State.values().length];
        $SwitchMap$io$netty$channel$local$LocalChannel$State = iArr;
        try {
            iArr[LocalChannel$State.OPEN.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$channel$local$LocalChannel$State[LocalChannel$State.BOUND.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$channel$local$LocalChannel$State[LocalChannel$State.CLOSED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$channel$local$LocalChannel$State[LocalChannel$State.CONNECTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

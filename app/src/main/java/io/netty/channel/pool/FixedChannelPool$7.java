package io.netty.channel.pool;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class FixedChannelPool$7 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$channel$pool$FixedChannelPool$AcquireTimeoutAction;

    static {
        int[] iArr = new int[FixedChannelPool$AcquireTimeoutAction.values().length];
        $SwitchMap$io$netty$channel$pool$FixedChannelPool$AcquireTimeoutAction = iArr;
        try {
            iArr[FixedChannelPool$AcquireTimeoutAction.FAIL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$channel$pool$FixedChannelPool$AcquireTimeoutAction[FixedChannelPool$AcquireTimeoutAction.NEW.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

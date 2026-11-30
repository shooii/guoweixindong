package io.netty.buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class PoolThreadCache$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$buffer$PoolArena$SizeClass;

    static {
        int[] iArr = new int[PoolArena$SizeClass.values().length];
        $SwitchMap$io$netty$buffer$PoolArena$SizeClass = iArr;
        try {
            iArr[PoolArena$SizeClass.Normal.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$buffer$PoolArena$SizeClass[PoolArena$SizeClass.Small.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

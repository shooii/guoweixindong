package io.netty.buffer;

import io.netty.util.ResourceLeakDetector$Level;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class AbstractByteBufAllocator$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$util$ResourceLeakDetector$Level;

    static {
        int[] iArr = new int[ResourceLeakDetector$Level.values().length];
        $SwitchMap$io$netty$util$ResourceLeakDetector$Level = iArr;
        try {
            iArr[ResourceLeakDetector$Level.SIMPLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$util$ResourceLeakDetector$Level[ResourceLeakDetector$Level.ADVANCED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$util$ResourceLeakDetector$Level[ResourceLeakDetector$Level.PARANOID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}

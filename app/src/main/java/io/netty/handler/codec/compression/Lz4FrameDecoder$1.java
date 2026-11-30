package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class Lz4FrameDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State;

    static {
        int[] iArr = new int[Lz4FrameDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State = iArr;
        try {
            iArr[Lz4FrameDecoder$State.INIT_BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State[Lz4FrameDecoder$State.DECOMPRESS_DATA.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State[Lz4FrameDecoder$State.FINISHED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Lz4FrameDecoder$State[Lz4FrameDecoder$State.CORRUPTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

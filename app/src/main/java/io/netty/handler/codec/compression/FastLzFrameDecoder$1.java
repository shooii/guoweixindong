package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class FastLzFrameDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State;

    static {
        int[] iArr = new int[FastLzFrameDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State = iArr;
        try {
            iArr[FastLzFrameDecoder$State.INIT_BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[FastLzFrameDecoder$State.INIT_BLOCK_PARAMS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[FastLzFrameDecoder$State.DECOMPRESS_DATA.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[FastLzFrameDecoder$State.CORRUPTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class LzfDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State;

    static {
        int[] iArr = new int[LzfDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State = iArr;
        try {
            iArr[LzfDecoder$State.INIT_BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[LzfDecoder$State.INIT_ORIGINAL_LENGTH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[LzfDecoder$State.DECOMPRESS_DATA.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[LzfDecoder$State.CORRUPTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

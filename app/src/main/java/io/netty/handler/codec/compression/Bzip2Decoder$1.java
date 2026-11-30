package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class Bzip2Decoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State;

    static {
        int[] iArr = new int[Bzip2Decoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State = iArr;
        try {
            iArr[Bzip2Decoder$State.INIT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[Bzip2Decoder$State.INIT_BLOCK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[Bzip2Decoder$State.INIT_BLOCK_PARAMS.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[Bzip2Decoder$State.RECEIVE_HUFFMAN_USED_MAP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[Bzip2Decoder$State.RECEIVE_HUFFMAN_USED_BITMAPS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[Bzip2Decoder$State.RECEIVE_SELECTORS_NUMBER.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[Bzip2Decoder$State.RECEIVE_SELECTORS.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[Bzip2Decoder$State.RECEIVE_HUFFMAN_LENGTH.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[Bzip2Decoder$State.DECODE_HUFFMAN_DATA.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Bzip2Decoder$State[Bzip2Decoder$State.EOF.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
    }
}

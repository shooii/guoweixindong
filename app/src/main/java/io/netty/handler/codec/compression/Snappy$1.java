package io.netty.handler.codec.compression;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class Snappy$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$compression$Snappy$State;

    static {
        int[] iArr = new int[Snappy$State.values().length];
        $SwitchMap$io$netty$handler$codec$compression$Snappy$State = iArr;
        try {
            iArr[Snappy$State.READING_PREAMBLE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Snappy$State[Snappy$State.READING_TAG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Snappy$State[Snappy$State.READING_LITERAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$compression$Snappy$State[Snappy$State.READING_COPY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}

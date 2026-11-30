package io.netty.handler.codec.http;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class HttpObjectDecoder$2 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State;

    static {
        int[] iArr = new int[HttpObjectDecoder$State.values().length];
        $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State = iArr;
        try {
            iArr[HttpObjectDecoder$State.SKIP_CONTROL_CHARS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.READ_CHUNK_SIZE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.READ_INITIAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.READ_HEADER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.READ_VARIABLE_LENGTH_CONTENT.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.READ_FIXED_LENGTH_CONTENT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.READ_CHUNKED_CONTENT.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.READ_CHUNK_DELIMITER.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.READ_CHUNK_FOOTER.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.BAD_MESSAGE.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$HttpObjectDecoder$State[HttpObjectDecoder$State.UPGRADED.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
    }
}

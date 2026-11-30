package io.netty.handler.codec.http.multipart;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public /* synthetic */ class HttpPostStandardRequestDecoder$1 {
    static final /* synthetic */ int[] $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus;

    static {
        int[] iArr = new int[HttpPostRequestDecoder$MultiPartStatus.values().length];
        $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus = iArr;
        try {
            iArr[HttpPostRequestDecoder$MultiPartStatus.DISPOSITION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$io$netty$handler$codec$http$multipart$HttpPostRequestDecoder$MultiPartStatus[HttpPostRequestDecoder$MultiPartStatus.FIELD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}

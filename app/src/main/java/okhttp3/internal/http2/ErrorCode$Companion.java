package okhttp3.internal.http2;

import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ErrorCode$Companion {
    public /* synthetic */ ErrorCode$Companion(ts0 ts0Var) {
        this();
    }

    public final ErrorCode fromHttp2(int i) {
        for (ErrorCode errorCode : ErrorCode.values()) {
            if (errorCode.getHttpCode() == i) {
                return errorCode;
            }
        }
        return null;
    }

    private ErrorCode$Companion() {
    }
}

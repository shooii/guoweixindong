package com.tencent.liteav.videobase.egl;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class d extends IOException {
    private static final long serialVersionUID = 2723743254380545567L;
    private final int mErrorCode;
    private final String mErrorMessage;

    public d(int i, String str) {
        super(str);
        this.mErrorCode = i;
        this.mErrorMessage = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        String str = this.mErrorMessage;
        int i = this.mErrorCode;
        if (str != null) {
            return "EGL error code: " + i + ", " + this.mErrorMessage;
        }
        return "EGL error code: " + i + ", " + super.getMessage();
    }

    public d(int i) {
        this(i, "");
    }

    public d(int i, String str, Throwable th) {
        super(str, th);
        this.mErrorCode = i;
        this.mErrorMessage = str;
    }
}

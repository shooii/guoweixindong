package io.netty.channel.unix;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class Errors$NativeIoException extends IOException {
    private static final long serialVersionUID = 8222160204268655526L;
    private final int expectedErr;
    private final boolean fillInStackTrace;

    public Errors$NativeIoException(String str, int i, boolean z) {
        super(str + "(..) failed: " + Errors.access$000()[-i]);
        this.expectedErr = i;
        this.fillInStackTrace = z;
    }

    public int expectedErr() {
        return this.expectedErr;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        if (!this.fillInStackTrace) {
            return this;
        }
        return super.fillInStackTrace();
    }

    public Errors$NativeIoException(String str, int i) {
        this(str, i, true);
    }
}

package io.netty.util.concurrent;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultPromise$LeanCancellationException extends CancellationException {
    private static final long serialVersionUID = 2794674970981187807L;

    private DefaultPromise$LeanCancellationException() {
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(DefaultPromise.access$000());
        return this;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return CancellationException.class.getName();
    }

    public /* synthetic */ DefaultPromise$LeanCancellationException(DefaultPromise$1 defaultPromise$1) {
        this();
    }
}

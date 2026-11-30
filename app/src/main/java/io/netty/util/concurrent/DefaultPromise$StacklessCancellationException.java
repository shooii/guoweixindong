package io.netty.util.concurrent;

import io.netty.util.internal.ThrowableUtil;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultPromise$StacklessCancellationException extends CancellationException {
    private static final long serialVersionUID = -2974906711413716191L;

    private DefaultPromise$StacklessCancellationException() {
    }

    public static DefaultPromise$StacklessCancellationException newInstance(Class<?> cls, String str) {
        return (DefaultPromise$StacklessCancellationException) ThrowableUtil.unknownStackTrace(new DefaultPromise$StacklessCancellationException(), cls, str);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}

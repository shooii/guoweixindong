package io.netty.channel.pool;

import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class FixedChannelPool$AcquireTimeoutException extends TimeoutException {
    private FixedChannelPool$AcquireTimeoutException() {
        super("Acquire operation took longer then configured maximum time");
    }

    public /* synthetic */ FixedChannelPool$AcquireTimeoutException(FixedChannelPool$1 fixedChannelPool$1) {
        this();
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}

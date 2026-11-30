package io.netty.channel;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class FailedChannelFuture extends CompleteChannelFuture {
    private final Throwable cause;

    public FailedChannelFuture(Channel channel, EventExecutor eventExecutor, Throwable th) {
        super(channel, eventExecutor);
        this.cause = (Throwable) ObjectUtil.checkNotNull(th, "cause");
    }

    public Throwable cause() {
        return this.cause;
    }

    public boolean isSuccess() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFuture sync() {
        PlatformDependent.throwException(this.cause);
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChannelFuture syncUninterruptibly() {
        PlatformDependent.throwException(this.cause);
        return this;
    }

    /* JADX INFO: renamed from: sync, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Future m139sync() throws InterruptedException {
        return sync();
    }

    /* JADX INFO: renamed from: syncUninterruptibly, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Future m140syncUninterruptibly() {
        return syncUninterruptibly();
    }
}

package io.netty.channel;

import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractChannel$CloseFuture extends DefaultChannelPromise {
    public AbstractChannel$CloseFuture(AbstractChannel abstractChannel) {
        super(abstractChannel);
    }

    public boolean setClosed() {
        return super.trySuccess();
    }

    @Override // io.netty.channel.DefaultChannelPromise, io.netty.channel.ChannelPromise
    public ChannelPromise setFailure(Throwable th) {
        throw new IllegalStateException();
    }

    @Override // io.netty.channel.DefaultChannelPromise, io.netty.channel.ChannelPromise
    public ChannelPromise setSuccess() {
        throw new IllegalStateException();
    }

    public boolean tryFailure(Throwable th) {
        throw new IllegalStateException();
    }

    @Override // io.netty.channel.DefaultChannelPromise, io.netty.channel.ChannelPromise
    public boolean trySuccess() {
        throw new IllegalStateException();
    }

    @Override // io.netty.channel.DefaultChannelPromise
    /* JADX INFO: renamed from: setFailure, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise mo94setFailure(Throwable th) {
        return setFailure(th);
    }
}

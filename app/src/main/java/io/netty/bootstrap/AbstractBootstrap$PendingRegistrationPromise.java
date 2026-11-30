package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.DefaultChannelPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.GlobalEventExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractBootstrap$PendingRegistrationPromise extends DefaultChannelPromise {
    private volatile boolean registered;

    public AbstractBootstrap$PendingRegistrationPromise(Channel channel) {
        super(channel);
    }

    @Override // io.netty.channel.DefaultChannelPromise
    public EventExecutor executor() {
        return this.registered ? super.executor() : GlobalEventExecutor.INSTANCE;
    }

    public void registered() {
        this.registered = true;
    }
}

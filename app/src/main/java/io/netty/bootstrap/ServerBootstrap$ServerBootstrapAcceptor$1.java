package io.netty.bootstrap;

import io.netty.channel.Channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ServerBootstrap$ServerBootstrapAcceptor$1 implements Runnable {
    final /* synthetic */ ServerBootstrap$ServerBootstrapAcceptor this$0;
    final /* synthetic */ Channel val$channel;

    public ServerBootstrap$ServerBootstrapAcceptor$1(ServerBootstrap$ServerBootstrapAcceptor serverBootstrap$ServerBootstrapAcceptor, Channel channel) {
        this.this$0 = serverBootstrap$ServerBootstrapAcceptor;
        this.val$channel = channel;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.val$channel.config().setAutoRead(true);
    }
}

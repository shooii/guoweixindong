package io.netty.bootstrap;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Bootstrap$2 implements FutureListener<SocketAddress> {
    final /* synthetic */ Bootstrap this$0;
    final /* synthetic */ Channel val$channel;
    final /* synthetic */ SocketAddress val$localAddress;
    final /* synthetic */ ChannelPromise val$promise;

    public Bootstrap$2(Bootstrap bootstrap, Channel channel, ChannelPromise channelPromise, SocketAddress socketAddress) {
        this.this$0 = bootstrap;
        this.val$channel = channel;
        this.val$promise = channelPromise;
        this.val$localAddress = socketAddress;
    }

    public void operationComplete(Future<SocketAddress> future) throws Exception {
        if (future.cause() == null) {
            Bootstrap.access$100(future.getNow(), this.val$localAddress, this.val$promise);
        } else {
            this.val$channel.close();
            this.val$promise.setFailure(future.cause());
        }
    }
}

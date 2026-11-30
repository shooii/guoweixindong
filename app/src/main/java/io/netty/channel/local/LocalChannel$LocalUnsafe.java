package io.netty.channel.local;

import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.Channel;
import io.netty.channel.ChannelPromise;
import java.net.ConnectException;
import java.net.SocketAddress;
import java.nio.channels.AlreadyConnectedException;
import java.nio.channels.ConnectionPendingException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalChannel$LocalUnsafe extends AbstractChannel$AbstractUnsafe {
    final /* synthetic */ LocalChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private LocalChannel$LocalUnsafe(LocalChannel localChannel) {
        super(localChannel);
        this.this$0 = localChannel;
    }

    @Override // io.netty.channel.Channel$Unsafe
    public void connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        if (channelPromise.setUncancellable() && ensureOpen(channelPromise)) {
            if (LocalChannel.access$500(this.this$0) == LocalChannel$State.CONNECTED) {
                AlreadyConnectedException alreadyConnectedException = new AlreadyConnectedException();
                safeSetFailure(channelPromise, alreadyConnectedException);
                this.this$0.pipeline().fireExceptionCaught(alreadyConnectedException);
                return;
            }
            if (LocalChannel.access$200(this.this$0) != null) {
                throw new ConnectionPendingException();
            }
            LocalChannel.access$202(this.this$0, channelPromise);
            if (LocalChannel.access$500(this.this$0) != LocalChannel$State.BOUND && socketAddress2 == null) {
                socketAddress2 = new LocalAddress(this.this$0);
            }
            if (socketAddress2 != null) {
                try {
                    this.this$0.doBind(socketAddress2);
                } catch (Throwable th) {
                    safeSetFailure(channelPromise, th);
                    close(voidPromise());
                    return;
                }
            }
            Channel channel = LocalChannelRegistry.get(socketAddress);
            if (channel instanceof LocalServerChannel) {
                LocalChannel localChannel = this.this$0;
                LocalChannel.access$602(localChannel, ((LocalServerChannel) channel).serve(localChannel));
            } else {
                safeSetFailure(channelPromise, new ConnectException("connection refused: " + socketAddress));
                close(voidPromise());
            }
        }
    }

    public /* synthetic */ LocalChannel$LocalUnsafe(LocalChannel localChannel, LocalChannel$1 localChannel$1) {
        this(localChannel);
    }
}

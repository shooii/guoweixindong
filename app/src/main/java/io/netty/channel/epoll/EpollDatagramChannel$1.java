package io.netty.channel.epoll;

import io.netty.channel.ChannelPromise;
import java.net.InetAddress;
import java.net.NetworkInterface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class EpollDatagramChannel$1 implements Runnable {
    final /* synthetic */ EpollDatagramChannel this$0;
    final /* synthetic */ InetAddress val$multicastAddress;
    final /* synthetic */ NetworkInterface val$networkInterface;
    final /* synthetic */ ChannelPromise val$promise;
    final /* synthetic */ InetAddress val$source;

    public EpollDatagramChannel$1(EpollDatagramChannel epollDatagramChannel, InetAddress inetAddress, NetworkInterface networkInterface, InetAddress inetAddress2, ChannelPromise channelPromise) {
        this.this$0 = epollDatagramChannel;
        this.val$multicastAddress = inetAddress;
        this.val$networkInterface = networkInterface;
        this.val$source = inetAddress2;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        EpollDatagramChannel.access$000(this.this$0, this.val$multicastAddress, this.val$networkInterface, this.val$source, this.val$promise);
    }
}

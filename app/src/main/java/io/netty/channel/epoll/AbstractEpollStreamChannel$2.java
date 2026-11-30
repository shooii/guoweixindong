package io.netty.channel.epoll;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractEpollStreamChannel$2 implements Runnable {
    final /* synthetic */ AbstractEpollStreamChannel this$0;

    public AbstractEpollStreamChannel$2(AbstractEpollStreamChannel abstractEpollStreamChannel) {
        this.this$0 = abstractEpollStreamChannel;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractEpollStreamChannel.access$000(this.this$0);
    }
}

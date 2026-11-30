package io.netty.channel.epoll;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractEpollStreamChannel$1 implements Runnable {
    final /* synthetic */ AbstractEpollStreamChannel this$0;

    public AbstractEpollStreamChannel$1(AbstractEpollStreamChannel abstractEpollStreamChannel) {
        this.this$0 = abstractEpollStreamChannel;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((AbstractEpollChannel$AbstractEpollUnsafe) this.this$0.unsafe()).flush0();
    }
}

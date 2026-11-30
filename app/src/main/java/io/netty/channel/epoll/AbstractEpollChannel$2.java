package io.netty.channel.epoll;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractEpollChannel$2 implements Runnable {
    final /* synthetic */ AbstractEpollChannel this$0;
    final /* synthetic */ AbstractEpollChannel$AbstractEpollUnsafe val$unsafe;

    public AbstractEpollChannel$2(AbstractEpollChannel abstractEpollChannel, AbstractEpollChannel$AbstractEpollUnsafe abstractEpollChannel$AbstractEpollUnsafe) {
        this.this$0 = abstractEpollChannel;
        this.val$unsafe = abstractEpollChannel$AbstractEpollUnsafe;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.val$unsafe.readPending || this.this$0.mo155config().isAutoRead()) {
            return;
        }
        this.val$unsafe.clearEpollIn0();
    }
}

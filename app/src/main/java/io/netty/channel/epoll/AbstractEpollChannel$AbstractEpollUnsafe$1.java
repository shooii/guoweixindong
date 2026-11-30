package io.netty.channel.epoll;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractEpollChannel$AbstractEpollUnsafe$1 implements Runnable {
    final /* synthetic */ AbstractEpollChannel$AbstractEpollUnsafe this$1;

    public AbstractEpollChannel$AbstractEpollUnsafe$1(AbstractEpollChannel$AbstractEpollUnsafe abstractEpollChannel$AbstractEpollUnsafe) {
        this.this$1 = abstractEpollChannel$AbstractEpollUnsafe;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractEpollChannel$AbstractEpollUnsafe abstractEpollChannel$AbstractEpollUnsafe = this.this$1;
        abstractEpollChannel$AbstractEpollUnsafe.this$0.epollInReadyRunnablePending = false;
        abstractEpollChannel$AbstractEpollUnsafe.epollInReady();
    }
}

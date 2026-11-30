package io.netty.channel.epoll;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractEpollChannel$1 implements Runnable {
    final /* synthetic */ AbstractEpollChannel this$0;

    public AbstractEpollChannel$1(AbstractEpollChannel abstractEpollChannel) {
        this.this$0 = abstractEpollChannel;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.this$0.doDeregister();
        } catch (Throwable th) {
            this.this$0.pipeline().fireExceptionCaught(th);
        }
    }
}

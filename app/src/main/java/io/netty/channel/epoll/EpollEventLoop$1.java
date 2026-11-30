package io.netty.channel.epoll;

import io.netty.util.IntSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class EpollEventLoop$1 implements IntSupplier {
    final /* synthetic */ EpollEventLoop this$0;

    public EpollEventLoop$1(EpollEventLoop epollEventLoop) {
        this.this$0 = epollEventLoop;
    }

    @Override // io.netty.util.IntSupplier
    public int get() throws Exception {
        return EpollEventLoop.access$000(this.this$0);
    }
}

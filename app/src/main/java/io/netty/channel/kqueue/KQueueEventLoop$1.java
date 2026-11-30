package io.netty.channel.kqueue;

import io.netty.util.IntSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KQueueEventLoop$1 implements IntSupplier {
    final /* synthetic */ KQueueEventLoop this$0;

    public KQueueEventLoop$1(KQueueEventLoop kQueueEventLoop) {
        this.this$0 = kQueueEventLoop;
    }

    @Override // io.netty.util.IntSupplier
    public int get() throws Exception {
        return KQueueEventLoop.access$000(this.this$0);
    }
}

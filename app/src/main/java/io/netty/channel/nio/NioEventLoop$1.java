package io.netty.channel.nio;

import io.netty.util.IntSupplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NioEventLoop$1 implements IntSupplier {
    final /* synthetic */ NioEventLoop this$0;

    public NioEventLoop$1(NioEventLoop nioEventLoop) {
        this.this$0 = nioEventLoop;
    }

    @Override // io.netty.util.IntSupplier
    public int get() throws Exception {
        return this.this$0.selectNow();
    }
}

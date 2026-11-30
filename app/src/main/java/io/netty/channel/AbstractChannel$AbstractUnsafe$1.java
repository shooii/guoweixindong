package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannel$AbstractUnsafe$1 implements Runnable {
    final /* synthetic */ AbstractChannel$AbstractUnsafe this$1;
    final /* synthetic */ ChannelPromise val$promise;

    public AbstractChannel$AbstractUnsafe$1(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe, ChannelPromise channelPromise) {
        this.this$1 = abstractChannel$AbstractUnsafe;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractChannel$AbstractUnsafe.access$200(this.this$1, this.val$promise);
    }
}

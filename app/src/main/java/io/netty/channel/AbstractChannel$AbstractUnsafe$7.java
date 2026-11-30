package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannel$AbstractUnsafe$7 implements Runnable {
    final /* synthetic */ AbstractChannel$AbstractUnsafe this$1;
    final /* synthetic */ boolean val$fireChannelInactive;
    final /* synthetic */ ChannelPromise val$promise;

    public AbstractChannel$AbstractUnsafe$7(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe, boolean z, ChannelPromise channelPromise) {
        this.this$1 = abstractChannel$AbstractUnsafe;
        this.val$fireChannelInactive = z;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.this$1.this$0.doDeregister();
            if (this.val$fireChannelInactive) {
                AbstractChannel.access$500(this.this$1.this$0).m110fireChannelInactive();
            }
            if (AbstractChannel.access$000(this.this$1.this$0)) {
            }
        } catch (Throwable th) {
            try {
                AbstractChannel.access$300().warn("Unexpected exception occurred while deregistering a channel.", th);
            } finally {
                if (this.val$fireChannelInactive) {
                    AbstractChannel.access$500(this.this$1.this$0).m110fireChannelInactive();
                }
                if (AbstractChannel.access$000(this.this$1.this$0)) {
                    AbstractChannel.access$002(this.this$1.this$0, false);
                    AbstractChannel.access$500(this.this$1.this$0).m114fireChannelUnregistered();
                }
                this.this$1.safeSetSuccess(this.val$promise);
            }
        }
    }
}

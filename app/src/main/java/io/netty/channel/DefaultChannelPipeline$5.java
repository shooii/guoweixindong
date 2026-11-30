package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DefaultChannelPipeline$5 implements Runnable {
    final /* synthetic */ DefaultChannelPipeline this$0;
    final /* synthetic */ AbstractChannelHandlerContext val$finalCtx;

    public DefaultChannelPipeline$5(DefaultChannelPipeline defaultChannelPipeline, AbstractChannelHandlerContext abstractChannelHandlerContext) {
        this.this$0 = defaultChannelPipeline;
        this.val$finalCtx = abstractChannelHandlerContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        DefaultChannelPipeline.access$300(this.this$0, Thread.currentThread(), this.val$finalCtx, true);
    }
}

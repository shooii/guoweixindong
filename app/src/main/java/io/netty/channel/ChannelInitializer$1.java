package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ChannelInitializer$1 implements Runnable {
    final /* synthetic */ ChannelInitializer this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;

    public ChannelInitializer$1(ChannelInitializer channelInitializer, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = channelInitializer;
        this.val$ctx = channelHandlerContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChannelInitializer.access$000(this.this$0).remove(this.val$ctx);
    }
}

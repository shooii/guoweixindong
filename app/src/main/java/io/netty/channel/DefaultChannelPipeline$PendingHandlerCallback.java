package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class DefaultChannelPipeline$PendingHandlerCallback implements Runnable {
    final AbstractChannelHandlerContext ctx;
    DefaultChannelPipeline$PendingHandlerCallback next;

    public DefaultChannelPipeline$PendingHandlerCallback(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        this.ctx = abstractChannelHandlerContext;
    }

    public abstract void execute();
}

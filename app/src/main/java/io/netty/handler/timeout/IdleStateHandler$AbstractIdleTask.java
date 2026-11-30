package io.netty.handler.timeout;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class IdleStateHandler$AbstractIdleTask implements Runnable {
    private final ChannelHandlerContext ctx;

    public IdleStateHandler$AbstractIdleTask(ChannelHandlerContext channelHandlerContext) {
        this.ctx = channelHandlerContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.ctx.channel().isOpen()) {
            run(this.ctx);
        }
    }

    public abstract void run(ChannelHandlerContext channelHandlerContext);
}

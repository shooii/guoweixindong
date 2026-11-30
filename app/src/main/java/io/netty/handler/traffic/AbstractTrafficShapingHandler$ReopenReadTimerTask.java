package io.netty.handler.traffic;

import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AbstractTrafficShapingHandler$ReopenReadTimerTask implements Runnable {
    final ChannelHandlerContext ctx;

    public AbstractTrafficShapingHandler$ReopenReadTimerTask(ChannelHandlerContext channelHandlerContext) {
        this.ctx = channelHandlerContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        Channel channel = this.ctx.channel();
        ChannelConfig channelConfigConfig = channel.config();
        if (channelConfigConfig.isAutoRead() || !AbstractTrafficShapingHandler.isHandlerActive(this.ctx)) {
            if (AbstractTrafficShapingHandler.access$000().isDebugEnabled()) {
                if (!channelConfigConfig.isAutoRead() || AbstractTrafficShapingHandler.isHandlerActive(this.ctx)) {
                    if (AbstractTrafficShapingHandler.access$000().isDebugEnabled()) {
                        AbstractTrafficShapingHandler.access$000().debug("Normal unsuspend: " + channelConfigConfig.isAutoRead() + ':' + AbstractTrafficShapingHandler.isHandlerActive(this.ctx));
                    }
                } else if (AbstractTrafficShapingHandler.access$000().isDebugEnabled()) {
                    AbstractTrafficShapingHandler.access$000().debug("Unsuspend: " + channelConfigConfig.isAutoRead() + ':' + AbstractTrafficShapingHandler.isHandlerActive(this.ctx));
                }
            }
            channel.attr(AbstractTrafficShapingHandler.READ_SUSPENDED).set(Boolean.FALSE);
            channelConfigConfig.setAutoRead(true);
            channel.read();
        } else {
            if (AbstractTrafficShapingHandler.access$000().isDebugEnabled()) {
                AbstractTrafficShapingHandler.access$000().debug("Not unsuspend: " + channelConfigConfig.isAutoRead() + ':' + AbstractTrafficShapingHandler.isHandlerActive(this.ctx));
            }
            channel.attr(AbstractTrafficShapingHandler.READ_SUSPENDED).set(Boolean.FALSE);
        }
        if (AbstractTrafficShapingHandler.access$000().isDebugEnabled()) {
            AbstractTrafficShapingHandler.access$000().debug("Unsuspend final status => " + channelConfigConfig.isAutoRead() + ':' + AbstractTrafficShapingHandler.isHandlerActive(this.ctx));
        }
    }
}

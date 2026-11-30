package io.netty.channel.group;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DefaultChannelGroupFuture$1 implements ChannelFutureListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ DefaultChannelGroupFuture this$0;

    public DefaultChannelGroupFuture$1(DefaultChannelGroupFuture defaultChannelGroupFuture) {
        this.this$0 = defaultChannelGroupFuture;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        boolean z;
        boolean zIsSuccess = channelFuture.isSuccess();
        synchronized (this.this$0) {
            DefaultChannelGroupFuture defaultChannelGroupFuture = this.this$0;
            try {
                if (zIsSuccess) {
                    DefaultChannelGroupFuture.access$008(defaultChannelGroupFuture);
                } else {
                    DefaultChannelGroupFuture.access$108(defaultChannelGroupFuture);
                }
                z = DefaultChannelGroupFuture.access$000(this.this$0) + DefaultChannelGroupFuture.access$100(this.this$0) == DefaultChannelGroupFuture.access$200(this.this$0).size();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            if (DefaultChannelGroupFuture.access$100(this.this$0) <= 0) {
                DefaultChannelGroupFuture.access$400(this.this$0);
                return;
            }
            ArrayList arrayList = new ArrayList(DefaultChannelGroupFuture.access$100(this.this$0));
            for (ChannelFuture channelFuture2 : DefaultChannelGroupFuture.access$200(this.this$0).values()) {
                if (!channelFuture2.isSuccess()) {
                    arrayList.add(new DefaultChannelGroupFuture$DefaultEntry(channelFuture2.channel(), channelFuture2.cause()));
                }
            }
            DefaultChannelGroupFuture.access$300(this.this$0, new ChannelGroupException(arrayList));
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}

package io.netty.channel.pool;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FixedChannelPool$5$1 implements FutureListener<Void> {
    final /* synthetic */ FixedChannelPool$5 this$1;

    public FixedChannelPool$5$1(FixedChannelPool$5 fixedChannelPool$5) {
        this.this$1 = fixedChannelPool$5;
    }

    public void operationComplete(Future<Void> future) throws Exception {
        boolean zIsSuccess = future.isSuccess();
        FixedChannelPool$5 fixedChannelPool$5 = this.this$1;
        if (zIsSuccess) {
            fixedChannelPool$5.val$closeComplete.setSuccess((Object) null);
        } else {
            fixedChannelPool$5.val$closeComplete.setFailure(future.cause());
        }
    }
}

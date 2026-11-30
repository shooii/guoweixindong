package io.netty.channel.pool;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannelPoolMap$1 implements GenericFutureListener<Future<? super Void>> {
    final /* synthetic */ AbstractChannelPoolMap this$0;
    final /* synthetic */ Promise val$removePromise;

    public AbstractChannelPoolMap$1(AbstractChannelPoolMap abstractChannelPoolMap, Promise promise) {
        this.this$0 = abstractChannelPoolMap;
        this.val$removePromise = promise;
    }

    public void operationComplete(Future<? super Void> future) throws Exception {
        boolean zIsSuccess = future.isSuccess();
        Promise promise = this.val$removePromise;
        if (zIsSuccess) {
            promise.setSuccess(Boolean.TRUE);
        } else {
            promise.setFailure(future.cause());
        }
    }
}

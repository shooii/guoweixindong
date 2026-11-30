package io.netty.resolver;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.util.List;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CompositeNameResolver$2<T> implements FutureListener<List<T>> {
    final /* synthetic */ CompositeNameResolver this$0;
    final /* synthetic */ String val$inetHost;
    final /* synthetic */ Promise val$promise;
    final /* synthetic */ int val$resolverIndex;

    public CompositeNameResolver$2(CompositeNameResolver compositeNameResolver, Promise promise, String str, int i) {
        this.this$0 = compositeNameResolver;
        this.val$promise = promise;
        this.val$inetHost = str;
        this.val$resolverIndex = i;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<List<T>> future) throws Exception {
        if (future.isSuccess()) {
            this.val$promise.setSuccess(future.getNow());
        } else {
            CompositeNameResolver.access$100(this.this$0, this.val$inetHost, this.val$promise, this.val$resolverIndex + 1, future.cause());
        }
    }
}

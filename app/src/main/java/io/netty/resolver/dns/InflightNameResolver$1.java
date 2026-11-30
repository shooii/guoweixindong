package io.netty.resolver.dns;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;

/* JADX INFO: Add missing generic type declarations: [U] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InflightNameResolver$1<U> implements FutureListener<U> {
    final /* synthetic */ InflightNameResolver this$0;
    final /* synthetic */ Promise val$promise;

    public InflightNameResolver$1(InflightNameResolver inflightNameResolver, Promise promise) {
        this.this$0 = inflightNameResolver;
        this.val$promise = promise;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<U> future) throws Exception {
        InflightNameResolver.access$000(future, this.val$promise);
    }
}

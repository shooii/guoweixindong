package io.netty.resolver.dns;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: Add missing generic type declarations: [U] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InflightNameResolver$2<U> implements FutureListener<U> {
    final /* synthetic */ InflightNameResolver this$0;
    final /* synthetic */ String val$inetHost;
    final /* synthetic */ ConcurrentMap val$resolveMap;

    public InflightNameResolver$2(InflightNameResolver inflightNameResolver, ConcurrentMap concurrentMap, String str) {
        this.this$0 = inflightNameResolver;
        this.val$resolveMap = concurrentMap;
        this.val$inetHost = str;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<U> future) throws Exception {
        this.val$resolveMap.remove(this.val$inetHost);
    }
}

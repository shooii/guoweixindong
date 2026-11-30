package io.netty.resolver;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class RoundRobinInetAddressResolver$2 implements FutureListener<List<InetAddress>> {
    final /* synthetic */ RoundRobinInetAddressResolver this$0;
    final /* synthetic */ Promise val$promise;

    public RoundRobinInetAddressResolver$2(RoundRobinInetAddressResolver roundRobinInetAddressResolver, Promise promise) {
        this.this$0 = roundRobinInetAddressResolver;
        this.val$promise = promise;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<List<InetAddress>> future) throws Exception {
        if (!future.isSuccess()) {
            this.val$promise.setFailure(future.cause());
            return;
        }
        List list = (List) future.getNow();
        if (list.isEmpty()) {
            this.val$promise.setSuccess(list);
            return;
        }
        ArrayList arrayList = new ArrayList(list);
        Collections.rotate(arrayList, RoundRobinInetAddressResolver.access$000(list.size()));
        this.val$promise.setSuccess(arrayList);
    }
}

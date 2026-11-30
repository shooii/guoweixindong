package io.netty.resolver;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class RoundRobinInetAddressResolver$1 implements FutureListener<List<InetAddress>> {
    final /* synthetic */ RoundRobinInetAddressResolver this$0;
    final /* synthetic */ String val$inetHost;
    final /* synthetic */ Promise val$promise;

    public RoundRobinInetAddressResolver$1(RoundRobinInetAddressResolver roundRobinInetAddressResolver, Promise promise, String str) {
        this.this$0 = roundRobinInetAddressResolver;
        this.val$promise = promise;
        this.val$inetHost = str;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<List<InetAddress>> future) throws Exception {
        if (!future.isSuccess()) {
            this.val$promise.setFailure(future.cause());
            return;
        }
        List list = (List) future.getNow();
        int size = list.size();
        Promise promise = this.val$promise;
        if (size > 0) {
            promise.setSuccess(list.get(RoundRobinInetAddressResolver.access$000(size)));
        } else {
            promise.setFailure(new UnknownHostException(this.val$inetHost));
        }
    }
}

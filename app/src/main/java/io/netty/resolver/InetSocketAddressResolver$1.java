package io.netty.resolver;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.net.InetAddress;
import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InetSocketAddressResolver$1 implements FutureListener<InetAddress> {
    final /* synthetic */ InetSocketAddressResolver this$0;
    final /* synthetic */ Promise val$promise;
    final /* synthetic */ InetSocketAddress val$unresolvedAddress;

    public InetSocketAddressResolver$1(InetSocketAddressResolver inetSocketAddressResolver, Promise promise, InetSocketAddress inetSocketAddress) {
        this.this$0 = inetSocketAddressResolver;
        this.val$promise = promise;
        this.val$unresolvedAddress = inetSocketAddress;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<InetAddress> future) throws Exception {
        boolean zIsSuccess = future.isSuccess();
        Promise promise = this.val$promise;
        if (zIsSuccess) {
            promise.setSuccess(new InetSocketAddress((InetAddress) future.getNow(), this.val$unresolvedAddress.getPort()));
        } else {
            promise.setFailure(future.cause());
        }
    }
}

package io.netty.resolver;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class InetSocketAddressResolver$2 implements FutureListener<List<InetAddress>> {
    final /* synthetic */ InetSocketAddressResolver this$0;
    final /* synthetic */ Promise val$promise;
    final /* synthetic */ InetSocketAddress val$unresolvedAddress;

    public InetSocketAddressResolver$2(InetSocketAddressResolver inetSocketAddressResolver, InetSocketAddress inetSocketAddress, Promise promise) {
        this.this$0 = inetSocketAddressResolver;
        this.val$unresolvedAddress = inetSocketAddress;
        this.val$promise = promise;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<List<InetAddress>> future) throws Exception {
        if (!future.isSuccess()) {
            this.val$promise.setFailure(future.cause());
            return;
        }
        List list = (List) future.getNow();
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress((InetAddress) it.next(), this.val$unresolvedAddress.getPort()));
        }
        this.val$promise.setSuccess(arrayList);
    }
}

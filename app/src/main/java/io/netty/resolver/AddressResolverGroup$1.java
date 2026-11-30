package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AddressResolverGroup$1 implements FutureListener<Object> {
    final /* synthetic */ AddressResolverGroup this$0;
    final /* synthetic */ EventExecutor val$executor;
    final /* synthetic */ AddressResolver val$newResolver;

    public AddressResolverGroup$1(AddressResolverGroup addressResolverGroup, EventExecutor eventExecutor, AddressResolver addressResolver) {
        this.this$0 = addressResolverGroup;
        this.val$executor = eventExecutor;
        this.val$newResolver = addressResolver;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<Object> future) {
        synchronized (AddressResolverGroup.access$000(this.this$0)) {
            AddressResolverGroup.access$000(this.this$0).remove(this.val$executor);
            AddressResolverGroup.access$100(this.this$0).remove(this.val$executor);
        }
        this.val$newResolver.close();
    }
}

package io.netty.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MultithreadEventExecutorGroup$1 implements FutureListener<Object> {
    final /* synthetic */ MultithreadEventExecutorGroup this$0;

    public MultithreadEventExecutorGroup$1(MultithreadEventExecutorGroup multithreadEventExecutorGroup) {
        this.this$0 = multithreadEventExecutorGroup;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<Object> future) throws Exception {
        if (MultithreadEventExecutorGroup.access$000(this.this$0).incrementAndGet() == MultithreadEventExecutorGroup.access$100(this.this$0).length) {
            MultithreadEventExecutorGroup.access$200(this.this$0).setSuccess(null);
        }
    }
}

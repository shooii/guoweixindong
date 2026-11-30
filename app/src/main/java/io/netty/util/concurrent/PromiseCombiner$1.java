package io.netty.util.concurrent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PromiseCombiner$1 implements GenericFutureListener<Future<?>> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ PromiseCombiner this$0;

    public PromiseCombiner$1(PromiseCombiner promiseCombiner) {
        this.this$0 = promiseCombiner;
    }

    public static /* synthetic */ void access$100(PromiseCombiner$1 promiseCombiner$1, Future future) {
        promiseCombiner$1.operationComplete0(future);
    }

    private void operationComplete0(Future<?> future) {
        PromiseCombiner.access$204(this.this$0);
        if (!future.isSuccess() && PromiseCombiner.access$300(this.this$0) == null) {
            PromiseCombiner.access$302(this.this$0, future.cause());
        }
        if (PromiseCombiner.access$200(this.this$0) != PromiseCombiner.access$400(this.this$0) || PromiseCombiner.access$500(this.this$0) == null) {
            return;
        }
        PromiseCombiner.access$600(this.this$0);
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<?> future) {
        if (PromiseCombiner.access$000(this.this$0).inEventLoop()) {
            operationComplete0(future);
        } else {
            PromiseCombiner.access$000(this.this$0).execute(new PromiseCombiner$1$1(this, future));
        }
    }
}

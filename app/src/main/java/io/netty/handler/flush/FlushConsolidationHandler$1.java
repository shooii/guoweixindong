package io.netty.handler.flush;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FlushConsolidationHandler$1 implements Runnable {
    final /* synthetic */ FlushConsolidationHandler this$0;

    public FlushConsolidationHandler$1(FlushConsolidationHandler flushConsolidationHandler) {
        this.this$0 = flushConsolidationHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (FlushConsolidationHandler.access$000(this.this$0) <= 0 || FlushConsolidationHandler.access$100(this.this$0)) {
            return;
        }
        FlushConsolidationHandler.access$002(this.this$0, 0);
        FlushConsolidationHandler.access$202(this.this$0, null);
        FlushConsolidationHandler.access$300(this.this$0).flush();
    }
}

package io.netty.util;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.shaded.org.jctools.queues.MessagePassingQueue;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Recycler$2<T> extends FastThreadLocal<Recycler$LocalPool<T>> {
    final /* synthetic */ Recycler this$0;

    public Recycler$2(Recycler recycler) {
        this.this$0 = recycler;
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    public Recycler$LocalPool<T> initialValue() {
        return new Recycler$LocalPool<>(Recycler.access$000(this.this$0), Recycler.access$100(this.this$0), Recycler.access$200(this.this$0));
    }

    public void onRemoval(Recycler$LocalPool<T> recycler$LocalPool) throws Exception {
        super.onRemoval(recycler$LocalPool);
        MessagePassingQueue messagePassingQueueAccess$300 = Recycler$LocalPool.access$300(recycler$LocalPool);
        Recycler$LocalPool.access$302(recycler$LocalPool, null);
        Recycler$LocalPool.access$402(recycler$LocalPool, null);
        messagePassingQueueAccess$300.clear();
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    public /* bridge */ /* synthetic */ void onRemoval(Object obj) throws Exception {
        onRemoval((Recycler$LocalPool) obj);
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() throws Exception {
        return initialValue();
    }
}

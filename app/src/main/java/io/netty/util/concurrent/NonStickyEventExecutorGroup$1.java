package io.netty.util.concurrent;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class NonStickyEventExecutorGroup$1 implements Iterator<EventExecutor> {
    final /* synthetic */ NonStickyEventExecutorGroup this$0;
    final /* synthetic */ Iterator val$itr;

    public NonStickyEventExecutorGroup$1(NonStickyEventExecutorGroup nonStickyEventExecutorGroup, Iterator it) {
        this.this$0 = nonStickyEventExecutorGroup;
        this.val$itr = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.val$itr.hasNext();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public EventExecutor next() {
        return NonStickyEventExecutorGroup.access$000(this.this$0, (EventExecutor) this.val$itr.next());
    }

    @Override // java.util.Iterator
    public void remove() {
        this.val$itr.remove();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ EventExecutor next() {
        return next();
    }
}

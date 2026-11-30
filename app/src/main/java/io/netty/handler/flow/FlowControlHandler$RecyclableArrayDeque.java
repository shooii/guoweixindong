package io.netty.handler.flow;

import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectPool$Handle;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class FlowControlHandler$RecyclableArrayDeque extends ArrayDeque<Object> {
    private static final int DEFAULT_NUM_ELEMENTS = 2;
    private static final ObjectPool<FlowControlHandler$RecyclableArrayDeque> RECYCLER = ObjectPool.newPool(new FlowControlHandler$RecyclableArrayDeque$1());
    private static final long serialVersionUID = 0;
    private final ObjectPool$Handle<FlowControlHandler$RecyclableArrayDeque> handle;

    private FlowControlHandler$RecyclableArrayDeque(int i, ObjectPool$Handle<FlowControlHandler$RecyclableArrayDeque> objectPool$Handle) {
        super(i);
        this.handle = objectPool$Handle;
    }

    public static FlowControlHandler$RecyclableArrayDeque newInstance() {
        return RECYCLER.get();
    }

    public void recycle() {
        clear();
        this.handle.recycle(this);
    }

    public /* synthetic */ FlowControlHandler$RecyclableArrayDeque(int i, ObjectPool$Handle objectPool$Handle, FlowControlHandler$1 flowControlHandler$1) {
        this(i, objectPool$Handle);
    }
}

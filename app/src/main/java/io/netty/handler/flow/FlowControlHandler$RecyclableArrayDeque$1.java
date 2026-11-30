package io.netty.handler.flow;

import io.netty.util.internal.ObjectPool$Handle;
import io.netty.util.internal.ObjectPool$ObjectCreator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FlowControlHandler$RecyclableArrayDeque$1 implements ObjectPool$ObjectCreator<FlowControlHandler$RecyclableArrayDeque> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.util.internal.ObjectPool$ObjectCreator
    public FlowControlHandler$RecyclableArrayDeque newObject(ObjectPool$Handle<FlowControlHandler$RecyclableArrayDeque> objectPool$Handle) {
        return new FlowControlHandler$RecyclableArrayDeque(2, objectPool$Handle, null);
    }

    @Override // io.netty.util.internal.ObjectPool$ObjectCreator
    public /* bridge */ /* synthetic */ FlowControlHandler$RecyclableArrayDeque newObject(ObjectPool$Handle<FlowControlHandler$RecyclableArrayDeque> objectPool$Handle) {
        return newObject(objectPool$Handle);
    }
}

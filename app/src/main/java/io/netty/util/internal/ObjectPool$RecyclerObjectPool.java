package io.netty.util.internal;

import io.netty.util.Recycler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ObjectPool$RecyclerObjectPool<T> extends ObjectPool<T> {
    private final Recycler<T> recycler;

    public ObjectPool$RecyclerObjectPool(ObjectPool$ObjectCreator<T> objectPool$ObjectCreator) {
        this.recycler = new ObjectPool$RecyclerObjectPool$1(this, objectPool$ObjectCreator);
    }

    @Override // io.netty.util.internal.ObjectPool
    public T get() {
        return this.recycler.get();
    }
}

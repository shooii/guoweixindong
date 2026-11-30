package io.netty.util.internal;

import io.netty.util.Recycler;
import io.netty.util.Recycler$Handle;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ObjectPool$RecyclerObjectPool$1<T> extends Recycler<T> {
    final /* synthetic */ ObjectPool$RecyclerObjectPool this$0;
    final /* synthetic */ ObjectPool$ObjectCreator val$creator;

    public ObjectPool$RecyclerObjectPool$1(ObjectPool$RecyclerObjectPool objectPool$RecyclerObjectPool, ObjectPool$ObjectCreator objectPool$ObjectCreator) {
        this.this$0 = objectPool$RecyclerObjectPool;
        this.val$creator = objectPool$ObjectCreator;
    }

    @Override // io.netty.util.Recycler
    public T newObject(Recycler$Handle<T> recycler$Handle) {
        return (T) this.val$creator.newObject(recycler$Handle);
    }
}

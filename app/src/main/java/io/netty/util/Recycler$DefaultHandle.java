package io.netty.util;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Recycler$DefaultHandle<T> implements Recycler$Handle<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int STATE_AVAILABLE = 1;
    private static final int STATE_CLAIMED = 0;
    private static final AtomicIntegerFieldUpdater<Recycler$DefaultHandle<?>> STATE_UPDATER = AtomicIntegerFieldUpdater.newUpdater(Recycler$DefaultHandle.class, "state");
    private final Recycler$LocalPool<T> localPool;
    private volatile int state;
    private T value;

    public Recycler$DefaultHandle(Recycler$LocalPool<T> recycler$LocalPool) {
        this.localPool = recycler$LocalPool;
    }

    public T get() {
        return this.value;
    }

    @Override // io.netty.util.internal.ObjectPool$Handle
    public void recycle(Object obj) {
        if (obj == this.value) {
            this.localPool.release(this);
        } else {
            xm5.a("object does not belong to handle");
        }
    }

    public void set(T t) {
        this.value = t;
    }

    public void toAvailable() {
        if (STATE_UPDATER.getAndSet(this, 1) != 1) {
            return;
        }
        uk5.a("Object has been recycled already.");
    }

    public void toClaimed() {
        this.state = 0;
    }
}

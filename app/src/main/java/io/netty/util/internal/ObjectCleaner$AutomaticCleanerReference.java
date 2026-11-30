package io.netty.util.internal;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ObjectCleaner$AutomaticCleanerReference extends WeakReference<Object> {
    private final Runnable cleanupTask;

    public ObjectCleaner$AutomaticCleanerReference(Object obj, Runnable runnable) {
        super(obj, ObjectCleaner.access$200());
        this.cleanupTask = runnable;
    }

    public void cleanup() {
        this.cleanupTask.run();
    }

    @Override // java.lang.ref.Reference
    public void clear() {
        ObjectCleaner.access$000().remove(this);
        super.clear();
    }

    @Override // java.lang.ref.Reference
    public /* bridge */ /* synthetic */ Object get() {
        return get();
    }

    @Override // java.lang.ref.Reference
    public Thread get() {
        return null;
    }
}

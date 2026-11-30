package io.netty.util.internal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class ObjectPool<T> {
    public static <T> ObjectPool<T> newPool(ObjectPool$ObjectCreator<T> objectPool$ObjectCreator) {
        return new ObjectPool$RecyclerObjectPool((ObjectPool$ObjectCreator) ObjectUtil.checkNotNull(objectPool$ObjectCreator, "creator"));
    }

    public abstract T get();
}

package io.netty.util.internal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PendingWrite$1 implements ObjectPool$ObjectCreator<PendingWrite> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.util.internal.ObjectPool$ObjectCreator
    public PendingWrite newObject(ObjectPool$Handle<PendingWrite> objectPool$Handle) {
        return new PendingWrite(objectPool$Handle, null);
    }

    @Override // io.netty.util.internal.ObjectPool$ObjectCreator
    public /* bridge */ /* synthetic */ PendingWrite newObject(ObjectPool$Handle<PendingWrite> objectPool$Handle) {
        return newObject(objectPool$Handle);
    }
}

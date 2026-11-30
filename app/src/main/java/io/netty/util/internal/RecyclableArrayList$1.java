package io.netty.util.internal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class RecyclableArrayList$1 implements ObjectPool$ObjectCreator<RecyclableArrayList> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.util.internal.ObjectPool$ObjectCreator
    public RecyclableArrayList newObject(ObjectPool$Handle<RecyclableArrayList> objectPool$Handle) {
        return new RecyclableArrayList(objectPool$Handle, (RecyclableArrayList$1) null);
    }

    @Override // io.netty.util.internal.ObjectPool$ObjectCreator
    public /* bridge */ /* synthetic */ RecyclableArrayList newObject(ObjectPool$Handle<RecyclableArrayList> objectPool$Handle) {
        return newObject(objectPool$Handle);
    }
}

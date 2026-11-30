package io.netty.channel;

import io.netty.util.internal.ObjectPool$Handle;
import io.netty.util.internal.ObjectPool$ObjectCreator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PendingWriteQueue$PendingWrite$1 implements ObjectPool$ObjectCreator<PendingWriteQueue$PendingWrite> {
    public PendingWriteQueue$PendingWrite newObject(ObjectPool$Handle<PendingWriteQueue$PendingWrite> objectPool$Handle) {
        return new PendingWriteQueue$PendingWrite(objectPool$Handle, null);
    }

    /* JADX INFO: renamed from: newObject, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m142newObject(ObjectPool$Handle objectPool$Handle) {
        return newObject((ObjectPool$Handle<PendingWriteQueue$PendingWrite>) objectPool$Handle);
    }
}

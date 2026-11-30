package io.netty.buffer;

import io.netty.util.internal.ObjectPool$Handle;
import io.netty.util.internal.ObjectPool$ObjectCreator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ByteBufUtil$ThreadLocalUnsafeDirectByteBuf$1 implements ObjectPool$ObjectCreator<ByteBufUtil$ThreadLocalUnsafeDirectByteBuf> {
    public ByteBufUtil$ThreadLocalUnsafeDirectByteBuf newObject(ObjectPool$Handle<ByteBufUtil$ThreadLocalUnsafeDirectByteBuf> objectPool$Handle) {
        return new ByteBufUtil$ThreadLocalUnsafeDirectByteBuf(objectPool$Handle, null);
    }

    /* JADX INFO: renamed from: newObject, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m75newObject(ObjectPool$Handle objectPool$Handle) {
        return newObject((ObjectPool$Handle<ByteBufUtil$ThreadLocalUnsafeDirectByteBuf>) objectPool$Handle);
    }
}

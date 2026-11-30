package io.netty.buffer;

import com.umeng.analytics.pro.bc;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectPool$Handle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ByteBufUtil$ThreadLocalUnsafeDirectByteBuf extends UnpooledUnsafeDirectByteBuf {
    private static final ObjectPool<ByteBufUtil$ThreadLocalUnsafeDirectByteBuf> RECYCLER = ObjectPool.newPool(new ByteBufUtil$ThreadLocalUnsafeDirectByteBuf$1());
    private final ObjectPool$Handle<ByteBufUtil$ThreadLocalUnsafeDirectByteBuf> handle;

    private ByteBufUtil$ThreadLocalUnsafeDirectByteBuf(ObjectPool$Handle<ByteBufUtil$ThreadLocalUnsafeDirectByteBuf> objectPool$Handle) {
        super(UnpooledByteBufAllocator.DEFAULT, bc.e, Integer.MAX_VALUE);
        this.handle = objectPool$Handle;
    }

    public static ByteBufUtil$ThreadLocalUnsafeDirectByteBuf newInstance() {
        ByteBufUtil$ThreadLocalUnsafeDirectByteBuf byteBufUtil$ThreadLocalUnsafeDirectByteBuf = (ByteBufUtil$ThreadLocalUnsafeDirectByteBuf) RECYCLER.get();
        byteBufUtil$ThreadLocalUnsafeDirectByteBuf.resetRefCnt();
        return byteBufUtil$ThreadLocalUnsafeDirectByteBuf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.buffer.UnpooledDirectByteBuf
    public void deallocate() {
        if (capacity() > ByteBufUtil.access$700()) {
            super.deallocate();
        } else {
            clear();
            this.handle.recycle(this);
        }
    }

    public /* synthetic */ ByteBufUtil$ThreadLocalUnsafeDirectByteBuf(ObjectPool$Handle objectPool$Handle, ByteBufUtil$1 byteBufUtil$1) {
        this(objectPool$Handle);
    }
}

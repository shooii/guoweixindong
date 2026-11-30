package io.netty.buffer;

import com.umeng.analytics.pro.bc;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectPool$Handle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ByteBufUtil$ThreadLocalDirectByteBuf extends UnpooledDirectByteBuf {
    private static final ObjectPool<ByteBufUtil$ThreadLocalDirectByteBuf> RECYCLER = ObjectPool.newPool(new ByteBufUtil$ThreadLocalDirectByteBuf$1());
    private final ObjectPool$Handle<ByteBufUtil$ThreadLocalDirectByteBuf> handle;

    private ByteBufUtil$ThreadLocalDirectByteBuf(ObjectPool$Handle<ByteBufUtil$ThreadLocalDirectByteBuf> objectPool$Handle) {
        super(UnpooledByteBufAllocator.DEFAULT, bc.e, Integer.MAX_VALUE);
        this.handle = objectPool$Handle;
    }

    public static ByteBufUtil$ThreadLocalDirectByteBuf newInstance() {
        ByteBufUtil$ThreadLocalDirectByteBuf byteBufUtil$ThreadLocalDirectByteBuf = (ByteBufUtil$ThreadLocalDirectByteBuf) RECYCLER.get();
        byteBufUtil$ThreadLocalDirectByteBuf.resetRefCnt();
        return byteBufUtil$ThreadLocalDirectByteBuf;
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

    public /* synthetic */ ByteBufUtil$ThreadLocalDirectByteBuf(ObjectPool$Handle objectPool$Handle, ByteBufUtil$1 byteBufUtil$1) {
        this(objectPool$Handle);
    }
}

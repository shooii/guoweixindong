package io.netty.buffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PooledByteBufAllocator$1 implements Runnable {
    final /* synthetic */ PooledByteBufAllocator this$0;

    public PooledByteBufAllocator$1(PooledByteBufAllocator pooledByteBufAllocator) {
        this.this$0 = pooledByteBufAllocator;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.this$0.trimCurrentThreadCache();
    }
}

package io.netty.channel;

import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectPool$Handle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class PendingWriteQueue$PendingWrite {
    private static final ObjectPool<PendingWriteQueue$PendingWrite> RECYCLER = ObjectPool.newPool(new PendingWriteQueue$PendingWrite$1());
    private final ObjectPool$Handle<PendingWriteQueue$PendingWrite> handle;
    private Object msg;
    private PendingWriteQueue$PendingWrite next;
    private ChannelPromise promise;
    private long size;

    private PendingWriteQueue$PendingWrite(ObjectPool$Handle<PendingWriteQueue$PendingWrite> objectPool$Handle) {
        this.handle = objectPool$Handle;
    }

    public static /* synthetic */ PendingWriteQueue$PendingWrite access$000(PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite) {
        return pendingWriteQueue$PendingWrite.next;
    }

    public static /* synthetic */ PendingWriteQueue$PendingWrite access$002(PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite, PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite2) {
        pendingWriteQueue$PendingWrite.next = pendingWriteQueue$PendingWrite2;
        return pendingWriteQueue$PendingWrite2;
    }

    public static /* synthetic */ long access$100(PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite) {
        return pendingWriteQueue$PendingWrite.size;
    }

    public static /* synthetic */ Object access$200(PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite) {
        return pendingWriteQueue$PendingWrite.msg;
    }

    public static /* synthetic */ ChannelPromise access$300(PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite) {
        return pendingWriteQueue$PendingWrite.promise;
    }

    public static /* synthetic */ void access$400(PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite) {
        pendingWriteQueue$PendingWrite.recycle();
    }

    public static PendingWriteQueue$PendingWrite newInstance(Object obj, int i, ChannelPromise channelPromise) {
        PendingWriteQueue$PendingWrite pendingWriteQueue$PendingWrite = (PendingWriteQueue$PendingWrite) RECYCLER.get();
        pendingWriteQueue$PendingWrite.size = i;
        pendingWriteQueue$PendingWrite.msg = obj;
        pendingWriteQueue$PendingWrite.promise = channelPromise;
        return pendingWriteQueue$PendingWrite;
    }

    private void recycle() {
        this.size = 0L;
        this.next = null;
        this.msg = null;
        this.promise = null;
        this.handle.recycle(this);
    }

    public /* synthetic */ PendingWriteQueue$PendingWrite(ObjectPool$Handle objectPool$Handle, PendingWriteQueue$1 pendingWriteQueue$1) {
        this(objectPool$Handle);
    }
}

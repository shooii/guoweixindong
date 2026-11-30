package io.netty.channel;

import io.netty.buffer.Unpooled;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectPool;
import io.netty.util.internal.ObjectPool$Handle;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ChannelOutboundBuffer$Entry {
    private static final ObjectPool<ChannelOutboundBuffer$Entry> RECYCLER = ObjectPool.newPool(new ChannelOutboundBuffer$Entry$1());
    ByteBuffer buf;
    ByteBuffer[] bufs;
    boolean cancelled;
    int count;
    private final ObjectPool$Handle<ChannelOutboundBuffer$Entry> handle;
    Object msg;
    ChannelOutboundBuffer$Entry next;
    int pendingSize;
    long progress;
    ChannelPromise promise;
    long total;

    private ChannelOutboundBuffer$Entry(ObjectPool$Handle<ChannelOutboundBuffer$Entry> objectPool$Handle) {
        this.count = -1;
        this.handle = objectPool$Handle;
    }

    public static ChannelOutboundBuffer$Entry newInstance(Object obj, int i, long j, ChannelPromise channelPromise) {
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = (ChannelOutboundBuffer$Entry) RECYCLER.get();
        channelOutboundBuffer$Entry.msg = obj;
        channelOutboundBuffer$Entry.pendingSize = i + ChannelOutboundBuffer.CHANNEL_OUTBOUND_BUFFER_ENTRY_OVERHEAD;
        channelOutboundBuffer$Entry.total = j;
        channelOutboundBuffer$Entry.promise = channelPromise;
        return channelOutboundBuffer$Entry;
    }

    public int cancel() {
        if (this.cancelled) {
            return 0;
        }
        this.cancelled = true;
        int i = this.pendingSize;
        ReferenceCountUtil.safeRelease(this.msg);
        this.msg = Unpooled.EMPTY_BUFFER;
        this.pendingSize = 0;
        this.total = 0L;
        this.progress = 0L;
        this.bufs = null;
        this.buf = null;
        return i;
    }

    public void recycle() {
        this.next = null;
        this.bufs = null;
        this.buf = null;
        this.msg = null;
        this.promise = null;
        this.progress = 0L;
        this.total = 0L;
        this.pendingSize = 0;
        this.count = -1;
        this.cancelled = false;
        this.handle.recycle(this);
    }

    public ChannelOutboundBuffer$Entry recycleAndGetNext() {
        ChannelOutboundBuffer$Entry channelOutboundBuffer$Entry = this.next;
        recycle();
        return channelOutboundBuffer$Entry;
    }

    public /* synthetic */ ChannelOutboundBuffer$Entry(ObjectPool$Handle objectPool$Handle, ChannelOutboundBuffer$1 channelOutboundBuffer$1) {
        this(objectPool$Handle);
    }
}

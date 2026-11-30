package io.netty.channel;

import io.netty.channel.Channel;
import io.netty.util.internal.ObjectUtil;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SingleThreadEventLoop$ChannelsReadOnlyIterator<T extends Channel> implements Iterator<Channel> {
    private static final Iterator<Object> EMPTY = new SingleThreadEventLoop$ChannelsReadOnlyIterator$1();
    private final Iterator<T> channelIterator;

    public SingleThreadEventLoop$ChannelsReadOnlyIterator(Iterable<T> iterable) {
        this.channelIterator = ((Iterable) ObjectUtil.checkNotNull(iterable, "channelIterable")).iterator();
    }

    public static <T> Iterator<T> empty() {
        return (Iterator<T>) EMPTY;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.channelIterator.hasNext();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public Channel next() {
        return this.channelIterator.next();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove");
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Channel next() {
        return next();
    }
}

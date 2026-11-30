package io.netty.channel.nio;

import io.netty.channel.Channel;
import io.netty.util.internal.ObjectUtil;
import java.nio.channels.SelectionKey;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NioEventLoop$7 implements Iterator<Channel> {
    boolean isDone;
    Channel next;
    final Iterator<SelectionKey> selectionKeyIterator;
    final /* synthetic */ NioEventLoop this$0;
    final /* synthetic */ Set val$keys;

    public NioEventLoop$7(NioEventLoop nioEventLoop, Set set) {
        this.this$0 = nioEventLoop;
        this.val$keys = set;
        this.selectionKeyIterator = ((Set) ObjectUtil.checkNotNull(set, "selectionKeys")).iterator();
    }

    private Channel nextOrDone() {
        Iterator<SelectionKey> it = this.selectionKeyIterator;
        while (it.hasNext()) {
            SelectionKey next = it.next();
            if (next.isValid()) {
                Object objAttachment = next.attachment();
                if (objAttachment instanceof AbstractNioChannel) {
                    return (AbstractNioChannel) objAttachment;
                }
            }
        }
        this.isDone = true;
        return null;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.isDone) {
            return false;
        }
        if (this.next != null) {
            return true;
        }
        Channel channelNextOrDone = nextOrDone();
        this.next = channelNextOrDone;
        return channelNextOrDone != null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public Channel next() {
        if (this.isDone) {
            gv.a();
            return null;
        }
        Channel channelNextOrDone = this.next;
        if (channelNextOrDone == null && (channelNextOrDone = nextOrDone()) == null) {
            gv.a();
            return null;
        }
        this.next = nextOrDone();
        return channelNextOrDone;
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

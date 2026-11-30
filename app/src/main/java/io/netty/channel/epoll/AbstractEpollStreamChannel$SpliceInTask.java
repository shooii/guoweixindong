package io.netty.channel.epoll;

import io.netty.channel.ChannelPromise;
import io.netty.channel.RecvByteBufAllocator$Handle;
import io.netty.channel.unix.FileDescriptor;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AbstractEpollStreamChannel$SpliceInTask {
    int len;
    final ChannelPromise promise;
    final /* synthetic */ AbstractEpollStreamChannel this$0;

    public AbstractEpollStreamChannel$SpliceInTask(AbstractEpollStreamChannel abstractEpollStreamChannel, int i, ChannelPromise channelPromise) {
        this.this$0 = abstractEpollStreamChannel;
        this.promise = channelPromise;
        this.len = i;
    }

    public final int spliceIn(FileDescriptor fileDescriptor, RecvByteBufAllocator$Handle recvByteBufAllocator$Handle) throws IOException {
        int iMin = Math.min(recvByteBufAllocator$Handle.guess(), this.len);
        int i = 0;
        while (true) {
            int iSplice = Native.splice(this.this$0.socket.intValue(), -1L, fileDescriptor.intValue(), -1L, iMin);
            recvByteBufAllocator$Handle.lastBytesRead(iSplice);
            if (iSplice == 0) {
                return i;
            }
            i += iSplice;
            iMin -= iSplice;
        }
    }

    public abstract boolean spliceIn(RecvByteBufAllocator$Handle recvByteBufAllocator$Handle);
}

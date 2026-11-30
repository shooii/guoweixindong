package io.netty.channel.epoll;

import io.netty.channel.ChannelPromise;
import io.netty.channel.RecvByteBufAllocator$Handle;
import io.netty.channel.unix.FileDescriptor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractEpollStreamChannel$SpliceFdTask extends AbstractEpollStreamChannel$SpliceInTask {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final FileDescriptor fd;
    private int offset;
    private final ChannelPromise promise;
    final /* synthetic */ AbstractEpollStreamChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractEpollStreamChannel$SpliceFdTask(AbstractEpollStreamChannel abstractEpollStreamChannel, FileDescriptor fileDescriptor, int i, int i2, ChannelPromise channelPromise) {
        super(abstractEpollStreamChannel, i2, channelPromise);
        this.this$0 = abstractEpollStreamChannel;
        this.fd = fileDescriptor;
        this.promise = channelPromise;
        this.offset = i;
    }

    @Override // io.netty.channel.epoll.AbstractEpollStreamChannel$SpliceInTask
    public boolean spliceIn(RecvByteBufAllocator$Handle recvByteBufAllocator$Handle) {
        if (this.len == 0) {
            this.promise.setSuccess();
            return true;
        }
        try {
            FileDescriptor[] fileDescriptorArrPipe = FileDescriptor.pipe();
            FileDescriptor fileDescriptor = fileDescriptorArrPipe[0];
            FileDescriptor fileDescriptor2 = fileDescriptorArrPipe[1];
            try {
                int iSpliceIn = spliceIn(fileDescriptor2, recvByteBufAllocator$Handle);
                if (iSpliceIn > 0) {
                    int i = this.len;
                    if (i != Integer.MAX_VALUE) {
                        this.len = i - iSpliceIn;
                    }
                    do {
                        int iSplice = Native.splice(fileDescriptor.intValue(), -1L, this.fd.intValue(), this.offset, iSpliceIn);
                        this.offset += iSplice;
                        iSpliceIn -= iSplice;
                    } while (iSpliceIn > 0);
                    if (this.len == 0) {
                        this.promise.setSuccess();
                        return true;
                    }
                }
                return false;
            } finally {
                AbstractEpollStreamChannel.access$700(fileDescriptor);
                AbstractEpollStreamChannel.access$700(fileDescriptor2);
            }
        } catch (Throwable th) {
            this.promise.setFailure(th);
            return true;
        }
    }
}

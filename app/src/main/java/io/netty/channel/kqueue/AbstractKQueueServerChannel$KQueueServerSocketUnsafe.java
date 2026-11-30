package io.netty.channel.kqueue;

import io.netty.channel.ChannelPipeline;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractKQueueServerChannel$KQueueServerSocketUnsafe extends AbstractKQueueChannel$AbstractKQueueUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final byte[] acceptedAddress;
    final /* synthetic */ AbstractKQueueServerChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractKQueueServerChannel$KQueueServerSocketUnsafe(AbstractKQueueServerChannel abstractKQueueServerChannel) {
        super(abstractKQueueServerChannel);
        this.this$0 = abstractKQueueServerChannel;
        this.acceptedAddress = new byte[26];
    }

    @Override // io.netty.channel.kqueue.AbstractKQueueChannel$AbstractKQueueUnsafe
    public void readReady(KQueueRecvByteAllocatorHandle kQueueRecvByteAllocatorHandle) {
        KQueueChannelConfig kQueueChannelConfigMo165config = this.this$0.mo165config();
        if (this.this$0.shouldBreakReadReady(kQueueChannelConfigMo165config)) {
            clearReadFilter0();
            return;
        }
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        kQueueRecvByteAllocatorHandle.reset(kQueueChannelConfigMo165config);
        kQueueRecvByteAllocatorHandle.attemptedBytesRead(1);
        readReadyBefore();
        do {
            try {
                int iAccept = this.this$0.socket.accept(this.acceptedAddress);
                if (iAccept == -1) {
                    kQueueRecvByteAllocatorHandle.lastBytesRead(-1);
                    break;
                }
                kQueueRecvByteAllocatorHandle.lastBytesRead(1);
                kQueueRecvByteAllocatorHandle.incMessagesRead(1);
                this.readPending = false;
                AbstractKQueueServerChannel abstractKQueueServerChannel = this.this$0;
                byte[] bArr = this.acceptedAddress;
                channelPipelinePipeline.fireChannelRead(abstractKQueueServerChannel.newChildChannel(iAccept, bArr, 1, bArr[0]));
            } catch (Throwable th) {
                th = th;
            }
        } while (kQueueRecvByteAllocatorHandle.continueReading());
        th = null;
        try {
            kQueueRecvByteAllocatorHandle.readComplete();
            channelPipelinePipeline.fireChannelReadComplete();
            if (th != null) {
                channelPipelinePipeline.fireExceptionCaught(th);
            }
        } finally {
            readReadyFinally(kQueueChannelConfigMo165config);
        }
    }
}

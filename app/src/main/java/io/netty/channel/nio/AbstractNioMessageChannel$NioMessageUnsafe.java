package io.netty.channel.nio;

import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.RecvByteBufAllocator$Handle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractNioMessageChannel$NioMessageUnsafe extends AbstractNioChannel$AbstractNioUnsafe {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final List<Object> readBuf;
    final /* synthetic */ AbstractNioMessageChannel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AbstractNioMessageChannel$NioMessageUnsafe(AbstractNioMessageChannel abstractNioMessageChannel) {
        super(abstractNioMessageChannel);
        this.this$0 = abstractNioMessageChannel;
        this.readBuf = new ArrayList();
    }

    @Override // io.netty.channel.nio.AbstractNioChannel$NioUnsafe
    public void read() {
        Throwable th;
        boolean zCloseOnReadError;
        boolean z;
        ChannelConfig channelConfigConfig = this.this$0.config();
        ChannelPipeline channelPipelinePipeline = this.this$0.pipeline();
        RecvByteBufAllocator$Handle recvByteBufAllocator$HandleRecvBufAllocHandle = this.this$0.unsafe().recvBufAllocHandle();
        recvByteBufAllocator$HandleRecvBufAllocHandle.reset(channelConfigConfig);
        while (true) {
            try {
                int iDoReadMessages = this.this$0.doReadMessages(this.readBuf);
                if (iDoReadMessages != 0) {
                    if (iDoReadMessages < 0) {
                        zCloseOnReadError = true;
                        break;
                    } else {
                        recvByteBufAllocator$HandleRecvBufAllocHandle.incMessagesRead(iDoReadMessages);
                        if (!this.this$0.continueReading(recvByteBufAllocator$HandleRecvBufAllocHandle)) {
                        }
                    }
                }
                zCloseOnReadError = false;
                break;
            } catch (Throwable th2) {
                th = th2;
                zCloseOnReadError = false;
            }
        }
        th = null;
        try {
            int size = this.readBuf.size();
            for (int i = 0; i < size; i++) {
                this.this$0.readPending = false;
                channelPipelinePipeline.fireChannelRead(this.readBuf.get(i));
            }
            this.readBuf.clear();
            recvByteBufAllocator$HandleRecvBufAllocHandle.readComplete();
            channelPipelinePipeline.fireChannelReadComplete();
            if (th != null) {
                zCloseOnReadError = this.this$0.closeOnReadError(th);
                channelPipelinePipeline.fireExceptionCaught(th);
            }
            if (zCloseOnReadError) {
                AbstractNioMessageChannel abstractNioMessageChannel = this.this$0;
                abstractNioMessageChannel.inputShutdown = true;
                if (abstractNioMessageChannel.isOpen()) {
                    close(voidPromise());
                }
            }
            if (z) {
                return;
            }
        } finally {
            if (!this.this$0.readPending && !channelConfigConfig.isAutoRead()) {
                removeReadOp();
            }
        }
    }

    public /* synthetic */ AbstractNioMessageChannel$NioMessageUnsafe(AbstractNioMessageChannel abstractNioMessageChannel, AbstractNioMessageChannel$1 abstractNioMessageChannel$1) {
        this(abstractNioMessageChannel);
    }
}

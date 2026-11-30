package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelOutboundBuffer$MessageProcessor;
import io.netty.channel.socket.DatagramPacket;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class NativeDatagramPacketArray$MyMessageProcessor implements ChannelOutboundBuffer$MessageProcessor {
    private boolean connected;
    private int maxMessagesPerWrite;
    final /* synthetic */ NativeDatagramPacketArray this$0;

    private NativeDatagramPacketArray$MyMessageProcessor(NativeDatagramPacketArray nativeDatagramPacketArray) {
        this.this$0 = nativeDatagramPacketArray;
    }

    public static /* synthetic */ boolean access$202(NativeDatagramPacketArray$MyMessageProcessor nativeDatagramPacketArray$MyMessageProcessor, boolean z) {
        nativeDatagramPacketArray$MyMessageProcessor.connected = z;
        return z;
    }

    public static /* synthetic */ int access$302(NativeDatagramPacketArray$MyMessageProcessor nativeDatagramPacketArray$MyMessageProcessor, int i) {
        nativeDatagramPacketArray$MyMessageProcessor.maxMessagesPerWrite = i;
        return i;
    }

    @Override // io.netty.channel.ChannelOutboundBuffer$MessageProcessor
    public boolean processMessage(Object obj) {
        boolean zAccess$400;
        int iSegmentSize;
        if (obj instanceof DatagramPacket) {
            DatagramPacket datagramPacket = (DatagramPacket) obj;
            ByteBuf byteBufContent = datagramPacket.content();
            zAccess$400 = NativeDatagramPacketArray.access$400(this.this$0, byteBufContent, byteBufContent.readerIndex(), byteBufContent.readableBytes(), (!(datagramPacket instanceof io.netty.channel.unix.SegmentedDatagramPacket) || byteBufContent.readableBytes() <= (iSegmentSize = ((io.netty.channel.unix.SegmentedDatagramPacket) datagramPacket).segmentSize())) ? 0 : iSegmentSize, datagramPacket.recipient());
        } else if ((obj instanceof ByteBuf) && this.connected) {
            ByteBuf byteBuf = (ByteBuf) obj;
            zAccess$400 = NativeDatagramPacketArray.access$400(this.this$0, byteBuf, byteBuf.readerIndex(), byteBuf.readableBytes(), 0, null);
        } else {
            zAccess$400 = false;
        }
        if (zAccess$400) {
            int i = this.maxMessagesPerWrite - 1;
            this.maxMessagesPerWrite = i;
            if (i > 0) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ NativeDatagramPacketArray$MyMessageProcessor(NativeDatagramPacketArray nativeDatagramPacketArray, NativeDatagramPacketArray$1 nativeDatagramPacketArray$1) {
        this(nativeDatagramPacketArray);
    }
}

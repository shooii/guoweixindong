package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.unix.IovArray;
import io.netty.channel.unix.Limits;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class NativeDatagramPacketArray {
    private int count;
    private final NativeDatagramPacketArray$NativeDatagramPacket[] packets = new NativeDatagramPacketArray$NativeDatagramPacket[Limits.UIO_MAX_IOV];
    private final IovArray iovArray = new IovArray();
    private final byte[] ipv4Bytes = new byte[4];
    private final NativeDatagramPacketArray$MyMessageProcessor processor = new NativeDatagramPacketArray$MyMessageProcessor(this, null);

    public NativeDatagramPacketArray() {
        int i = 0;
        while (true) {
            NativeDatagramPacketArray$NativeDatagramPacket[] nativeDatagramPacketArray$NativeDatagramPacketArr = this.packets;
            if (i >= nativeDatagramPacketArray$NativeDatagramPacketArr.length) {
                return;
            }
            nativeDatagramPacketArray$NativeDatagramPacketArr[i] = new NativeDatagramPacketArray$NativeDatagramPacket(this);
            i++;
        }
    }

    public static /* synthetic */ boolean access$400(NativeDatagramPacketArray nativeDatagramPacketArray, ByteBuf byteBuf, int i, int i2, int i3, InetSocketAddress inetSocketAddress) {
        return nativeDatagramPacketArray.add0(byteBuf, i, i2, i3, inetSocketAddress);
    }

    public static /* synthetic */ byte[] access$500(NativeDatagramPacketArray nativeDatagramPacketArray) {
        return nativeDatagramPacketArray.ipv4Bytes;
    }

    public static /* synthetic */ InetSocketAddress access$600(byte[] bArr, int i, int i2, int i3, byte[] bArr2) throws UnknownHostException {
        return newAddress(bArr, i, i2, i3, bArr2);
    }

    private boolean add0(ByteBuf byteBuf, int i, int i2, int i3, InetSocketAddress inetSocketAddress) {
        if (this.count == this.packets.length) {
            return false;
        }
        if (i2 == 0) {
            return true;
        }
        int iCount = this.iovArray.count();
        if (iCount == Limits.IOV_MAX || !this.iovArray.add(byteBuf, i, i2)) {
            return false;
        }
        NativeDatagramPacketArray$NativeDatagramPacket.access$100(this.packets[this.count], this.iovArray.memoryAddress(iCount), this.iovArray.count() - iCount, i3, inetSocketAddress);
        this.count++;
        return true;
    }

    private static InetSocketAddress newAddress(byte[] bArr, int i, int i2, int i3, byte[] bArr2) throws UnknownHostException {
        InetAddress byAddress;
        if (i == bArr2.length) {
            System.arraycopy(bArr, 0, bArr2, 0, i);
            byAddress = InetAddress.getByAddress(bArr2);
        } else {
            byAddress = Inet6Address.getByAddress((String) null, bArr, i3);
        }
        return new InetSocketAddress(byAddress, i2);
    }

    public void add(ChannelOutboundBuffer channelOutboundBuffer, boolean z, int i) throws Exception {
        NativeDatagramPacketArray$MyMessageProcessor.access$202(this.processor, z);
        NativeDatagramPacketArray$MyMessageProcessor.access$302(this.processor, i);
        channelOutboundBuffer.forEachFlushedMessage(this.processor);
    }

    public boolean addWritable(ByteBuf byteBuf, int i, int i2) {
        return add0(byteBuf, i, i2, 0, null);
    }

    public void clear() {
        this.count = 0;
        this.iovArray.clear();
    }

    public int count() {
        return this.count;
    }

    public NativeDatagramPacketArray$NativeDatagramPacket[] packets() {
        return this.packets;
    }

    public void release() {
        this.iovArray.release();
    }
}

package io.netty.channel.epoll;

import io.netty.buffer.ByteBuf;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.unix.NativeInetAddress;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class NativeDatagramPacketArray$NativeDatagramPacket {
    private int count;
    private long memoryAddress;
    private int recipientAddrLen;
    private int recipientPort;
    private int recipientScopeId;
    private int segmentSize;
    private int senderAddrLen;
    private int senderPort;
    private int senderScopeId;
    final /* synthetic */ NativeDatagramPacketArray this$0;
    private final byte[] senderAddr = new byte[16];
    private final byte[] recipientAddr = new byte[16];

    public NativeDatagramPacketArray$NativeDatagramPacket(NativeDatagramPacketArray nativeDatagramPacketArray) {
        this.this$0 = nativeDatagramPacketArray;
    }

    public static /* synthetic */ void access$100(NativeDatagramPacketArray$NativeDatagramPacket nativeDatagramPacketArray$NativeDatagramPacket, long j, int i, int i2, InetSocketAddress inetSocketAddress) {
        nativeDatagramPacketArray$NativeDatagramPacket.init(j, i, i2, inetSocketAddress);
    }

    private void init(long j, int i, int i2, InetSocketAddress inetSocketAddress) {
        this.memoryAddress = j;
        this.count = i;
        this.segmentSize = i2;
        this.senderScopeId = 0;
        this.senderPort = 0;
        this.senderAddrLen = 0;
        if (inetSocketAddress == null) {
            this.recipientScopeId = 0;
            this.recipientPort = 0;
            this.recipientAddrLen = 0;
            return;
        }
        InetAddress address = inetSocketAddress.getAddress();
        if (address instanceof Inet6Address) {
            byte[] address2 = address.getAddress();
            byte[] bArr = this.recipientAddr;
            System.arraycopy(address2, 0, bArr, 0, bArr.length);
            this.recipientScopeId = ((Inet6Address) address).getScopeId();
        } else {
            NativeInetAddress.copyIpv4MappedIpv6Address(address.getAddress(), this.recipientAddr);
            this.recipientScopeId = 0;
        }
        this.recipientAddrLen = this.recipientAddr.length;
        this.recipientPort = inetSocketAddress.getPort();
    }

    public boolean hasSender() {
        return this.senderPort > 0;
    }

    public DatagramPacket newDatagramPacket(ByteBuf byteBuf, InetSocketAddress inetSocketAddress) throws UnknownHostException {
        InetSocketAddress inetSocketAddressAccess$600 = NativeDatagramPacketArray.access$600(this.senderAddr, this.senderAddrLen, this.senderPort, this.senderScopeId, NativeDatagramPacketArray.access$500(this.this$0));
        int i = this.recipientAddrLen;
        if (i != 0) {
            inetSocketAddress = NativeDatagramPacketArray.access$600(this.recipientAddr, i, this.recipientPort, this.recipientScopeId, NativeDatagramPacketArray.access$500(this.this$0));
        }
        int i2 = this.segmentSize;
        return i2 > 0 ? new io.netty.channel.unix.SegmentedDatagramPacket(byteBuf, i2, inetSocketAddress, inetSocketAddressAccess$600) : new DatagramPacket(byteBuf, inetSocketAddress, inetSocketAddressAccess$600);
    }
}

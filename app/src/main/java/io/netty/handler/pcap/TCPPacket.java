package io.netty.handler.pcap;

import io.netty.buffer.ByteBuf;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class TCPPacket {
    private static final short OFFSET = 20480;

    private TCPPacket() {
    }

    public static void writePacket(ByteBuf byteBuf, ByteBuf byteBuf2, int i, int i2, int i3, int i4, TCPPacket$TCPFlag... tCPPacket$TCPFlagArr) {
        byteBuf.writeShort(i3);
        byteBuf.writeShort(i4);
        byteBuf.writeInt(i);
        byteBuf.writeInt(i2);
        byteBuf.writeShort(TCPPacket$TCPFlag.getFlag(tCPPacket$TCPFlagArr) | 20480);
        byteBuf.writeShort(65535);
        byteBuf.writeShort(1);
        byteBuf.writeShort(0);
        if (byteBuf2 != null) {
            byteBuf.writeBytes(byteBuf2);
        }
    }
}

package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import io.netty.util.NetUtil;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocksCmdResponseDecoder extends ReplayingDecoder<SocksCmdResponseDecoder$State> {
    private SocksAddressType addressType;
    private SocksCmdStatus cmdStatus;

    public SocksCmdResponseDecoder() {
        super(SocksCmdResponseDecoder$State.CHECK_PROTOCOL_VERSION);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060  */
    /* JADX WARN: Code duplicated, block: B:20:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0089  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a2  */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i;
        int i2 = SocksCmdResponseDecoder$1.$SwitchMap$io$netty$handler$codec$socks$SocksCmdResponseDecoder$State[state().ordinal()];
        if (i2 == 1) {
            if (byteBuf.readByte() != SocksProtocolVersion.SOCKS5.byteValue()) {
                list.add(SocksCommonUtils.UNKNOWN_SOCKS_RESPONSE);
            } else {
                checkpoint(SocksCmdResponseDecoder$State.READ_CMD_HEADER);
            }
            channelHandlerContext.pipeline().remove(this);
        }
        if (i2 != 2) {
            if (i2 != 3) {
                nv3.a();
                return;
            }
        }
        i = SocksCmdResponseDecoder$1.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType[this.addressType.ordinal()];
        if (i != 1) {
            list.add(new SocksCmdResponse(this.cmdStatus, this.addressType, NetUtil.intToIpAddress(byteBuf.readInt()), byteBuf.readUnsignedShort()));
        } else if (i != 2) {
            list.add(new SocksCmdResponse(this.cmdStatus, this.addressType, SocksCommonUtils.readUsAscii(byteBuf, byteBuf.readByte()), byteBuf.readUnsignedShort()));
        } else if (i != 3) {
            byte[] bArr = new byte[16];
            byteBuf.readBytes(bArr);
            list.add(new SocksCmdResponse(this.cmdStatus, this.addressType, SocksCommonUtils.ipv6toStr(bArr), byteBuf.readUnsignedShort()));
        } else {
            if (i == 4) {
                nv3.a();
                return;
            }
            list.add(SocksCommonUtils.UNKNOWN_SOCKS_RESPONSE);
        }
        channelHandlerContext.pipeline().remove(this);
        this.cmdStatus = SocksCmdStatus.valueOf(byteBuf.readByte());
        byteBuf.skipBytes(1);
        this.addressType = SocksAddressType.valueOf(byteBuf.readByte());
        checkpoint(SocksCmdResponseDecoder$State.READ_CMD_ADDRESS);
        i = SocksCmdResponseDecoder$1.$SwitchMap$io$netty$handler$codec$socks$SocksAddressType[this.addressType.ordinal()];
        if (i != 1) {
            list.add(new SocksCmdResponse(this.cmdStatus, this.addressType, NetUtil.intToIpAddress(byteBuf.readInt()), byteBuf.readUnsignedShort()));
        } else if (i != 2) {
            list.add(new SocksCmdResponse(this.cmdStatus, this.addressType, SocksCommonUtils.readUsAscii(byteBuf, byteBuf.readByte()), byteBuf.readUnsignedShort()));
        } else if (i != 3) {
            byte[] bArr2 = new byte[16];
            byteBuf.readBytes(bArr2);
            list.add(new SocksCmdResponse(this.cmdStatus, this.addressType, SocksCommonUtils.ipv6toStr(bArr2), byteBuf.readUnsignedShort()));
        } else {
            if (i == 4) {
                nv3.a();
                return;
            }
            list.add(SocksCommonUtils.UNKNOWN_SOCKS_RESPONSE);
        }
        channelHandlerContext.pipeline().remove(this);
    }
}

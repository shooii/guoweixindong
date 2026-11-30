package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.EncoderException;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Socks5AddressEncoder$1 implements Socks5AddressEncoder {
    @Override // io.netty.handler.codec.socksx.v5.Socks5AddressEncoder
    public void encodeAddress(Socks5AddressType socks5AddressType, String str, ByteBuf byteBuf) throws Exception {
        byte bByteValue = socks5AddressType.byteValue();
        if (bByteValue == Socks5AddressType.IPv4.byteValue()) {
            if (str != null) {
                byteBuf.writeBytes(NetUtil.createByteArrayFromIpAddressString(str));
                return;
            } else {
                byteBuf.writeInt(0);
                return;
            }
        }
        if (bByteValue == Socks5AddressType.DOMAIN.byteValue()) {
            if (str == null) {
                byteBuf.writeByte(0);
                return;
            } else {
                byteBuf.writeByte(str.length());
                byteBuf.writeCharSequence(str, CharsetUtil.US_ASCII);
                return;
            }
        }
        if (bByteValue != Socks5AddressType.IPv6.byteValue()) {
            throw new EncoderException("unsupported addrType: " + (socks5AddressType.byteValue() & 255));
        }
        if (str != null) {
            byteBuf.writeBytes(NetUtil.createByteArrayFromIpAddressString(str));
        } else {
            byteBuf.writeLong(0L);
            byteBuf.writeLong(0L);
        }
    }
}

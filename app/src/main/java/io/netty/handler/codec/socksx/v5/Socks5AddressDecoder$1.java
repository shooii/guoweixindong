package io.netty.handler.codec.socksx.v5;

import io.netty.buffer.ByteBuf;
import io.netty.handler.codec.DecoderException;
import io.netty.util.CharsetUtil;
import io.netty.util.NetUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Socks5AddressDecoder$1 implements Socks5AddressDecoder {
    private static final int IPv6_LEN = 16;

    @Override // io.netty.handler.codec.socksx.v5.Socks5AddressDecoder
    public String decodeAddress(Socks5AddressType socks5AddressType, ByteBuf byteBuf) throws Exception {
        if (socks5AddressType == Socks5AddressType.IPv4) {
            return NetUtil.intToIpAddress(byteBuf.readInt());
        }
        if (socks5AddressType == Socks5AddressType.DOMAIN) {
            short unsignedByte = byteBuf.readUnsignedByte();
            String string = byteBuf.toString(byteBuf.readerIndex(), unsignedByte, CharsetUtil.US_ASCII);
            byteBuf.skipBytes(unsignedByte);
            return string;
        }
        if (socks5AddressType != Socks5AddressType.IPv6) {
            throw new DecoderException("unsupported address type: " + (socks5AddressType.byteValue() & 255));
        }
        if (byteBuf.hasArray()) {
            int i = byteBuf.readerIndex();
            byteBuf.readerIndex(i + 16);
            return NetUtil.bytesToIpAddress(byteBuf.array(), byteBuf.arrayOffset() + i, 16);
        }
        byte[] bArr = new byte[16];
        byteBuf.readBytes(bArr);
        return NetUtil.bytesToIpAddress(bArr);
    }
}

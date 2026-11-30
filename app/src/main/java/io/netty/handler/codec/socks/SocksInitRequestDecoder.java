package io.netty.handler.codec.socks;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ReplayingDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocksInitRequestDecoder extends ReplayingDecoder<SocksInitRequestDecoder$State> {
    public SocksInitRequestDecoder() {
        super(SocksInitRequestDecoder$State.CHECK_PROTOCOL_VERSION);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        List arrayList;
        int i = SocksInitRequestDecoder$1.$SwitchMap$io$netty$handler$codec$socks$SocksInitRequestDecoder$State[state().ordinal()];
        if (i == 1) {
            if (byteBuf.readByte() != SocksProtocolVersion.SOCKS5.byteValue()) {
                list.add(SocksCommonUtils.UNKNOWN_SOCKS_REQUEST);
            } else {
                checkpoint(SocksInitRequestDecoder$State.READ_AUTH_SCHEMES);
            }
            channelHandlerContext.pipeline().remove(this);
        }
        if (i != 2) {
            nv3.a();
            return;
        }
        byte b = byteBuf.readByte();
        if (b > 0) {
            arrayList = new ArrayList(b);
            for (int i2 = 0; i2 < b; i2++) {
                arrayList.add(SocksAuthScheme.valueOf(byteBuf.readByte()));
            }
        } else {
            arrayList = Collections.EMPTY_LIST;
        }
        list.add(new SocksInitRequest(arrayList));
        channelHandlerContext.pipeline().remove(this);
    }
}

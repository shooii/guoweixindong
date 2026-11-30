package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ByteToMessageCodec$1 extends ByteToMessageDecoder {
    final /* synthetic */ ByteToMessageCodec this$0;

    public ByteToMessageCodec$1(ByteToMessageCodec byteToMessageCodec) {
        this.this$0 = byteToMessageCodec;
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        this.this$0.decode(channelHandlerContext, byteBuf, list);
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decodeLast(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        this.this$0.decodeLast(channelHandlerContext, byteBuf, list);
    }
}

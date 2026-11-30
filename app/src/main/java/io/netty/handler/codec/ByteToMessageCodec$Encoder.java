package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: Add missing generic type declarations: [I] */
/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ByteToMessageCodec$Encoder<I> extends MessageToByteEncoder<I> {
    final /* synthetic */ ByteToMessageCodec this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteToMessageCodec$Encoder(ByteToMessageCodec byteToMessageCodec, boolean z) {
        super(z);
        this.this$0 = byteToMessageCodec;
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public boolean acceptOutboundMessage(Object obj) throws Exception {
        return this.this$0.acceptOutboundMessage(obj);
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public void encode(ChannelHandlerContext channelHandlerContext, I i, ByteBuf byteBuf) throws Exception {
        this.this$0.encode(channelHandlerContext, i, byteBuf);
    }
}

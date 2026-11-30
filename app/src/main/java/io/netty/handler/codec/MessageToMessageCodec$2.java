package io.netty.handler.codec;

import io.netty.channel.ChannelHandlerContext;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageToMessageCodec$2 extends MessageToMessageDecoder<Object> {
    final /* synthetic */ MessageToMessageCodec this$0;

    public MessageToMessageCodec$2(MessageToMessageCodec messageToMessageCodec) {
        this.this$0 = messageToMessageCodec;
    }

    @Override // io.netty.handler.codec.MessageToMessageDecoder
    public boolean acceptInboundMessage(Object obj) throws Exception {
        return this.this$0.acceptInboundMessage(obj);
    }

    @Override // io.netty.handler.codec.MessageToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, Object obj, List<Object> list) throws Exception {
        this.this$0.decode(channelHandlerContext, obj, list);
    }
}

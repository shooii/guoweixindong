package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.PrematureChannelClosureException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpClientCodec$Decoder extends HttpResponseDecoder {
    final /* synthetic */ HttpClientCodec this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClientCodec$Decoder(HttpClientCodec httpClientCodec, int i, int i2, int i3, boolean z, int i4, boolean z2, boolean z3) {
        super(i, i2, i3, z, i4, z2, z3);
        this.this$0 = httpClientCodec;
    }

    private void decrement(Object obj) {
        if (obj != null && (obj instanceof LastHttpContent)) {
            HttpClientCodec.access$400(this.this$0).decrementAndGet();
        }
    }

    @Override // io.netty.handler.codec.ByteToMessageDecoder, io.netty.channel.ChannelInboundHandlerAdapter
    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        super.channelInactive(channelHandlerContext);
        if (HttpClientCodec.access$200(this.this$0)) {
            long j = HttpClientCodec.access$400(this.this$0).get();
            if (j > 0) {
                channelHandlerContext.fireExceptionCaught(new PrematureChannelClosureException("channel gone inactive with " + j + " missing response(s)"));
            }
        }
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder, io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        if (HttpClientCodec.access$300(this.this$0)) {
            int iActualReadableBytes = actualReadableBytes();
            if (iActualReadableBytes == 0) {
                return;
            }
            list.add(byteBuf.readBytes(iActualReadableBytes));
            return;
        }
        super.decode(channelHandlerContext, byteBuf, list);
        if (HttpClientCodec.access$200(this.this$0)) {
            int size = list.size();
            for (int size2 = list.size(); size2 < size; size2++) {
                decrement(list.get(size2));
            }
        }
    }

    @Override // io.netty.handler.codec.http.HttpObjectDecoder
    public boolean isContentAlwaysEmpty(HttpMessage httpMessage) {
        HttpMethod httpMethod = (HttpMethod) HttpClientCodec.access$100(this.this$0).poll();
        HttpResponseStatus httpResponseStatusStatus = ((HttpResponse) httpMessage).status();
        HttpStatusClass httpStatusClassCodeClass = httpResponseStatusStatus.codeClass();
        int iCode = httpResponseStatusStatus.code();
        if (httpStatusClassCodeClass == HttpStatusClass.INFORMATIONAL) {
            return super.isContentAlwaysEmpty(httpMessage);
        }
        if (httpMethod != null) {
            char cCharAt = httpMethod.name().charAt(0);
            if (cCharAt != 'C') {
                if (cCharAt == 'H' && HttpMethod.HEAD.equals(httpMethod)) {
                    return true;
                }
            } else if (iCode == 200 && HttpMethod.CONNECT.equals(httpMethod)) {
                if (!HttpClientCodec.access$500(this.this$0)) {
                    HttpClientCodec.access$302(this.this$0, true);
                    HttpClientCodec.access$100(this.this$0).clear();
                }
                return true;
            }
        }
        return super.isContentAlwaysEmpty(httpMessage);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpClientCodec$Decoder(HttpClientCodec httpClientCodec, int i, int i2, int i3, boolean z) {
        super(i, i2, i3, z);
        this.this$0 = httpClientCodec;
    }
}

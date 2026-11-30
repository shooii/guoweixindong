package io.netty.handler.codec.http.websocketx.extensions;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Future;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketServerExtensionHandler$1 implements ChannelFutureListener {
    final /* synthetic */ WebSocketServerExtensionHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ List val$validExtensionsList;

    public WebSocketServerExtensionHandler$1(WebSocketServerExtensionHandler webSocketServerExtensionHandler, List list, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = webSocketServerExtensionHandler;
        this.val$validExtensionsList = list;
        this.val$ctx = channelHandlerContext;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        if (channelFuture.isSuccess()) {
            for (WebSocketServerExtension webSocketServerExtension : this.val$validExtensionsList) {
                WebSocketExtensionDecoder webSocketExtensionDecoderNewExtensionDecoder = webSocketServerExtension.newExtensionDecoder();
                WebSocketExtensionEncoder webSocketExtensionEncoderNewExtensionEncoder = webSocketServerExtension.newExtensionEncoder();
                String strName = this.val$ctx.name();
                this.val$ctx.pipeline().addAfter(strName, webSocketExtensionDecoderNewExtensionDecoder.getClass().getName(), webSocketExtensionDecoderNewExtensionDecoder).addAfter(strName, webSocketExtensionEncoderNewExtensionEncoder.getClass().getName(), webSocketExtensionEncoderNewExtensionEncoder);
            }
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}

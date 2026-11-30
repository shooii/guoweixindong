package io.netty.handler.codec.http.websocketx;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.MessageAggregator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketFrameAggregator extends MessageAggregator<WebSocketFrame, WebSocketFrame, ContinuationWebSocketFrame, WebSocketFrame> {
    public WebSocketFrameAggregator(int i) {
        super(i);
    }

    /* JADX INFO: renamed from: beginAggregation, reason: avoid collision after fix types in other method */
    public WebSocketFrame beginAggregation2(WebSocketFrame webSocketFrame, ByteBuf byteBuf) throws Exception {
        if (webSocketFrame instanceof TextWebSocketFrame) {
            return new TextWebSocketFrame(true, webSocketFrame.rsv(), byteBuf);
        }
        if (webSocketFrame instanceof BinaryWebSocketFrame) {
            return new BinaryWebSocketFrame(true, webSocketFrame.rsv(), byteBuf);
        }
        nv3.a();
        return null;
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public boolean closeAfterContinueResponse(Object obj) throws Exception {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public boolean ignoreContentAfterContinueResponse(Object obj) throws Exception {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: isAggregated, reason: avoid collision after fix types in other method */
    public boolean isAggregated2(WebSocketFrame webSocketFrame) throws Exception {
        if (webSocketFrame.isFinalFragment()) {
            return !isContentMessage2(webSocketFrame);
        }
        return (isStartMessage2(webSocketFrame) || isContentMessage2(webSocketFrame)) ? false : true;
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isContentLengthInvalid(WebSocketFrame webSocketFrame, int i) throws Exception {
        return isContentLengthInvalid2(webSocketFrame, i);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isContentMessage(WebSocketFrame webSocketFrame) throws Exception {
        return isContentMessage2(webSocketFrame);
    }

    public boolean isLastContentMessage(ContinuationWebSocketFrame continuationWebSocketFrame) throws Exception {
        return isContentMessage2((WebSocketFrame) continuationWebSocketFrame) && continuationWebSocketFrame.isFinalFragment();
    }

    /* JADX INFO: renamed from: isStartMessage, reason: avoid collision after fix types in other method */
    public boolean isStartMessage2(WebSocketFrame webSocketFrame) throws Exception {
        return (webSocketFrame instanceof TextWebSocketFrame) || (webSocketFrame instanceof BinaryWebSocketFrame);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ Object newContinueResponse(WebSocketFrame webSocketFrame, int i, ChannelPipeline channelPipeline) throws Exception {
        return newContinueResponse2(webSocketFrame, i, channelPipeline);
    }

    /* JADX INFO: renamed from: isContentLengthInvalid, reason: avoid collision after fix types in other method */
    public boolean isContentLengthInvalid2(WebSocketFrame webSocketFrame, int i) {
        return false;
    }

    /* JADX INFO: renamed from: isContentMessage, reason: avoid collision after fix types in other method */
    public boolean isContentMessage2(WebSocketFrame webSocketFrame) throws Exception {
        return webSocketFrame instanceof ContinuationWebSocketFrame;
    }

    /* JADX INFO: renamed from: newContinueResponse, reason: avoid collision after fix types in other method */
    public Object newContinueResponse2(WebSocketFrame webSocketFrame, int i, ChannelPipeline channelPipeline) {
        return null;
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isStartMessage(WebSocketFrame webSocketFrame) throws Exception {
        return isStartMessage2(webSocketFrame);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isLastContentMessage(ByteBufHolder byteBufHolder) throws Exception {
        return isLastContentMessage((ContinuationWebSocketFrame) byteBufHolder);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isAggregated(WebSocketFrame webSocketFrame) throws Exception {
        return isAggregated2(webSocketFrame);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ ByteBufHolder beginAggregation(WebSocketFrame webSocketFrame, ByteBuf byteBuf) throws Exception {
        return beginAggregation2(webSocketFrame, byteBuf);
    }
}

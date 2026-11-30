package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.MessageAggregator;
import io.netty.util.AsciiString;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpObjectAggregator extends MessageAggregator<HttpObject, HttpMessage, HttpContent, FullHttpMessage> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final FullHttpResponse CONTINUE;
    private static final FullHttpResponse EXPECTATION_FAILED;
    private static final FullHttpResponse TOO_LARGE;
    private static final FullHttpResponse TOO_LARGE_CLOSE;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) HttpObjectAggregator.class);
    private final boolean closeOnExpectationFailed;

    static {
        HttpVersion httpVersion = HttpVersion.HTTP_1_1;
        HttpResponseStatus httpResponseStatus = HttpResponseStatus.CONTINUE;
        ByteBuf byteBuf = Unpooled.EMPTY_BUFFER;
        CONTINUE = new DefaultFullHttpResponse(httpVersion, httpResponseStatus, byteBuf);
        DefaultFullHttpResponse defaultFullHttpResponse = new DefaultFullHttpResponse(httpVersion, HttpResponseStatus.EXPECTATION_FAILED, byteBuf);
        EXPECTATION_FAILED = defaultFullHttpResponse;
        HttpResponseStatus httpResponseStatus2 = HttpResponseStatus.REQUEST_ENTITY_TOO_LARGE;
        DefaultFullHttpResponse defaultFullHttpResponse2 = new DefaultFullHttpResponse(httpVersion, httpResponseStatus2, byteBuf);
        TOO_LARGE_CLOSE = defaultFullHttpResponse2;
        DefaultFullHttpResponse defaultFullHttpResponse3 = new DefaultFullHttpResponse(httpVersion, httpResponseStatus2, byteBuf);
        TOO_LARGE = defaultFullHttpResponse3;
        HttpHeaders httpHeadersHeaders = defaultFullHttpResponse.headers();
        AsciiString asciiString = HttpHeaderNames.CONTENT_LENGTH;
        httpHeadersHeaders.set((CharSequence) asciiString, (Object) 0);
        defaultFullHttpResponse3.headers().set((CharSequence) asciiString, (Object) 0);
        defaultFullHttpResponse2.headers().set((CharSequence) asciiString, (Object) 0);
        defaultFullHttpResponse2.headers().set(HttpHeaderNames.CONNECTION, HttpHeaderValues.CLOSE);
    }

    public HttpObjectAggregator(int i, boolean z) {
        super(i);
        this.closeOnExpectationFailed = z;
    }

    public static /* synthetic */ InternalLogger access$000() {
        return logger;
    }

    private static Object continueResponse(HttpMessage httpMessage, int i, ChannelPipeline channelPipeline) {
        if (HttpUtil.isUnsupportedExpectation(httpMessage)) {
            channelPipeline.fireUserEventTriggered(HttpExpectationFailedEvent.INSTANCE);
            return EXPECTATION_FAILED.mo61retainedDuplicate();
        }
        if (!HttpUtil.is100ContinueExpected(httpMessage)) {
            return null;
        }
        if (HttpUtil.getContentLength(httpMessage, -1L) <= i) {
            return CONTINUE.mo61retainedDuplicate();
        }
        channelPipeline.fireUserEventTriggered(HttpExpectationFailedEvent.INSTANCE);
        return TOO_LARGE.mo61retainedDuplicate();
    }

    public void aggregate(FullHttpMessage fullHttpMessage, HttpContent httpContent) throws Exception {
        if (httpContent instanceof LastHttpContent) {
            ((HttpObjectAggregator$AggregatedFullHttpMessage) fullHttpMessage).setTrailingHeaders(((LastHttpContent) httpContent).trailingHeaders());
        }
    }

    /* JADX INFO: renamed from: beginAggregation, reason: avoid collision after fix types in other method */
    public FullHttpMessage beginAggregation2(HttpMessage httpMessage, ByteBuf byteBuf) throws Exception {
        HttpUtil.setTransferEncodingChunked(httpMessage, false);
        if (httpMessage instanceof HttpRequest) {
            return new HttpObjectAggregator$AggregatedFullHttpRequest((HttpRequest) httpMessage, byteBuf, null);
        }
        if (httpMessage instanceof HttpResponse) {
            return new HttpObjectAggregator$AggregatedFullHttpResponse((HttpResponse) httpMessage, byteBuf, null);
        }
        nv3.a();
        return null;
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public boolean closeAfterContinueResponse(Object obj) {
        return this.closeOnExpectationFailed && ignoreContentAfterContinueResponse(obj);
    }

    public void finishAggregation(FullHttpMessage fullHttpMessage) throws Exception {
        if (HttpUtil.isContentLengthSet(fullHttpMessage)) {
            return;
        }
        fullHttpMessage.headers().set(HttpHeaderNames.CONTENT_LENGTH, String.valueOf(fullHttpMessage.content().readableBytes()));
    }

    /* JADX INFO: renamed from: handleOversizedMessage, reason: avoid collision after fix types in other method */
    public void handleOversizedMessage2(ChannelHandlerContext channelHandlerContext, HttpMessage httpMessage) throws Exception {
        if (httpMessage instanceof HttpRequest) {
            if ((httpMessage instanceof FullHttpMessage) || !(HttpUtil.is100ContinueExpected(httpMessage) || HttpUtil.isKeepAlive(httpMessage))) {
                channelHandlerContext.writeAndFlush(TOO_LARGE_CLOSE.mo61retainedDuplicate()).addListener(new HttpObjectAggregator$1(this, channelHandlerContext));
                return;
            } else {
                channelHandlerContext.writeAndFlush(TOO_LARGE.mo61retainedDuplicate()).addListener(new HttpObjectAggregator$2(this, channelHandlerContext));
                return;
            }
        }
        if (!(httpMessage instanceof HttpResponse)) {
            mq5.a();
            return;
        }
        channelHandlerContext.close();
        throw new TooLongHttpContentException("Response entity too large: " + httpMessage);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public boolean ignoreContentAfterContinueResponse(Object obj) {
        if (obj instanceof HttpResponse) {
            return ((HttpResponse) obj).status().codeClass().equals(HttpStatusClass.CLIENT_ERROR);
        }
        return false;
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isAggregated(HttpObject httpObject) throws Exception {
        return isAggregated2(httpObject);
    }

    /* JADX INFO: renamed from: isContentLengthInvalid, reason: avoid collision after fix types in other method */
    public boolean isContentLengthInvalid2(HttpMessage httpMessage, int i) {
        try {
            return HttpUtil.getContentLength(httpMessage, -1L) > ((long) i);
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isContentMessage(HttpObject httpObject) throws Exception {
        return isContentMessage2(httpObject);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isLastContentMessage(ByteBufHolder byteBufHolder) throws Exception {
        return isLastContentMessage((HttpContent) byteBufHolder);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isStartMessage(HttpObject httpObject) throws Exception {
        return isStartMessage2(httpObject);
    }

    /* JADX INFO: renamed from: newContinueResponse, reason: avoid collision after fix types in other method */
    public Object newContinueResponse2(HttpMessage httpMessage, int i, ChannelPipeline channelPipeline) {
        Object objContinueResponse = continueResponse(httpMessage, i, channelPipeline);
        if (objContinueResponse != null) {
            httpMessage.headers().remove(HttpHeaderNames.EXPECT);
        }
        return objContinueResponse;
    }

    public HttpObjectAggregator(int i) {
        this(i, false);
    }

    /* JADX INFO: renamed from: isAggregated, reason: avoid collision after fix types in other method */
    public boolean isAggregated2(HttpObject httpObject) throws Exception {
        return httpObject instanceof FullHttpMessage;
    }

    /* JADX INFO: renamed from: isContentMessage, reason: avoid collision after fix types in other method */
    public boolean isContentMessage2(HttpObject httpObject) throws Exception {
        return httpObject instanceof HttpContent;
    }

    public boolean isLastContentMessage(HttpContent httpContent) throws Exception {
        return httpContent instanceof LastHttpContent;
    }

    /* JADX INFO: renamed from: isStartMessage, reason: avoid collision after fix types in other method */
    public boolean isStartMessage2(HttpObject httpObject) throws Exception {
        return httpObject instanceof HttpMessage;
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ boolean isContentLengthInvalid(HttpMessage httpMessage, int i) throws Exception {
        return isContentLengthInvalid2(httpMessage, i);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ void aggregate(ByteBufHolder byteBufHolder, ByteBufHolder byteBufHolder2) throws Exception {
        aggregate((FullHttpMessage) byteBufHolder, (HttpContent) byteBufHolder2);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ Object newContinueResponse(HttpMessage httpMessage, int i, ChannelPipeline channelPipeline) throws Exception {
        return newContinueResponse2(httpMessage, i, channelPipeline);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ void finishAggregation(ByteBufHolder byteBufHolder) throws Exception {
        finishAggregation((FullHttpMessage) byteBufHolder);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ ByteBufHolder beginAggregation(HttpMessage httpMessage, ByteBuf byteBuf) throws Exception {
        return beginAggregation2(httpMessage, byteBuf);
    }

    @Override // io.netty.handler.codec.MessageAggregator
    public /* bridge */ /* synthetic */ void handleOversizedMessage(ChannelHandlerContext channelHandlerContext, HttpMessage httpMessage) throws Exception {
        handleOversizedMessage2(channelHandlerContext, httpMessage);
    }
}

package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DelegatingDecompressorFrameListener$ConsumedBytesConverter implements Http2LocalFlowController {
    private final Http2LocalFlowController flowController;
    final /* synthetic */ DelegatingDecompressorFrameListener this$0;

    public DelegatingDecompressorFrameListener$ConsumedBytesConverter(DelegatingDecompressorFrameListener delegatingDecompressorFrameListener, Http2LocalFlowController http2LocalFlowController) {
        this.this$0 = delegatingDecompressorFrameListener;
        this.flowController = (Http2LocalFlowController) ObjectUtil.checkNotNull(http2LocalFlowController, "flowController");
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public void channelHandlerContext(ChannelHandlerContext channelHandlerContext) throws Http2Exception {
        this.flowController.channelHandlerContext(channelHandlerContext);
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public boolean consumeBytes(Http2Stream http2Stream, int i) throws Http2Exception {
        DelegatingDecompressorFrameListener$Http2Decompressor delegatingDecompressorFrameListener$Http2DecompressorDecompressor = this.this$0.decompressor(http2Stream);
        if (delegatingDecompressorFrameListener$Http2DecompressorDecompressor != null) {
            i = delegatingDecompressorFrameListener$Http2DecompressorDecompressor.consumeBytes(http2Stream.id(), i);
        }
        try {
            return this.flowController.consumeBytes(http2Stream, i);
        } catch (Http2Exception e) {
            throw e;
        } catch (Throwable th) {
            throw Http2Exception.streamError(http2Stream.id(), Http2Error.INTERNAL_ERROR, th, "Error while returning bytes to flow control window", new Object[0]);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public Http2LocalFlowController frameWriter(Http2FrameWriter http2FrameWriter) {
        return this.flowController.frameWriter(http2FrameWriter);
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public void incrementWindowSize(Http2Stream http2Stream, int i) throws Http2Exception {
        this.flowController.incrementWindowSize(http2Stream, i);
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public int initialWindowSize() {
        return this.flowController.initialWindowSize();
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public void receiveFlowControlledFrame(Http2Stream http2Stream, ByteBuf byteBuf, int i, boolean z) throws Http2Exception {
        this.flowController.receiveFlowControlledFrame(http2Stream, byteBuf, i, z);
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public int unconsumedBytes(Http2Stream http2Stream) {
        return this.flowController.unconsumedBytes(http2Stream);
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public int windowSize(Http2Stream http2Stream) {
        return this.flowController.windowSize(http2Stream);
    }

    @Override // io.netty.handler.codec.http2.Http2FlowController
    public void initialWindowSize(int i) throws Http2Exception {
        this.flowController.initialWindowSize(i);
    }

    @Override // io.netty.handler.codec.http2.Http2LocalFlowController
    public int initialWindowSize(Http2Stream http2Stream) {
        return this.flowController.initialWindowSize(http2Stream);
    }
}

package io.netty.handler.codec.compression;

import com.aayushatharva.brotli4j.encoder.Encoder;
import com.aayushatharva.brotli4j.encoder.Encoder$Parameters;
import defpackage.d43;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler$Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.AttributeKey;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
@ChannelHandler$Sharable
public final class BrotliEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final AttributeKey<BrotliEncoder$Writer> ATTR = AttributeKey.valueOf("BrotliEncoderWriter");
    private static final Method FLUSH_METHOD;
    private final boolean isSharable;
    private final Encoder$Parameters parameters;
    private BrotliEncoder$Writer writer;

    static {
        try {
            Method declaredMethod = Encoder.class.getDeclaredMethod("flush", null);
            declaredMethod.setAccessible(true);
            FLUSH_METHOD = declaredMethod;
        } catch (NoSuchMethodException e) {
            d43.a(e);
        }
    }

    public BrotliEncoder(Encoder$Parameters encoder$Parameters, boolean z) {
        this.parameters = (Encoder$Parameters) ObjectUtil.checkNotNull(encoder$Parameters, "Parameters");
        this.isSharable = z;
    }

    public static /* synthetic */ Method access$300() {
        return FLUSH_METHOD;
    }

    private ChannelFuture finishEncode(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws IOException {
        BrotliEncoder$Writer brotliEncoder$Writer = this.isSharable ? (BrotliEncoder$Writer) channelHandlerContext.channel().attr(ATTR).getAndSet(null) : this.writer;
        if (brotliEncoder$Writer != null) {
            brotliEncoder$Writer.close();
            this.writer = null;
        }
        return channelPromise;
    }

    /* JADX INFO: renamed from: allocateBuffer, reason: avoid collision after fix types in other method */
    public ByteBuf allocateBuffer2(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, boolean z) throws Exception {
        if (!byteBuf.isReadable()) {
            return Unpooled.EMPTY_BUFFER;
        }
        BrotliEncoder$Writer brotliEncoder$Writer = this.isSharable ? (BrotliEncoder$Writer) channelHandlerContext.channel().attr(ATTR).get() : this.writer;
        if (brotliEncoder$Writer == null) {
            return Unpooled.EMPTY_BUFFER;
        }
        BrotliEncoder$Writer.access$100(brotliEncoder$Writer, byteBuf, z);
        return BrotliEncoder$Writer.access$200(brotliEncoder$Writer);
    }

    @Override // io.netty.channel.ChannelOutboundHandlerAdapter
    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        EncoderUtil.closeAfterFinishEncode(channelHandlerContext, finishEncode(channelHandlerContext, channelHandlerContext.newPromise()), channelPromise);
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        encode2(channelHandlerContext, byteBuf, byteBuf2);
    }

    public void finish(ChannelHandlerContext channelHandlerContext) throws IOException {
        finishEncode(channelHandlerContext, channelHandlerContext.newPromise());
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        BrotliEncoder$Writer brotliEncoder$Writer = new BrotliEncoder$Writer(this.parameters, channelHandlerContext, null);
        if (this.isSharable) {
            channelHandlerContext.channel().attr(ATTR).set(brotliEncoder$Writer);
        } else {
            this.writer = brotliEncoder$Writer;
        }
        super.handlerAdded(channelHandlerContext);
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        finish(channelHandlerContext);
        super.handlerRemoved(channelHandlerContext);
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public boolean isSharable() {
        return this.isSharable;
    }

    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    public void encode2(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
    }

    public BrotliEncoder(BrotliOptions brotliOptions) {
        this(brotliOptions.parameters());
    }

    public BrotliEncoder(Encoder$Parameters encoder$Parameters) {
        this(encoder$Parameters, true);
    }

    public BrotliEncoder() {
        this(BrotliOptions.DEFAULT);
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public /* bridge */ /* synthetic */ ByteBuf allocateBuffer(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, boolean z) throws Exception {
        return allocateBuffer2(channelHandlerContext, byteBuf, z);
    }
}

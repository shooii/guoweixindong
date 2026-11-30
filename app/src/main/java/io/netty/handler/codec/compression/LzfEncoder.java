package io.netty.handler.codec.compression;

import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkEncoder;
import com.ning.compress.lzf.LZFChunk;
import com.ning.compress.lzf.LZFEncoder;
import com.ning.compress.lzf.util.ChunkEncoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LzfEncoder extends MessageToByteEncoder<ByteBuf> {
    private static final int MIN_BLOCK_TO_COMPRESS = 16;
    private final int compressThreshold;
    private final ChunkEncoder encoder;
    private final BufferRecycler recycler;

    public LzfEncoder(boolean z, int i, int i2) {
        super(false);
        if (i < 16 || i > 65535) {
            ym5.a("totalLength: ", i, " (expected: 16-65535)");
            throw null;
        }
        if (i2 < 16) {
            ym5.a("compressThreshold:", i2, " expected >=16");
            throw null;
        }
        this.compressThreshold = i2;
        this.encoder = z ? ChunkEncoderFactory.safeNonAllocatingInstance(i) : ChunkEncoderFactory.optimalNonAllocatingInstance(i);
        this.recycler = BufferRecycler.instance();
    }

    private int encodeCompress(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        return LZFEncoder.appendEncoded(this.encoder, bArr, i, i2, bArr2, i3) - i3;
    }

    private static int encodeNonCompress(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        return lzfEncodeNonCompress(bArr, i, i2, bArr2, i3) - i3;
    }

    private static int lzfEncodeNonCompress(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int iMin = Math.min(65535, i2);
        int iAppendNonCompressed = LZFChunk.appendNonCompressed(bArr, i, iMin, bArr2, i3);
        int i4 = i2 - iMin;
        if (i4 < 1) {
            return iAppendNonCompressed;
        }
        int i5 = i + iMin;
        do {
            int iMin2 = Math.min(i4, 65535);
            iAppendNonCompressed = LZFChunk.appendNonCompressed(bArr, i5, iMin2, bArr2, iAppendNonCompressed);
            i5 += iMin2;
            i4 -= iMin2;
        } while (i4 > 0);
        return iAppendNonCompressed;
    }

    /* JADX INFO: renamed from: encode, reason: avoid collision after fix types in other method */
    public void encode2(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        byte[] bArrAllocInputBuffer;
        int iArrayOffset;
        byte[] bArrArray;
        int iArrayOffset2;
        LzfEncoder lzfEncoder;
        int iEncodeNonCompress;
        int i = byteBuf.readableBytes();
        int i2 = byteBuf.readerIndex();
        if (byteBuf.hasArray()) {
            bArrAllocInputBuffer = byteBuf.array();
            iArrayOffset = byteBuf.arrayOffset() + i2;
        } else {
            bArrAllocInputBuffer = this.recycler.allocInputBuffer(i);
            byteBuf.getBytes(i2, bArrAllocInputBuffer, 0, i);
            iArrayOffset = 0;
        }
        byte[] bArr = bArrAllocInputBuffer;
        int iEstimateMaxWorkspaceSize = LZFEncoder.estimateMaxWorkspaceSize(i) + 1;
        byteBuf2.ensureWritable(iEstimateMaxWorkspaceSize);
        if (byteBuf2.hasArray()) {
            bArrArray = byteBuf2.array();
            iArrayOffset2 = byteBuf2.arrayOffset() + byteBuf2.writerIndex();
        } else {
            bArrArray = new byte[iEstimateMaxWorkspaceSize];
            iArrayOffset2 = 0;
        }
        byte[] bArr2 = bArrArray;
        if (i >= this.compressThreshold) {
            lzfEncoder = this;
            iEncodeNonCompress = lzfEncoder.encodeCompress(bArr, iArrayOffset, i, bArr2, iArrayOffset2);
        } else {
            lzfEncoder = this;
            iEncodeNonCompress = encodeNonCompress(bArr, iArrayOffset, i, bArr2, iArrayOffset2);
        }
        if (byteBuf2.hasArray()) {
            byteBuf2.writerIndex(byteBuf2.writerIndex() + iEncodeNonCompress);
        } else {
            byteBuf2.writeBytes(bArr2, 0, iEncodeNonCompress);
        }
        byteBuf.skipBytes(i);
        if (byteBuf.hasArray()) {
            return;
        }
        lzfEncoder.recycler.releaseInputBuffer(bArr);
    }

    @Override // io.netty.channel.ChannelHandlerAdapter
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.encoder.close();
        super.handlerRemoved(channelHandlerContext);
    }

    public LzfEncoder(boolean z) {
        this(z, 65535);
    }

    public LzfEncoder(boolean z, int i) {
        this(z, i, 16);
    }

    public LzfEncoder(int i) {
        this(false, i);
    }

    public LzfEncoder() {
        this(false);
    }

    @Override // io.netty.handler.codec.MessageToByteEncoder
    public /* bridge */ /* synthetic */ void encode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, ByteBuf byteBuf2) throws Exception {
        encode2(channelHandlerContext, byteBuf, byteBuf2);
    }
}

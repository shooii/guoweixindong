package io.netty.handler.codec.compression;

import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkDecoder;
import com.ning.compress.lzf.util.ChunkDecoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class LzfDecoder extends ByteToMessageDecoder {
    private static final short MAGIC_NUMBER = 23126;
    private int chunkLength;
    private LzfDecoder$State currentState;
    private ChunkDecoder decoder;
    private boolean isCompressed;
    private int originalLength;
    private BufferRecycler recycler;

    public LzfDecoder(boolean z) {
        this.currentState = LzfDecoder$State.INIT_BLOCK;
        this.decoder = z ? ChunkDecoderFactory.safeInstance() : ChunkDecoderFactory.optimalInstance();
        this.recycler = BufferRecycler.instance();
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0098 A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:10:0x001e, B:14:0x002a, B:15:0x002f, B:38:0x008f, B:41:0x0098, B:43:0x009e, B:45:0x00a8, B:48:0x00bf, B:50:0x00cd, B:61:0x0102, B:63:0x0108, B:68:0x011b, B:64:0x010e, B:65:0x0111, B:52:0x00dd, B:47:0x00b4, B:67:0x0114, B:32:0x007c, B:35:0x0083, B:37:0x008b, B:70:0x0120, B:71:0x0135, B:16:0x0030, B:19:0x0038, B:21:0x0040, B:24:0x0048, B:28:0x0071, B:72:0x0136, B:73:0x0149, B:25:0x004f, B:26:0x006a, B:27:0x006b, B:74:0x014a, B:75:0x0151, B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:80:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x009e A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:10:0x001e, B:14:0x002a, B:15:0x002f, B:38:0x008f, B:41:0x0098, B:43:0x009e, B:45:0x00a8, B:48:0x00bf, B:50:0x00cd, B:61:0x0102, B:63:0x0108, B:68:0x011b, B:64:0x010e, B:65:0x0111, B:52:0x00dd, B:47:0x00b4, B:67:0x0114, B:32:0x007c, B:35:0x0083, B:37:0x008b, B:70:0x0120, B:71:0x0135, B:16:0x0030, B:19:0x0038, B:21:0x0040, B:24:0x0048, B:28:0x0071, B:72:0x0136, B:73:0x0149, B:25:0x004f, B:26:0x006a, B:27:0x006b, B:74:0x014a, B:75:0x0151, B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:80:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a8 A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:10:0x001e, B:14:0x002a, B:15:0x002f, B:38:0x008f, B:41:0x0098, B:43:0x009e, B:45:0x00a8, B:48:0x00bf, B:50:0x00cd, B:61:0x0102, B:63:0x0108, B:68:0x011b, B:64:0x010e, B:65:0x0111, B:52:0x00dd, B:47:0x00b4, B:67:0x0114, B:32:0x007c, B:35:0x0083, B:37:0x008b, B:70:0x0120, B:71:0x0135, B:16:0x0030, B:19:0x0038, B:21:0x0040, B:24:0x0048, B:28:0x0071, B:72:0x0136, B:73:0x0149, B:25:0x004f, B:26:0x006a, B:27:0x006b, B:74:0x014a, B:75:0x0151, B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:80:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00b4 A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:10:0x001e, B:14:0x002a, B:15:0x002f, B:38:0x008f, B:41:0x0098, B:43:0x009e, B:45:0x00a8, B:48:0x00bf, B:50:0x00cd, B:61:0x0102, B:63:0x0108, B:68:0x011b, B:64:0x010e, B:65:0x0111, B:52:0x00dd, B:47:0x00b4, B:67:0x0114, B:32:0x007c, B:35:0x0083, B:37:0x008b, B:70:0x0120, B:71:0x0135, B:16:0x0030, B:19:0x0038, B:21:0x0040, B:24:0x0048, B:28:0x0071, B:72:0x0136, B:73:0x0149, B:25:0x004f, B:26:0x006a, B:27:0x006b, B:74:0x014a, B:75:0x0151, B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:80:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:10:0x001e, B:14:0x002a, B:15:0x002f, B:38:0x008f, B:41:0x0098, B:43:0x009e, B:45:0x00a8, B:48:0x00bf, B:50:0x00cd, B:61:0x0102, B:63:0x0108, B:68:0x011b, B:64:0x010e, B:65:0x0111, B:52:0x00dd, B:47:0x00b4, B:67:0x0114, B:32:0x007c, B:35:0x0083, B:37:0x008b, B:70:0x0120, B:71:0x0135, B:16:0x0030, B:19:0x0038, B:21:0x0040, B:24:0x0048, B:28:0x0071, B:72:0x0136, B:73:0x0149, B:25:0x004f, B:26:0x006a, B:27:0x006b, B:74:0x014a, B:75:0x0151, B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:80:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00dd A[Catch: Exception -> 0x0026, TRY_LEAVE, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:10:0x001e, B:14:0x002a, B:15:0x002f, B:38:0x008f, B:41:0x0098, B:43:0x009e, B:45:0x00a8, B:48:0x00bf, B:50:0x00cd, B:61:0x0102, B:63:0x0108, B:68:0x011b, B:64:0x010e, B:65:0x0111, B:52:0x00dd, B:47:0x00b4, B:67:0x0114, B:32:0x007c, B:35:0x0083, B:37:0x008b, B:70:0x0120, B:71:0x0135, B:16:0x0030, B:19:0x0038, B:21:0x0040, B:24:0x0048, B:28:0x0071, B:72:0x0136, B:73:0x0149, B:25:0x004f, B:26:0x006a, B:27:0x006b, B:74:0x014a, B:75:0x0151, B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:80:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00ed A[Catch: all -> 0x00f6, TryCatch #0 {all -> 0x00f6, blocks: (B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:78:0x00e0, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f9 A[Catch: all -> 0x00f6, TryCatch #0 {all -> 0x00f6, blocks: (B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:78:0x00e0, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x0108 A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:10:0x001e, B:14:0x002a, B:15:0x002f, B:38:0x008f, B:41:0x0098, B:43:0x009e, B:45:0x00a8, B:48:0x00bf, B:50:0x00cd, B:61:0x0102, B:63:0x0108, B:68:0x011b, B:64:0x010e, B:65:0x0111, B:52:0x00dd, B:47:0x00b4, B:67:0x0114, B:32:0x007c, B:35:0x0083, B:37:0x008b, B:70:0x0120, B:71:0x0135, B:16:0x0030, B:19:0x0038, B:21:0x0040, B:24:0x0048, B:28:0x0071, B:72:0x0136, B:73:0x0149, B:25:0x004f, B:26:0x006a, B:27:0x006b, B:74:0x014a, B:75:0x0151, B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:80:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0112 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x0114 A[Catch: Exception -> 0x0026, TryCatch #1 {Exception -> 0x0026, blocks: (B:3:0x0007, B:10:0x001e, B:14:0x002a, B:15:0x002f, B:38:0x008f, B:41:0x0098, B:43:0x009e, B:45:0x00a8, B:48:0x00bf, B:50:0x00cd, B:61:0x0102, B:63:0x0108, B:68:0x011b, B:64:0x010e, B:65:0x0111, B:52:0x00dd, B:47:0x00b4, B:67:0x0114, B:32:0x007c, B:35:0x0083, B:37:0x008b, B:70:0x0120, B:71:0x0135, B:16:0x0030, B:19:0x0038, B:21:0x0040, B:24:0x0048, B:28:0x0071, B:72:0x0136, B:73:0x0149, B:25:0x004f, B:26:0x006a, B:27:0x006b, B:74:0x014a, B:75:0x0151, B:54:0x00e0, B:56:0x00ed, B:60:0x00fc, B:59:0x00f9), top: B:80:0x0007, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i;
        int i2;
        int i3;
        byte[] bArrAllocInputBuffer;
        int iArrayOffset;
        byte[] bArr;
        ByteBuf byteBufHeapBuffer;
        byte[] bArrArray;
        byte[] bArr2;
        try {
            int i4 = LzfDecoder$1.$SwitchMap$io$netty$handler$codec$compression$LzfDecoder$State[this.currentState.ordinal()];
            int iWriterIndex = 0;
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            throw new IllegalStateException();
                        }
                        byteBuf.skipBytes(byteBuf.readableBytes());
                        return;
                    }
                }
                i = this.chunkLength;
                if (byteBuf.readableBytes() < i) {
                    return;
                }
                i2 = this.originalLength;
                if (this.isCompressed) {
                    i3 = byteBuf.readerIndex();
                    if (byteBuf.hasArray()) {
                        bArrAllocInputBuffer = byteBuf.array();
                        iArrayOffset = byteBuf.arrayOffset() + i3;
                    } else {
                        bArrAllocInputBuffer = this.recycler.allocInputBuffer(i);
                        byteBuf.getBytes(i3, bArrAllocInputBuffer, 0, i);
                        iArrayOffset = 0;
                    }
                    bArr = bArrAllocInputBuffer;
                    byteBufHeapBuffer = channelHandlerContext.alloc().heapBuffer(i2, i2);
                    if (byteBufHeapBuffer.hasArray()) {
                        bArrArray = byteBufHeapBuffer.array();
                        iWriterIndex = byteBufHeapBuffer.writerIndex() + byteBufHeapBuffer.arrayOffset();
                    } else {
                        bArrArray = new byte[i2];
                    }
                    bArr2 = bArrArray;
                    int i5 = iWriterIndex;
                    try {
                        this.decoder.decodeChunk(bArr, iArrayOffset, bArr2, i5, i5 + i2);
                        if (byteBufHeapBuffer.hasArray()) {
                            byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i2);
                        } else {
                            byteBufHeapBuffer.writeBytes(bArr2);
                        }
                        list.add(byteBufHeapBuffer);
                        byteBuf.skipBytes(i);
                        if (!byteBuf.hasArray()) {
                            this.recycler.releaseInputBuffer(bArr);
                        }
                    } catch (Throwable th) {
                        byteBufHeapBuffer.release();
                        throw th;
                    }
                } else if (i > 0) {
                    list.add(byteBuf.readRetainedSlice(i));
                }
                this.currentState = LzfDecoder$State.INIT_BLOCK;
            }
            if (byteBuf.readableBytes() < 5) {
                return;
            }
            if (byteBuf.readUnsignedShort() != 23126) {
                throw new DecompressionException("unexpected block identifier");
            }
            byte b = byteBuf.readByte();
            if (b == 0) {
                this.isCompressed = false;
                this.currentState = LzfDecoder$State.DECOMPRESS_DATA;
            } else {
                if (b != 1) {
                    throw new DecompressionException(String.format("unknown type of chunk: %d (expected: %d or %d)", Integer.valueOf(b), 0, 1));
                }
                this.isCompressed = true;
                this.currentState = LzfDecoder$State.INIT_ORIGINAL_LENGTH;
            }
            int unsignedShort = byteBuf.readUnsignedShort();
            this.chunkLength = unsignedShort;
            if (unsignedShort > 65535) {
                throw new DecompressionException(String.format("chunk length exceeds maximum: %d (expected: =< %d)", Integer.valueOf(unsignedShort), 65535));
            }
            if (b != 1) {
                return;
            }
            if (byteBuf.readableBytes() < 2) {
                return;
            }
            int unsignedShort2 = byteBuf.readUnsignedShort();
            this.originalLength = unsignedShort2;
            if (unsignedShort2 > 65535) {
                throw new DecompressionException(String.format("original length exceeds maximum: %d (expected: =< %d)", Integer.valueOf(this.chunkLength), 65535));
            }
            this.currentState = LzfDecoder$State.DECOMPRESS_DATA;
            i = this.chunkLength;
            if (byteBuf.readableBytes() < i) {
                return;
            }
            i2 = this.originalLength;
            if (this.isCompressed) {
                i3 = byteBuf.readerIndex();
                if (byteBuf.hasArray()) {
                    bArrAllocInputBuffer = byteBuf.array();
                    iArrayOffset = byteBuf.arrayOffset() + i3;
                } else {
                    bArrAllocInputBuffer = this.recycler.allocInputBuffer(i);
                    byteBuf.getBytes(i3, bArrAllocInputBuffer, 0, i);
                    iArrayOffset = 0;
                }
                bArr = bArrAllocInputBuffer;
                byteBufHeapBuffer = channelHandlerContext.alloc().heapBuffer(i2, i2);
                if (byteBufHeapBuffer.hasArray()) {
                    bArrArray = byteBufHeapBuffer.array();
                    iWriterIndex = byteBufHeapBuffer.writerIndex() + byteBufHeapBuffer.arrayOffset();
                } else {
                    bArrArray = new byte[i2];
                }
                bArr2 = bArrArray;
                int i6 = iWriterIndex;
                this.decoder.decodeChunk(bArr, iArrayOffset, bArr2, i6, i6 + i2);
                if (byteBufHeapBuffer.hasArray()) {
                    byteBufHeapBuffer.writerIndex(byteBufHeapBuffer.writerIndex() + i2);
                } else {
                    byteBufHeapBuffer.writeBytes(bArr2);
                }
                list.add(byteBufHeapBuffer);
                byteBuf.skipBytes(i);
                if (!byteBuf.hasArray()) {
                    this.recycler.releaseInputBuffer(bArr);
                }
            } else if (i > 0) {
                list.add(byteBuf.readRetainedSlice(i));
            }
            this.currentState = LzfDecoder$State.INIT_BLOCK;
        } catch (Exception e) {
            this.currentState = LzfDecoder$State.CORRUPTED;
            this.decoder = null;
            this.recycler = null;
            throw e;
        }
    }

    public LzfDecoder() {
        this(false);
    }
}

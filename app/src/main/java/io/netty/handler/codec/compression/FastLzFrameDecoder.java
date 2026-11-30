package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import io.netty.util.ReferenceCounted;
import java.util.List;
import java.util.zip.Adler32;
import java.util.zip.Checksum;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FastLzFrameDecoder extends ByteToMessageDecoder {
    private final ByteBufChecksum checksum;
    private int chunkLength;
    private int currentChecksum;
    private FastLzFrameDecoder$State currentState;
    private boolean hasChecksum;
    private boolean isCompressed;
    private int originalLength;

    public FastLzFrameDecoder(Checksum checksum) {
        this.currentState = FastLzFrameDecoder$State.INIT_BLOCK;
        this.checksum = checksum == null ? null : ByteBufChecksum.wrapChecksum(checksum);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008e A[Catch: Exception -> 0x001f, TRY_LEAVE, TryCatch #0 {Exception -> 0x001f, blocks: (B:2:0x0000, B:8:0x0017, B:12:0x0023, B:13:0x0028, B:45:0x0085, B:48:0x008e, B:79:0x012b, B:80:0x012e, B:28:0x0053, B:32:0x005e, B:36:0x0065, B:40:0x006b, B:41:0x006f, B:43:0x007b, B:44:0x007f, B:14:0x0029, B:17:0x0030, B:19:0x0039, B:23:0x0044, B:27:0x004d, B:81:0x012f, B:82:0x0136), top: B:85:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0099 A[Catch: all -> 0x00d2, TRY_LEAVE, TryCatch #1 {all -> 0x00d2, blocks: (B:50:0x0095, B:52:0x0099, B:76:0x0121, B:63:0x00d6), top: B:86:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00ac A[Catch: all -> 0x00b5, TryCatch #2 {all -> 0x00b5, blocks: (B:53:0x00a1, B:55:0x00ac, B:64:0x00da, B:67:0x00e2, B:70:0x00fa, B:71:0x0113, B:72:0x0114, B:74:0x011a, B:75:0x011e, B:58:0x00ba, B:59:0x00d1), top: B:88:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ba A[Catch: all -> 0x00b5, TryCatch #2 {all -> 0x00b5, blocks: (B:53:0x00a1, B:55:0x00ac, B:64:0x00da, B:67:0x00e2, B:70:0x00fa, B:71:0x0113, B:72:0x0114, B:74:0x011a, B:75:0x011e, B:58:0x00ba, B:59:0x00d1), top: B:88:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00fa A[Catch: all -> 0x00b5, TryCatch #2 {all -> 0x00b5, blocks: (B:53:0x00a1, B:55:0x00ac, B:64:0x00da, B:67:0x00e2, B:70:0x00fa, B:71:0x0113, B:72:0x0114, B:74:0x011a, B:75:0x011e, B:58:0x00ba, B:59:0x00d1), top: B:88:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x011a A[Catch: all -> 0x00b5, TryCatch #2 {all -> 0x00b5, blocks: (B:53:0x00a1, B:55:0x00ac, B:64:0x00da, B:67:0x00e2, B:70:0x00fa, B:71:0x0113, B:72:0x0114, B:74:0x011a, B:75:0x011e, B:58:0x00ba, B:59:0x00d1), top: B:88:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x011e A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #2 {all -> 0x00b5, blocks: (B:53:0x00a1, B:55:0x00ac, B:64:0x00da, B:67:0x00e2, B:70:0x00fa, B:71:0x0113, B:72:0x0114, B:74:0x011a, B:75:0x011e, B:58:0x00ba, B:59:0x00d1), top: B:88:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    @Override // io.netty.handler.codec.ByteToMessageDecoder
    public void decode(ChannelHandlerContext channelHandlerContext, ByteBuf byteBuf, List<Object> list) throws Exception {
        int i;
        int i2;
        int i3;
        Throwable th;
        ByteBuf byteBuf2;
        ReferenceCounted referenceCountedRetainedSlice;
        ByteBufChecksum byteBufChecksum;
        int value;
        int iDecompress;
        try {
            int i4 = FastLzFrameDecoder$1.$SwitchMap$io$netty$handler$codec$compression$FastLzFrameDecoder$State[this.currentState.ordinal()];
            int i5 = 4;
            boolean z = true;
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
                i2 = byteBuf.readerIndex();
                i3 = this.originalLength;
                ReferenceCounted referenceCounted = null;
                try {
                    if (this.isCompressed) {
                        referenceCountedRetainedSlice = channelHandlerContext.alloc().buffer(i3);
                        try {
                            byteBuf2 = byteBuf;
                            iDecompress = FastLz.decompress(byteBuf2, i2, i, referenceCountedRetainedSlice, referenceCountedRetainedSlice.writerIndex(), i3);
                            if (i3 == iDecompress) {
                                throw new DecompressionException(String.format("stream corrupted: originalLength(%d) and actual length(%d) mismatch", Integer.valueOf(i3), Integer.valueOf(iDecompress)));
                            }
                            referenceCountedRetainedSlice.writerIndex(referenceCountedRetainedSlice.writerIndex() + iDecompress);
                        } catch (Throwable th2) {
                            th = th2;
                            referenceCounted = referenceCountedRetainedSlice;
                            if (referenceCounted == null) {
                                throw th;
                            }
                            referenceCounted.release();
                            throw th;
                        }
                    } else {
                        byteBuf2 = byteBuf;
                        referenceCountedRetainedSlice = byteBuf2.retainedSlice(i2, i);
                    }
                    byteBufChecksum = this.checksum;
                    if (this.hasChecksum && byteBufChecksum != null) {
                        byteBufChecksum.reset();
                        byteBufChecksum.update((ByteBuf) referenceCountedRetainedSlice, referenceCountedRetainedSlice.readerIndex(), referenceCountedRetainedSlice.readableBytes());
                        value = (int) byteBufChecksum.getValue();
                        if (value == this.currentChecksum) {
                            throw new DecompressionException(String.format("stream corrupted: mismatching checksum: %d (expected: %d)", Integer.valueOf(value), Integer.valueOf(this.currentChecksum)));
                        }
                    }
                    if (referenceCountedRetainedSlice.readableBytes() > 0) {
                        list.add(referenceCountedRetainedSlice);
                    } else {
                        referenceCountedRetainedSlice.release();
                    }
                    byteBuf2.skipBytes(i);
                    this.currentState = FastLzFrameDecoder$State.INIT_BLOCK;
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                if (byteBuf.readableBytes() < 4) {
                    return;
                }
                if (byteBuf.readUnsignedMedium() != 4607066) {
                    throw new DecompressionException("unexpected block identifier");
                }
                byte b = byteBuf.readByte();
                this.isCompressed = (b & 1) == 1;
                if ((b & 16) != 16) {
                    z = false;
                }
                this.hasChecksum = z;
                this.currentState = FastLzFrameDecoder$State.INIT_BLOCK_PARAMS;
            }
            int i6 = byteBuf.readableBytes();
            int i7 = 2 + (this.isCompressed ? 2 : 0);
            boolean z2 = this.hasChecksum;
            if (!z2) {
                i5 = 0;
            }
            if (i6 < i7 + i5) {
                return;
            }
            this.currentChecksum = z2 ? byteBuf.readInt() : 0;
            int unsignedShort = byteBuf.readUnsignedShort();
            this.chunkLength = unsignedShort;
            if (this.isCompressed) {
                unsignedShort = byteBuf.readUnsignedShort();
            }
            this.originalLength = unsignedShort;
            this.currentState = FastLzFrameDecoder$State.DECOMPRESS_DATA;
            i = this.chunkLength;
            if (byteBuf.readableBytes() < i) {
                return;
            }
            i2 = byteBuf.readerIndex();
            i3 = this.originalLength;
            ReferenceCounted referenceCounted2 = null;
            if (this.isCompressed) {
                referenceCountedRetainedSlice = channelHandlerContext.alloc().buffer(i3);
                byteBuf2 = byteBuf;
                iDecompress = FastLz.decompress(byteBuf2, i2, i, referenceCountedRetainedSlice, referenceCountedRetainedSlice.writerIndex(), i3);
                if (i3 == iDecompress) {
                    throw new DecompressionException(String.format("stream corrupted: originalLength(%d) and actual length(%d) mismatch", Integer.valueOf(i3), Integer.valueOf(iDecompress)));
                }
                referenceCountedRetainedSlice.writerIndex(referenceCountedRetainedSlice.writerIndex() + iDecompress);
            } else {
                byteBuf2 = byteBuf;
                referenceCountedRetainedSlice = byteBuf2.retainedSlice(i2, i);
            }
            byteBufChecksum = this.checksum;
            if (this.hasChecksum) {
                byteBufChecksum.reset();
                byteBufChecksum.update((ByteBuf) referenceCountedRetainedSlice, referenceCountedRetainedSlice.readerIndex(), referenceCountedRetainedSlice.readableBytes());
                value = (int) byteBufChecksum.getValue();
                if (value == this.currentChecksum) {
                    throw new DecompressionException(String.format("stream corrupted: mismatching checksum: %d (expected: %d)", Integer.valueOf(value), Integer.valueOf(this.currentChecksum)));
                }
            }
            if (referenceCountedRetainedSlice.readableBytes() > 0) {
                list.add(referenceCountedRetainedSlice);
            } else {
                referenceCountedRetainedSlice.release();
            }
            byteBuf2.skipBytes(i);
            this.currentState = FastLzFrameDecoder$State.INIT_BLOCK;
        } catch (Exception e) {
            this.currentState = FastLzFrameDecoder$State.CORRUPTED;
            throw e;
        }
    }

    public FastLzFrameDecoder(boolean z) {
        this(z ? new Adler32() : null);
    }

    public FastLzFrameDecoder() {
        this(false);
    }
}

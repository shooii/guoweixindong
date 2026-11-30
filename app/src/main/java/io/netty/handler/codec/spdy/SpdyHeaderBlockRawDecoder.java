package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SpdyHeaderBlockRawDecoder extends SpdyHeaderBlockDecoder {
    private static final int LENGTH_FIELD_SIZE = 4;
    private ByteBuf cumulation;
    private int headerSize;
    private int length;
    private final int maxHeaderSize;
    private String name;
    private int numHeaders;
    private SpdyHeaderBlockRawDecoder$State state;

    public SpdyHeaderBlockRawDecoder(SpdyVersion spdyVersion, int i) {
        ObjectUtil.checkNotNull(spdyVersion, "spdyVersion");
        this.maxHeaderSize = i;
        this.state = SpdyHeaderBlockRawDecoder$State.READ_NUM_HEADERS;
    }

    private static int readLengthField(ByteBuf byteBuf) {
        int signedInt = SpdyCodecUtil.getSignedInt(byteBuf, byteBuf.readerIndex());
        byteBuf.skipBytes(4);
        return signedInt;
    }

    private void releaseBuffer() {
        ByteBuf byteBuf = this.cumulation;
        if (byteBuf != null) {
            byteBuf.release();
            this.cumulation = null;
        }
    }

    @Override // io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder
    public void decode(ByteBufAllocator byteBufAllocator, ByteBuf byteBuf, SpdyHeadersFrame spdyHeadersFrame) throws Exception {
        ObjectUtil.checkNotNull(byteBuf, "headerBlock");
        ObjectUtil.checkNotNull(spdyHeadersFrame, "frame");
        ByteBuf byteBuf2 = this.cumulation;
        if (byteBuf2 == null) {
            decodeHeaderBlock(byteBuf, spdyHeadersFrame);
            if (byteBuf.isReadable()) {
                ByteBuf byteBufBuffer = byteBufAllocator.buffer(byteBuf.readableBytes());
                this.cumulation = byteBufBuffer;
                byteBufBuffer.writeBytes(byteBuf);
                return;
            }
            return;
        }
        byteBuf2.writeBytes(byteBuf);
        decodeHeaderBlock(this.cumulation, spdyHeadersFrame);
        if (this.cumulation.isReadable()) {
            this.cumulation.discardReadBytes();
        } else {
            releaseBuffer();
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:152:0x0000 A[SYNTHETIC] */
    public void decodeHeaderBlock(ByteBuf byteBuf, SpdyHeadersFrame spdyHeadersFrame) throws Exception {
        int i;
        int i2;
        int i3;
        int i4;
        while (byteBuf.isReadable()) {
            switch (SpdyHeaderBlockRawDecoder$1.$SwitchMap$io$netty$handler$codec$spdy$SpdyHeaderBlockRawDecoder$State[this.state.ordinal()]) {
                case 1:
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    int lengthField = readLengthField(byteBuf);
                    this.numHeaders = lengthField;
                    if (lengthField < 0) {
                        this.state = SpdyHeaderBlockRawDecoder$State.ERROR;
                        spdyHeadersFrame.setInvalid();
                    } else if (lengthField != 0) {
                        this.state = SpdyHeaderBlockRawDecoder$State.READ_NAME_LENGTH;
                    } else {
                        this.state = SpdyHeaderBlockRawDecoder$State.END_HEADER_BLOCK;
                    }
                    break;
                case 2:
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    int lengthField2 = readLengthField(byteBuf);
                    this.length = lengthField2;
                    if (lengthField2 > 0) {
                        int i5 = this.maxHeaderSize;
                        if (lengthField2 <= i5 && (i = this.headerSize) <= i5 - lengthField2) {
                            this.headerSize = i + lengthField2;
                            this.state = SpdyHeaderBlockRawDecoder$State.READ_NAME;
                        } else {
                            this.headerSize = i5 + 1;
                            this.state = SpdyHeaderBlockRawDecoder$State.SKIP_NAME;
                            spdyHeadersFrame.setTruncated();
                        }
                    } else {
                        this.state = SpdyHeaderBlockRawDecoder$State.ERROR;
                        spdyHeadersFrame.setInvalid();
                    }
                    break;
                case 3:
                    int i6 = byteBuf.readableBytes();
                    int i7 = this.length;
                    if (i6 < i7) {
                        return;
                    }
                    byte[] bArr = new byte[i7];
                    byteBuf.readBytes(bArr);
                    this.name = new String(bArr, "UTF-8");
                    if (!spdyHeadersFrame.headers().contains(this.name)) {
                        this.state = SpdyHeaderBlockRawDecoder$State.READ_VALUE_LENGTH;
                    } else {
                        this.state = SpdyHeaderBlockRawDecoder$State.ERROR;
                        spdyHeadersFrame.setInvalid();
                    }
                    break;
                case 4:
                    int iMin = Math.min(byteBuf.readableBytes(), this.length);
                    byteBuf.skipBytes(iMin);
                    int i8 = this.length - iMin;
                    this.length = i8;
                    if (i8 == 0) {
                        this.state = SpdyHeaderBlockRawDecoder$State.READ_VALUE_LENGTH;
                    }
                    break;
                case 5:
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    int lengthField3 = readLengthField(byteBuf);
                    this.length = lengthField3;
                    if (lengthField3 < 0) {
                        this.state = SpdyHeaderBlockRawDecoder$State.ERROR;
                        spdyHeadersFrame.setInvalid();
                    } else if (lengthField3 != 0) {
                        int i9 = this.maxHeaderSize;
                        if (lengthField3 <= i9 && (i2 = this.headerSize) <= i9 - lengthField3) {
                            this.headerSize = i2 + lengthField3;
                            this.state = SpdyHeaderBlockRawDecoder$State.READ_VALUE;
                        } else {
                            this.headerSize = i9 + 1;
                            this.name = null;
                            this.state = SpdyHeaderBlockRawDecoder$State.SKIP_VALUE;
                            spdyHeadersFrame.setTruncated();
                        }
                    } else {
                        if (!spdyHeadersFrame.isTruncated()) {
                            spdyHeadersFrame.headers().add(this.name, "");
                        }
                        this.name = null;
                        int i10 = this.numHeaders - 1;
                        this.numHeaders = i10;
                        if (i10 != 0) {
                            this.state = SpdyHeaderBlockRawDecoder$State.READ_NAME_LENGTH;
                        } else {
                            this.state = SpdyHeaderBlockRawDecoder$State.END_HEADER_BLOCK;
                        }
                    }
                    break;
                case 6:
                    int i11 = byteBuf.readableBytes();
                    int i12 = this.length;
                    if (i11 < i12) {
                        return;
                    }
                    byte[] bArr2 = new byte[i12];
                    byteBuf.readBytes(bArr2);
                    int i13 = 0;
                    if (bArr2[0] != 0) {
                        int i14 = 0;
                        while (i13 < this.length) {
                            while (i13 < i12 && bArr2[i13] != 0) {
                                i13++;
                            }
                            if (i13 >= i12 || !((i4 = i13 + 1) == i12 || bArr2[i4] == 0)) {
                                try {
                                    spdyHeadersFrame.headers().add(this.name, new String(bArr2, i14, i13 - i14, "UTF-8"));
                                    i14 = i13 + 1;
                                    i13 = i14;
                                } catch (IllegalArgumentException unused) {
                                    this.state = SpdyHeaderBlockRawDecoder$State.ERROR;
                                    spdyHeadersFrame.setInvalid();
                                }
                            } else {
                                this.state = SpdyHeaderBlockRawDecoder$State.ERROR;
                                spdyHeadersFrame.setInvalid();
                            }
                            this.name = null;
                            if (this.state == SpdyHeaderBlockRawDecoder$State.ERROR) {
                                i3 = this.numHeaders - 1;
                                this.numHeaders = i3;
                                if (i3 == 0) {
                                    this.state = SpdyHeaderBlockRawDecoder$State.READ_NAME_LENGTH;
                                } else {
                                    this.state = SpdyHeaderBlockRawDecoder$State.END_HEADER_BLOCK;
                                }
                            }
                            break;
                        }
                        this.name = null;
                        if (this.state == SpdyHeaderBlockRawDecoder$State.ERROR) {
                            i3 = this.numHeaders - 1;
                            this.numHeaders = i3;
                            if (i3 == 0) {
                                this.state = SpdyHeaderBlockRawDecoder$State.READ_NAME_LENGTH;
                            } else {
                                this.state = SpdyHeaderBlockRawDecoder$State.END_HEADER_BLOCK;
                            }
                        }
                    } else {
                        this.state = SpdyHeaderBlockRawDecoder$State.ERROR;
                        spdyHeadersFrame.setInvalid();
                    }
                    break;
                case 7:
                    int iMin2 = Math.min(byteBuf.readableBytes(), this.length);
                    byteBuf.skipBytes(iMin2);
                    int i15 = this.length - iMin2;
                    this.length = i15;
                    if (i15 == 0) {
                        int i16 = this.numHeaders - 1;
                        this.numHeaders = i16;
                        if (i16 != 0) {
                            this.state = SpdyHeaderBlockRawDecoder$State.READ_NAME_LENGTH;
                        } else {
                            this.state = SpdyHeaderBlockRawDecoder$State.END_HEADER_BLOCK;
                        }
                    }
                    break;
                case 8:
                    this.state = SpdyHeaderBlockRawDecoder$State.ERROR;
                    spdyHeadersFrame.setInvalid();
                    break;
                case 9:
                    byteBuf.skipBytes(byteBuf.readableBytes());
                    return;
                default:
                    throw new Error("Shouldn't reach here.");
            }
        }
    }

    @Override // io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder
    public void end() {
        releaseBuffer();
    }

    @Override // io.netty.handler.codec.spdy.SpdyHeaderBlockDecoder
    public void endHeaderBlock(SpdyHeadersFrame spdyHeadersFrame) throws Exception {
        if (this.state != SpdyHeaderBlockRawDecoder$State.END_HEADER_BLOCK) {
            spdyHeadersFrame.setInvalid();
        }
        releaseBuffer();
        this.headerSize = 0;
        this.name = null;
        this.state = SpdyHeaderBlockRawDecoder$State.READ_NUM_HEADERS;
    }
}

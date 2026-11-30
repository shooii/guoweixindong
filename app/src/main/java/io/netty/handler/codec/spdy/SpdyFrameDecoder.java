package io.netty.handler.codec.spdy;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SpdyFrameDecoder {
    private final SpdyFrameDecoderDelegate delegate;
    private byte flags;
    private int length;
    private final int maxChunkSize;
    private int numSettings;
    private final int spdyVersion;
    private SpdyFrameDecoder$State state;
    private int streamId;

    public SpdyFrameDecoder(SpdyVersion spdyVersion, SpdyFrameDecoderDelegate spdyFrameDecoderDelegate, int i) {
        this.spdyVersion = ((SpdyVersion) ObjectUtil.checkNotNull(spdyVersion, "spdyVersion")).getVersion();
        this.delegate = (SpdyFrameDecoderDelegate) ObjectUtil.checkNotNull(spdyFrameDecoderDelegate, "delegate");
        this.maxChunkSize = ObjectUtil.checkPositive(i, "maxChunkSize");
        this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
    }

    private static SpdyFrameDecoder$State getNextState(int i, int i2) {
        switch (i) {
            case 0:
                return SpdyFrameDecoder$State.READ_DATA_FRAME;
            case 1:
                return SpdyFrameDecoder$State.READ_SYN_STREAM_FRAME;
            case 2:
                return SpdyFrameDecoder$State.READ_SYN_REPLY_FRAME;
            case 3:
                return SpdyFrameDecoder$State.READ_RST_STREAM_FRAME;
            case 4:
                return SpdyFrameDecoder$State.READ_SETTINGS_FRAME;
            case 5:
            default:
                return i2 != 0 ? SpdyFrameDecoder$State.DISCARD_FRAME : SpdyFrameDecoder$State.READ_COMMON_HEADER;
            case 6:
                return SpdyFrameDecoder$State.READ_PING_FRAME;
            case 7:
                return SpdyFrameDecoder$State.READ_GOAWAY_FRAME;
            case 8:
                return SpdyFrameDecoder$State.READ_HEADERS_FRAME;
            case 9:
                return SpdyFrameDecoder$State.READ_WINDOW_UPDATE_FRAME;
        }
    }

    private static boolean hasFlag(byte b, byte b2) {
        return (b & b2) != 0;
    }

    private static boolean isValidFrameHeader(int i, int i2, byte b, int i3) {
        switch (i2) {
            case 0:
                return i != 0;
            case 1:
                return i3 >= 10;
            case 2:
                return i3 >= 4;
            case 3:
                return b == 0 && i3 == 8;
            case 4:
                return i3 >= 4;
            case 5:
            default:
                return true;
            case 6:
                return i3 == 4;
            case 7:
                return i3 == 8;
            case 8:
                return i3 >= 4;
            case 9:
                return i3 == 8;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void decode(ByteBuf byteBuf) {
        int unsignedShort;
        while (true) {
            int i = 0;
            z = false;
            boolean z = false;
            switch (SpdyFrameDecoder$1.$SwitchMap$io$netty$handler$codec$spdy$SpdyFrameDecoder$State[this.state.ordinal()]) {
                case 1:
                    if (byteBuf.readableBytes() < 8) {
                        return;
                    }
                    int i2 = byteBuf.readerIndex();
                    int i3 = i2 + 4;
                    int i4 = i2 + 5;
                    byteBuf.skipBytes(8);
                    if ((byteBuf.getByte(i2) & 128) != 0) {
                        unsignedShort = SpdyCodecUtil.getUnsignedShort(byteBuf, i2) & 32767;
                        int unsignedShort2 = SpdyCodecUtil.getUnsignedShort(byteBuf, i2 + 2);
                        this.streamId = 0;
                        i = unsignedShort2;
                    } else {
                        unsignedShort = this.spdyVersion;
                        this.streamId = SpdyCodecUtil.getUnsignedInt(byteBuf, i2);
                    }
                    this.flags = byteBuf.getByte(i3);
                    int unsignedMedium = SpdyCodecUtil.getUnsignedMedium(byteBuf, i4);
                    this.length = unsignedMedium;
                    if (unsignedShort != this.spdyVersion) {
                        this.state = SpdyFrameDecoder$State.FRAME_ERROR;
                        this.delegate.readFrameError("Invalid SPDY Version");
                    } else if (!isValidFrameHeader(this.streamId, i, this.flags, unsignedMedium)) {
                        this.state = SpdyFrameDecoder$State.FRAME_ERROR;
                        this.delegate.readFrameError("Invalid Frame Error");
                    } else {
                        this.state = getNextState(i, this.length);
                    }
                    break;
                case 2:
                    int i5 = this.length;
                    if (i5 != 0) {
                        int iMin = Math.min(this.maxChunkSize, i5);
                        if (byteBuf.readableBytes() < iMin) {
                            return;
                        }
                        ByteBuf byteBufBuffer = byteBuf.alloc().buffer(iMin);
                        byteBufBuffer.writeBytes(byteBuf, iMin);
                        int i6 = this.length - iMin;
                        this.length = i6;
                        if (i6 == 0) {
                            this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
                        }
                        if (i6 == 0 && hasFlag(this.flags, (byte) 1)) {
                            z = true;
                        }
                        this.delegate.readDataFrame(this.streamId, z, byteBufBuffer);
                    } else {
                        this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
                        this.delegate.readDataFrame(this.streamId, hasFlag(this.flags, (byte) 1), Unpooled.buffer(0));
                    }
                    break;
                case 3:
                    if (byteBuf.readableBytes() < 10) {
                        return;
                    }
                    int i7 = byteBuf.readerIndex();
                    this.streamId = SpdyCodecUtil.getUnsignedInt(byteBuf, i7);
                    int unsignedInt = SpdyCodecUtil.getUnsignedInt(byteBuf, i7 + 4);
                    byte b = (byte) ((byteBuf.getByte(i7 + 8) >> 5) & 7);
                    boolean zHasFlag = hasFlag(this.flags, (byte) 1);
                    boolean zHasFlag2 = hasFlag(this.flags, (byte) 2);
                    byteBuf.skipBytes(10);
                    this.length -= 10;
                    int i8 = this.streamId;
                    if (i8 != 0) {
                        this.state = SpdyFrameDecoder$State.READ_HEADER_BLOCK;
                        this.delegate.readSynStreamFrame(i8, unsignedInt, b, zHasFlag, zHasFlag2);
                    } else {
                        this.state = SpdyFrameDecoder$State.FRAME_ERROR;
                        this.delegate.readFrameError("Invalid SYN_STREAM Frame");
                    }
                    break;
                case 4:
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    this.streamId = SpdyCodecUtil.getUnsignedInt(byteBuf, byteBuf.readerIndex());
                    boolean zHasFlag3 = hasFlag(this.flags, (byte) 1);
                    byteBuf.skipBytes(4);
                    this.length -= 4;
                    int i9 = this.streamId;
                    if (i9 != 0) {
                        this.state = SpdyFrameDecoder$State.READ_HEADER_BLOCK;
                        this.delegate.readSynReplyFrame(i9, zHasFlag3);
                    } else {
                        this.state = SpdyFrameDecoder$State.FRAME_ERROR;
                        this.delegate.readFrameError("Invalid SYN_REPLY Frame");
                    }
                    break;
                case 5:
                    if (byteBuf.readableBytes() < 8) {
                        return;
                    }
                    this.streamId = SpdyCodecUtil.getUnsignedInt(byteBuf, byteBuf.readerIndex());
                    int signedInt = SpdyCodecUtil.getSignedInt(byteBuf, byteBuf.readerIndex() + 4);
                    byteBuf.skipBytes(8);
                    int i10 = this.streamId;
                    if (i10 == 0 || signedInt == 0) {
                        this.state = SpdyFrameDecoder$State.FRAME_ERROR;
                        this.delegate.readFrameError("Invalid RST_STREAM Frame");
                    } else {
                        this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
                        this.delegate.readRstStreamFrame(i10, signedInt);
                    }
                    break;
                case 6:
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    boolean zHasFlag4 = hasFlag(this.flags, (byte) 1);
                    this.numSettings = SpdyCodecUtil.getUnsignedInt(byteBuf, byteBuf.readerIndex());
                    byteBuf.skipBytes(4);
                    int i11 = this.length - 4;
                    this.length = i11;
                    if ((i11 & 7) == 0 && (i11 >> 3) == this.numSettings) {
                        this.state = SpdyFrameDecoder$State.READ_SETTING;
                        this.delegate.readSettingsFrame(zHasFlag4);
                    } else {
                        this.state = SpdyFrameDecoder$State.FRAME_ERROR;
                        this.delegate.readFrameError("Invalid SETTINGS Frame");
                    }
                    break;
                case 7:
                    if (this.numSettings == 0) {
                        this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
                        this.delegate.readSettingsEnd();
                    } else {
                        if (byteBuf.readableBytes() < 8) {
                            return;
                        }
                        byte b2 = byteBuf.getByte(byteBuf.readerIndex());
                        int unsignedMedium2 = SpdyCodecUtil.getUnsignedMedium(byteBuf, byteBuf.readerIndex() + 1);
                        int signedInt2 = SpdyCodecUtil.getSignedInt(byteBuf, byteBuf.readerIndex() + 4);
                        boolean zHasFlag5 = hasFlag(b2, (byte) 1);
                        boolean zHasFlag6 = hasFlag(b2, (byte) 2);
                        byteBuf.skipBytes(8);
                        this.numSettings--;
                        this.delegate.readSetting(unsignedMedium2, signedInt2, zHasFlag5, zHasFlag6);
                    }
                    break;
                case 8:
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    int signedInt3 = SpdyCodecUtil.getSignedInt(byteBuf, byteBuf.readerIndex());
                    byteBuf.skipBytes(4);
                    this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
                    this.delegate.readPingFrame(signedInt3);
                    break;
                case 9:
                    if (byteBuf.readableBytes() < 8) {
                        return;
                    }
                    int unsignedInt2 = SpdyCodecUtil.getUnsignedInt(byteBuf, byteBuf.readerIndex());
                    int signedInt4 = SpdyCodecUtil.getSignedInt(byteBuf, byteBuf.readerIndex() + 4);
                    byteBuf.skipBytes(8);
                    this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
                    this.delegate.readGoAwayFrame(unsignedInt2, signedInt4);
                    break;
                case 10:
                    if (byteBuf.readableBytes() < 4) {
                        return;
                    }
                    this.streamId = SpdyCodecUtil.getUnsignedInt(byteBuf, byteBuf.readerIndex());
                    boolean zHasFlag7 = hasFlag(this.flags, (byte) 1);
                    byteBuf.skipBytes(4);
                    this.length -= 4;
                    int i12 = this.streamId;
                    if (i12 != 0) {
                        this.state = SpdyFrameDecoder$State.READ_HEADER_BLOCK;
                        this.delegate.readHeadersFrame(i12, zHasFlag7);
                    } else {
                        this.state = SpdyFrameDecoder$State.FRAME_ERROR;
                        this.delegate.readFrameError("Invalid HEADERS Frame");
                    }
                    break;
                case 11:
                    if (byteBuf.readableBytes() < 8) {
                        return;
                    }
                    this.streamId = SpdyCodecUtil.getUnsignedInt(byteBuf, byteBuf.readerIndex());
                    int unsignedInt3 = SpdyCodecUtil.getUnsignedInt(byteBuf, byteBuf.readerIndex() + 4);
                    byteBuf.skipBytes(8);
                    if (unsignedInt3 != 0) {
                        this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
                        this.delegate.readWindowUpdateFrame(this.streamId, unsignedInt3);
                    } else {
                        this.state = SpdyFrameDecoder$State.FRAME_ERROR;
                        this.delegate.readFrameError("Invalid WINDOW_UPDATE Frame");
                    }
                    break;
                case 12:
                    if (this.length == 0) {
                        this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
                        this.delegate.readHeaderBlockEnd();
                    } else {
                        if (!byteBuf.isReadable()) {
                            return;
                        }
                        int iMin2 = Math.min(byteBuf.readableBytes(), this.length);
                        ByteBuf byteBufBuffer2 = byteBuf.alloc().buffer(iMin2);
                        byteBufBuffer2.writeBytes(byteBuf, iMin2);
                        this.length -= iMin2;
                        this.delegate.readHeaderBlock(byteBufBuffer2);
                    }
                    break;
                case 13:
                    int iMin3 = Math.min(byteBuf.readableBytes(), this.length);
                    byteBuf.skipBytes(iMin3);
                    int i13 = this.length - iMin3;
                    this.length = i13;
                    if (i13 != 0) {
                        return;
                    } else {
                        this.state = SpdyFrameDecoder$State.READ_COMMON_HEADER;
                    }
                    break;
                case 14:
                    byteBuf.skipBytes(byteBuf.readableBytes());
                    return;
                default:
                    throw new Error("Shouldn't reach here.");
            }
        }
    }

    public SpdyFrameDecoder(SpdyVersion spdyVersion, SpdyFrameDecoderDelegate spdyFrameDecoderDelegate) {
        this(spdyVersion, spdyFrameDecoderDelegate, 8192);
    }
}

package io.netty.handler.codec.http2;

import defpackage.a;
import defpackage.fi3;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.dns.DnsRecord;
import io.netty.util.ReferenceCounted;
import io.netty.util.collection.CharObjectMap$PrimitiveEntry;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2FrameWriter implements Http2FrameWriter, Http2FrameSizePolicy, Http2FrameWriter$Configuration {
    private static final String STREAM_DEPENDENCY = "Stream Dependency";
    private static final String STREAM_ID = "Stream ID";
    private static final ByteBuf ZERO_BUFFER = Unpooled.unreleasableBuffer(Unpooled.directBuffer(DnsRecord.CLASS_ANY).writeZero(DnsRecord.CLASS_ANY)).asReadOnly();
    private final Http2HeadersEncoder headersEncoder;
    private int maxFrameSize;

    public DefaultHttp2FrameWriter(Http2HeadersEncoder http2HeadersEncoder) {
        this.headersEncoder = http2HeadersEncoder;
        this.maxFrameSize = 16384;
    }

    private static int paddingBytes(int i) {
        return i - 1;
    }

    private static void verifyErrorCode(long j) {
        if (j < 0 || j > 4294967295L) {
            fi3.a("Invalid errorCode: ", j);
        }
    }

    private static void verifyStreamId(int i, String str) {
        ObjectUtil.checkPositive(i, str);
    }

    private static void verifyStreamOrConnectionId(int i, String str) {
        ObjectUtil.checkPositiveOrZero(i, str);
    }

    private static void verifyWeight(short s) {
        if (s < 1 || s > 256) {
            a.a("Invalid weight: ", s);
        }
    }

    private static void verifyWindowSizeIncrement(int i) {
        ObjectUtil.checkPositiveOrZero(i, "windowSizeIncrement");
    }

    private ChannelFuture writeContinuationFrames(ChannelHandlerContext channelHandlerContext, int i, ByteBuf byteBuf, Http2CodecUtil$SimpleChannelPromiseAggregator http2CodecUtil$SimpleChannelPromiseAggregator) {
        Http2Flags http2Flags = new Http2Flags();
        if (byteBuf.isReadable()) {
            int iMin = Math.min(byteBuf.readableBytes(), this.maxFrameSize);
            ReferenceCounted referenceCountedBuffer = channelHandlerContext.alloc().buffer(10);
            Http2CodecUtil.writeFrameHeaderInternal(referenceCountedBuffer, iMin, (byte) 9, http2Flags, i);
            do {
                int iMin2 = Math.min(byteBuf.readableBytes(), this.maxFrameSize);
                Object retainedSlice = byteBuf.readRetainedSlice(iMin2);
                if (byteBuf.isReadable()) {
                    channelHandlerContext.write(referenceCountedBuffer.retain(), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                } else {
                    http2Flags = http2Flags.endOfHeaders(true);
                    referenceCountedBuffer.release();
                    referenceCountedBuffer = channelHandlerContext.alloc().buffer(10);
                    Http2CodecUtil.writeFrameHeaderInternal(referenceCountedBuffer, iMin2, (byte) 9, http2Flags, i);
                    channelHandlerContext.write(referenceCountedBuffer, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                }
                channelHandlerContext.write(retainedSlice, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
            } while (byteBuf.isReadable());
        }
        return http2CodecUtil$SimpleChannelPromiseAggregator;
    }

    private ChannelFuture writeHeadersInternal(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, boolean z, boolean z2, int i3, short s, boolean z3, ChannelPromise channelPromise) {
        Http2CodecUtil$SimpleChannelPromiseAggregator http2CodecUtil$SimpleChannelPromiseAggregator = new Http2CodecUtil$SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        ByteBuf byteBufBuffer = null;
        try {
            try {
                try {
                    verifyStreamId(i, STREAM_ID);
                    if (z2) {
                        verifyStreamOrConnectionId(i3, STREAM_DEPENDENCY);
                        Http2CodecUtil.verifyPadding(i2);
                        verifyWeight(s);
                    }
                    byteBufBuffer = channelHandlerContext.alloc().buffer();
                    this.headersEncoder.encodeHeaders(i, http2Headers, byteBufBuffer);
                    Http2Flags http2FlagsPaddingPresent = new Http2Flags().endOfStream(z).priorityPresent(z2).paddingPresent(i2 > 0);
                    int numPriorityBytes = http2FlagsPaddingPresent.getNumPriorityBytes() + i2;
                    ByteBuf retainedSlice = byteBufBuffer.readRetainedSlice(Math.min(byteBufBuffer.readableBytes(), this.maxFrameSize - numPriorityBytes));
                    http2FlagsPaddingPresent.endOfHeaders(!byteBufBuffer.isReadable());
                    int i4 = retainedSlice.readableBytes() + numPriorityBytes;
                    ByteBuf byteBufBuffer2 = channelHandlerContext.alloc().buffer(15);
                    Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer2, i4, (byte) 1, http2FlagsPaddingPresent, i);
                    writePaddingLength(byteBufBuffer2, i2);
                    if (z2) {
                        byteBufBuffer2.writeInt(z3 ? (int) (((long) i3) | 2147483648L) : i3);
                        byteBufBuffer2.writeByte(s - 1);
                    }
                    channelHandlerContext.write(byteBufBuffer2, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                    channelHandlerContext.write(retainedSlice, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                    if (paddingBytes(i2) > 0) {
                        channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(i2)), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                    }
                    if (!http2FlagsPaddingPresent.endOfHeaders()) {
                        writeContinuationFrames(channelHandlerContext, i, byteBufBuffer, http2CodecUtil$SimpleChannelPromiseAggregator);
                    }
                } catch (Http2Exception e) {
                    http2CodecUtil$SimpleChannelPromiseAggregator.setFailure((Throwable) e);
                    if (byteBufBuffer != null) {
                    }
                    return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
                }
            } catch (Throwable th) {
                http2CodecUtil$SimpleChannelPromiseAggregator.setFailure(th);
                http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
                PlatformDependent.throwException(th);
                if (byteBufBuffer != null) {
                }
                return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
            }
            byteBufBuffer.release();
            return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th2) {
            if (byteBufBuffer == null) {
                throw th2;
            }
            byteBufBuffer.release();
            throw th2;
        }
    }

    private static void writePaddingLength(ByteBuf byteBuf, int i) {
        if (i > 0) {
            byteBuf.writeByte(i - 1);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter$Configuration
    public Http2HeadersEncoder$Configuration headersConfiguration() {
        return this.headersEncoder.configuration();
    }

    @Override // io.netty.handler.codec.http2.Http2FrameSizePolicy
    public void maxFrameSize(int i) throws Http2Exception {
        if (!Http2CodecUtil.isMaxFrameSizeValid(i)) {
            throw Http2Exception.connectionError(Http2Error.FRAME_SIZE_ERROR, "Invalid MAX_FRAME_SIZE specified in sent settings: %d", Integer.valueOf(i));
        }
        this.maxFrameSize = i;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0107  */
    /* JADX WARN: Code duplicated, block: B:47:0x010d  */
    /* JADX WARN: Code duplicated, block: B:48:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0123 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0125 A[Catch: all -> 0x0137, TRY_LEAVE, TryCatch #3 {all -> 0x0137, blocks: (B:39:0x00e0, B:45:0x0108, B:49:0x010f, B:52:0x0125, B:59:0x013b, B:60:0x0146, B:62:0x014c), top: B:82:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x013b A[Catch: all -> 0x0137, TRY_ENTER, TryCatch #3 {all -> 0x0137, blocks: (B:39:0x00e0, B:45:0x0108, B:49:0x010f, B:52:0x0125, B:59:0x013b, B:60:0x0146, B:62:0x014c), top: B:82:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x014c A[Catch: all -> 0x0137, TRY_LEAVE, TryCatch #3 {all -> 0x0137, blocks: (B:39:0x00e0, B:45:0x0108, B:49:0x010f, B:52:0x0125, B:59:0x013b, B:60:0x0146, B:62:0x014c), top: B:82:0x00e0 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0168  */
    /* JADX WARN: Code duplicated, block: B:77:0x016d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // io.netty.handler.codec.http2.Http2DataWriter
    public ChannelFuture writeData(ChannelHandlerContext channelHandlerContext, int i, ByteBuf byteBuf, int i2, boolean z, ChannelPromise channelPromise) {
        Throwable th;
        ReferenceCounted referenceCounted;
        int i3;
        ReferenceCounted referenceCountedBuffer;
        ByteBuf byteBufSlice;
        ReferenceCounted referenceCounted2;
        int i4;
        int i5;
        int iMin;
        boolean z2;
        int iMin2;
        boolean z3;
        ByteBuf slice = byteBuf;
        Http2CodecUtil$SimpleChannelPromiseAggregator http2CodecUtil$SimpleChannelPromiseAggregator = new Http2CodecUtil$SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        try {
            verifyStreamId(i, STREAM_ID);
            Http2CodecUtil.verifyPadding(i2);
            int i6 = slice.readableBytes();
            Http2Flags http2Flags = new Http2Flags();
            http2Flags.endOfStream(false);
            http2Flags.paddingPresent(false);
            int i7 = this.maxFrameSize;
            if (i6 > i7) {
                referenceCountedBuffer = channelHandlerContext.alloc().buffer(9);
                try {
                    Http2CodecUtil.writeFrameHeaderInternal(referenceCountedBuffer, this.maxFrameSize, (byte) 0, http2Flags, i);
                    do {
                        channelHandlerContext.write(referenceCountedBuffer.retainedSlice(), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                        channelHandlerContext.write(slice.readRetainedSlice(this.maxFrameSize), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                        i3 = this.maxFrameSize;
                        i6 -= i3;
                    } while (i6 > i3);
                } catch (Throwable th2) {
                    th = th2;
                    referenceCounted = referenceCountedBuffer;
                    if (referenceCounted != null) {
                        referenceCounted.release();
                    }
                    if (slice != null) {
                        try {
                            slice.release();
                        } finally {
                            http2CodecUtil$SimpleChannelPromiseAggregator.setFailure(th);
                            http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
                        }
                    }
                    return http2CodecUtil$SimpleChannelPromiseAggregator;
                }
            } else {
                i3 = i7;
                referenceCountedBuffer = null;
            }
            try {
                if (i2 == 0) {
                    if (referenceCountedBuffer != null) {
                        referenceCountedBuffer.release();
                    }
                    ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(9);
                    http2Flags.endOfStream(z);
                    Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, i6, (byte) 0, http2Flags, i);
                    channelHandlerContext.write(byteBufBuffer, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                    channelHandlerContext.write(slice.readSlice(i6), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                } else {
                    if (i6 != i3) {
                        if (referenceCountedBuffer != null) {
                            referenceCountedBuffer.release();
                            i4 = i6;
                            referenceCounted2 = null;
                        } else {
                            referenceCounted2 = referenceCountedBuffer;
                        }
                        i5 = i2;
                        while (true) {
                            try {
                                iMin = Math.min(i4, this.maxFrameSize);
                                z2 = true;
                                iMin2 = Math.min(i5, Math.max(0, (this.maxFrameSize - 1) - iMin));
                                i5 -= iMin2;
                                i4 -= iMin;
                                ByteBuf byteBufBuffer2 = channelHandlerContext.alloc().buffer(10);
                                if (!z && i4 == 0 && i5 == 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                http2Flags.endOfStream(z3);
                                if (iMin2 > 0) {
                                    z2 = false;
                                }
                                http2Flags.paddingPresent(z2);
                                Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer2, iMin2 + iMin, (byte) 0, http2Flags, i);
                                writePaddingLength(byteBufBuffer2, iMin2);
                                channelHandlerContext.write(byteBufBuffer2, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                                if (slice != null) {
                                    if (i4 == 0) {
                                        try {
                                            channelHandlerContext.write(slice.readSlice(iMin), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                                            slice = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            referenceCounted = referenceCounted2;
                                            slice = null;
                                            if (referenceCounted != null) {
                                                referenceCounted.release();
                                            }
                                            if (slice != null) {
                                                slice.release();
                                            }
                                            return http2CodecUtil$SimpleChannelPromiseAggregator;
                                        }
                                    } else {
                                        channelHandlerContext.write(slice.readRetainedSlice(iMin), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                                    }
                                }
                                if (paddingBytes(iMin2) > 0) {
                                    channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(iMin2)), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                                }
                                if (i4 != 0 && i5 == 0) {
                                    break;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                referenceCounted = referenceCounted2;
                                if (referenceCounted != null) {
                                    referenceCounted.release();
                                }
                                if (slice != null) {
                                    slice.release();
                                }
                                return http2CodecUtil$SimpleChannelPromiseAggregator;
                            }
                        }
                    } else {
                        i6 -= i3;
                        if (referenceCountedBuffer == null) {
                            byteBufSlice = channelHandlerContext.alloc().buffer(9);
                            Http2CodecUtil.writeFrameHeaderInternal(byteBufSlice, this.maxFrameSize, (byte) 0, http2Flags, i);
                        } else {
                            byteBufSlice = referenceCountedBuffer.slice();
                            referenceCountedBuffer = null;
                        }
                        channelHandlerContext.write(byteBufSlice, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                        int i8 = slice.readableBytes();
                        int i9 = this.maxFrameSize;
                        if (i8 != i9) {
                            slice = slice.readSlice(i9);
                        }
                        channelHandlerContext.write(slice, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                        referenceCounted2 = referenceCountedBuffer;
                        slice = null;
                    }
                    i4 = i6;
                    i5 = i2;
                    while (true) {
                        iMin = Math.min(i4, this.maxFrameSize);
                        z2 = true;
                        iMin2 = Math.min(i5, Math.max(0, (this.maxFrameSize - 1) - iMin));
                        i5 -= iMin2;
                        i4 -= iMin;
                        ByteBuf byteBufBuffer3 = channelHandlerContext.alloc().buffer(10);
                        if (!z) {
                            z3 = false;
                        } else {
                            z3 = false;
                        }
                        http2Flags.endOfStream(z3);
                        if (iMin2 > 0) {
                            z2 = false;
                        }
                        http2Flags.paddingPresent(z2);
                        Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer3, iMin2 + iMin, (byte) 0, http2Flags, i);
                        writePaddingLength(byteBufBuffer3, iMin2);
                        channelHandlerContext.write(byteBufBuffer3, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                        if (slice != null) {
                            if (i4 == 0) {
                                channelHandlerContext.write(slice.readSlice(iMin), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                                slice = null;
                            } else {
                                channelHandlerContext.write(slice.readRetainedSlice(iMin), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                            }
                        }
                        if (paddingBytes(iMin2) > 0) {
                            channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(iMin2)), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                        }
                        if (i4 != 0) {
                        }
                    }
                }
                return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
            } catch (Throwable th5) {
                th = th5;
                referenceCounted = referenceCountedBuffer;
            }
        } catch (Throwable th6) {
            th = th6;
            referenceCounted = null;
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeFrame(ChannelHandlerContext channelHandlerContext, byte b, int i, Http2Flags http2Flags, ByteBuf byteBuf, ChannelPromise channelPromise) {
        Http2CodecUtil$SimpleChannelPromiseAggregator http2CodecUtil$SimpleChannelPromiseAggregator = new Http2CodecUtil$SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        try {
            verifyStreamOrConnectionId(i, STREAM_ID);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(9);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, byteBuf.readableBytes(), b, http2Flags, i);
            channelHandlerContext.write(byteBufBuffer, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
            try {
                channelHandlerContext.write(byteBuf, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
            } catch (Throwable th) {
                http2CodecUtil$SimpleChannelPromiseAggregator.setFailure(th);
            }
            return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th2) {
            try {
                byteBuf.release();
                return http2CodecUtil$SimpleChannelPromiseAggregator;
            } finally {
                http2CodecUtil$SimpleChannelPromiseAggregator.setFailure(th2);
                http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
            }
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeGoAway(ChannelHandlerContext channelHandlerContext, int i, long j, ByteBuf byteBuf, ChannelPromise channelPromise) {
        Http2CodecUtil$SimpleChannelPromiseAggregator http2CodecUtil$SimpleChannelPromiseAggregator = new Http2CodecUtil$SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        try {
            verifyStreamOrConnectionId(i, "Last Stream ID");
            verifyErrorCode(j);
            int i2 = byteBuf.readableBytes() + 8;
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(17);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, i2, (byte) 7, new Http2Flags(), 0);
            byteBufBuffer.writeInt(i);
            byteBufBuffer.writeInt((int) j);
            channelHandlerContext.write(byteBufBuffer, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
            try {
                channelHandlerContext.write(byteBuf, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
            } catch (Throwable th) {
                http2CodecUtil$SimpleChannelPromiseAggregator.setFailure(th);
            }
            return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th2) {
            try {
                byteBuf.release();
                return http2CodecUtil$SimpleChannelPromiseAggregator;
            } finally {
                http2CodecUtil$SimpleChannelPromiseAggregator.setFailure(th2);
                http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
            }
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, short s, boolean z, int i3, boolean z2, ChannelPromise channelPromise) {
        return writeHeadersInternal(channelHandlerContext, i, http2Headers, i3, z2, true, i2, s, z, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePing(ChannelHandlerContext channelHandlerContext, boolean z, long j, ChannelPromise channelPromise) {
        Http2Flags http2FlagsAck;
        if (z) {
            http2FlagsAck = new Http2Flags();
            http2FlagsAck = http2FlagsAck.ack(true);
        } else {
            http2FlagsAck = new Http2Flags();
        }
        ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(17);
        Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 8, (byte) 6, http2FlagsAck, 0);
        byteBufBuffer.writeLong(j);
        return channelHandlerContext.write(byteBufBuffer, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePriority(ChannelHandlerContext channelHandlerContext, int i, int i2, short s, boolean z, ChannelPromise channelPromise) {
        try {
            verifyStreamId(i, STREAM_ID);
            verifyStreamOrConnectionId(i2, STREAM_DEPENDENCY);
            verifyWeight(s);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(14);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 5, (byte) 2, new Http2Flags(), i);
            if (z) {
                i2 = (int) (((long) i2) | 2147483648L);
            }
            byteBufBuffer.writeInt(i2);
            byteBufBuffer.writeByte(s - 1);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writePushPromise(ChannelHandlerContext channelHandlerContext, int i, int i2, Http2Headers http2Headers, int i3, ChannelPromise channelPromise) {
        Http2CodecUtil$SimpleChannelPromiseAggregator http2CodecUtil$SimpleChannelPromiseAggregator = new Http2CodecUtil$SimpleChannelPromiseAggregator(channelPromise, channelHandlerContext.channel(), channelHandlerContext.executor());
        ByteBuf byteBufBuffer = null;
        try {
            try {
                verifyStreamId(i, STREAM_ID);
                verifyStreamId(i2, "Promised Stream ID");
                Http2CodecUtil.verifyPadding(i3);
                byteBufBuffer = channelHandlerContext.alloc().buffer();
                this.headersEncoder.encodeHeaders(i, http2Headers, byteBufBuffer);
                Http2Flags http2FlagsPaddingPresent = new Http2Flags().paddingPresent(i3 > 0);
                int i4 = i3 + 4;
                ByteBuf retainedSlice = byteBufBuffer.readRetainedSlice(Math.min(byteBufBuffer.readableBytes(), this.maxFrameSize - i4));
                http2FlagsPaddingPresent.endOfHeaders(true ^ byteBufBuffer.isReadable());
                int i5 = retainedSlice.readableBytes() + i4;
                ByteBuf byteBufBuffer2 = channelHandlerContext.alloc().buffer(14);
                Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer2, i5, (byte) 5, http2FlagsPaddingPresent, i);
                writePaddingLength(byteBufBuffer2, i3);
                byteBufBuffer2.writeInt(i2);
                channelHandlerContext.write(byteBufBuffer2, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                channelHandlerContext.write(retainedSlice, http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                if (paddingBytes(i3) > 0) {
                    channelHandlerContext.write(ZERO_BUFFER.slice(0, paddingBytes(i3)), http2CodecUtil$SimpleChannelPromiseAggregator.newPromise());
                }
                if (!http2FlagsPaddingPresent.endOfHeaders()) {
                    writeContinuationFrames(channelHandlerContext, i, byteBufBuffer, http2CodecUtil$SimpleChannelPromiseAggregator);
                }
            } catch (Throwable th) {
                if (byteBufBuffer != null) {
                    byteBufBuffer.release();
                }
                throw th;
            }
        } catch (Http2Exception e) {
            http2CodecUtil$SimpleChannelPromiseAggregator.setFailure((Throwable) e);
            if (byteBufBuffer != null) {
            }
            return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
        } catch (Throwable th2) {
            http2CodecUtil$SimpleChannelPromiseAggregator.setFailure(th2);
            http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
            PlatformDependent.throwException(th2);
            if (byteBufBuffer != null) {
            }
            return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
        }
        byteBufBuffer.release();
        return http2CodecUtil$SimpleChannelPromiseAggregator.doneAllocatingPromises();
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeRstStream(ChannelHandlerContext channelHandlerContext, int i, long j, ChannelPromise channelPromise) {
        try {
            verifyStreamId(i, STREAM_ID);
            verifyErrorCode(j);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(13);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 4, (byte) 3, new Http2Flags(), i);
            byteBufBuffer.writeInt((int) j);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeSettings(ChannelHandlerContext channelHandlerContext, Http2Settings http2Settings, ChannelPromise channelPromise) {
        try {
            ObjectUtil.checkNotNull(http2Settings, "settings");
            int size = http2Settings.size() * 6;
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(size + 9);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, size, (byte) 4, new Http2Flags(), 0);
            for (CharObjectMap$PrimitiveEntry<Long> charObjectMap$PrimitiveEntry : http2Settings.entries()) {
                byteBufBuffer.writeChar(charObjectMap$PrimitiveEntry.key());
                byteBufBuffer.writeInt(charObjectMap$PrimitiveEntry.value().intValue());
            }
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeSettingsAck(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        try {
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(9);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 0, (byte) 4, new Http2Flags().ack(true), 0);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeWindowUpdate(ChannelHandlerContext channelHandlerContext, int i, int i2, ChannelPromise channelPromise) {
        try {
            verifyStreamOrConnectionId(i, STREAM_ID);
            verifyWindowSizeIncrement(i2);
            ByteBuf byteBufBuffer = channelHandlerContext.alloc().buffer(13);
            Http2CodecUtil.writeFrameHeaderInternal(byteBufBuffer, 4, (byte) 8, new Http2Flags(), i);
            byteBufBuffer.writeInt(i2);
            return channelHandlerContext.write(byteBufBuffer, channelPromise);
        } catch (Throwable th) {
            return channelPromise.setFailure(th);
        }
    }

    public DefaultHttp2FrameWriter(Http2HeadersEncoder$SensitivityDetector http2HeadersEncoder$SensitivityDetector) {
        this(new DefaultHttp2HeadersEncoder(http2HeadersEncoder$SensitivityDetector));
    }

    public DefaultHttp2FrameWriter(Http2HeadersEncoder$SensitivityDetector http2HeadersEncoder$SensitivityDetector, boolean z) {
        this(new DefaultHttp2HeadersEncoder(http2HeadersEncoder$SensitivityDetector, z));
    }

    public DefaultHttp2FrameWriter() {
        this(new DefaultHttp2HeadersEncoder());
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, boolean z, ChannelPromise channelPromise) {
        return writeHeadersInternal(channelHandlerContext, i, http2Headers, i2, z, false, 0, (short) 0, false, channelPromise);
    }

    @Override // io.netty.handler.codec.http2.Http2FrameSizePolicy
    public int maxFrameSize() {
        return this.maxFrameSize;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter
    public Http2FrameWriter$Configuration configuration() {
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameWriter$Configuration
    public Http2FrameSizePolicy frameSizePolicy() {
        return this;
    }
}

package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class StreamBufferingEncoder extends DecoratingHttp2ConnectionEncoder {
    private boolean closed;
    private StreamBufferingEncoder$GoAwayDetail goAwayDetail;
    private int maxConcurrentStreams;
    private final TreeMap<Integer, StreamBufferingEncoder$PendingStream> pendingStreams;

    public StreamBufferingEncoder(Http2ConnectionEncoder http2ConnectionEncoder, int i) {
        super(http2ConnectionEncoder);
        this.pendingStreams = new TreeMap<>();
        this.maxConcurrentStreams = i;
        connection().addListener(new StreamBufferingEncoder$1(this));
    }

    public static /* synthetic */ StreamBufferingEncoder$GoAwayDetail access$300(StreamBufferingEncoder streamBufferingEncoder) {
        return streamBufferingEncoder.goAwayDetail;
    }

    public static /* synthetic */ StreamBufferingEncoder$GoAwayDetail access$302(StreamBufferingEncoder streamBufferingEncoder, StreamBufferingEncoder$GoAwayDetail streamBufferingEncoder$GoAwayDetail) {
        streamBufferingEncoder.goAwayDetail = streamBufferingEncoder$GoAwayDetail;
        return streamBufferingEncoder$GoAwayDetail;
    }

    public static /* synthetic */ void access$400(StreamBufferingEncoder streamBufferingEncoder, StreamBufferingEncoder$GoAwayDetail streamBufferingEncoder$GoAwayDetail) {
        streamBufferingEncoder.cancelGoAwayStreams(streamBufferingEncoder$GoAwayDetail);
    }

    public static /* synthetic */ void access$500(StreamBufferingEncoder streamBufferingEncoder) {
        streamBufferingEncoder.tryCreatePendingStreams();
    }

    private boolean canCreateStream() {
        return connection().local().numActiveStreams() < this.maxConcurrentStreams;
    }

    private void cancelGoAwayStreams(StreamBufferingEncoder$GoAwayDetail streamBufferingEncoder$GoAwayDetail) {
        Iterator<StreamBufferingEncoder$PendingStream> it = this.pendingStreams.values().iterator();
        StreamBufferingEncoder$Http2GoAwayException streamBufferingEncoder$Http2GoAwayException = new StreamBufferingEncoder$Http2GoAwayException(streamBufferingEncoder$GoAwayDetail);
        while (it.hasNext()) {
            StreamBufferingEncoder$PendingStream next = it.next();
            if (next.streamId > StreamBufferingEncoder$GoAwayDetail.access$000(streamBufferingEncoder$GoAwayDetail)) {
                it.remove();
                next.close(streamBufferingEncoder$Http2GoAwayException);
            }
        }
    }

    private boolean isExistingStream(int i) {
        return i <= connection().local().lastStreamCreated();
    }

    private void tryCreatePendingStreams() {
        while (!this.pendingStreams.isEmpty() && canCreateStream()) {
            StreamBufferingEncoder$PendingStream value = this.pendingStreams.pollFirstEntry().getValue();
            try {
                value.sendFrames();
            } catch (Throwable th) {
                value.close(th);
            }
        }
    }

    @Override // io.netty.handler.codec.http2.DecoratingHttp2FrameWriter, io.netty.handler.codec.http2.Http2FrameWriter, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            if (!this.closed) {
                this.closed = true;
                StreamBufferingEncoder$Http2ChannelClosedException streamBufferingEncoder$Http2ChannelClosedException = new StreamBufferingEncoder$Http2ChannelClosedException();
                while (!this.pendingStreams.isEmpty()) {
                    this.pendingStreams.pollFirstEntry().getValue().close(streamBufferingEncoder$Http2ChannelClosedException);
                }
            }
        } finally {
            super.close();
        }
    }

    public int numBufferedStreams() {
        return this.pendingStreams.size();
    }

    @Override // io.netty.handler.codec.http2.DecoratingHttp2ConnectionEncoder, io.netty.handler.codec.http2.Http2ConnectionEncoder
    public void remoteSettings(Http2Settings http2Settings) throws Http2Exception {
        super.remoteSettings(http2Settings);
        this.maxConcurrentStreams = connection().local().maxActiveStreams();
        tryCreatePendingStreams();
    }

    @Override // io.netty.handler.codec.http2.DecoratingHttp2FrameWriter, io.netty.handler.codec.http2.Http2DataWriter
    public ChannelFuture writeData(ChannelHandlerContext channelHandlerContext, int i, ByteBuf byteBuf, int i2, boolean z, ChannelPromise channelPromise) {
        if (isExistingStream(i)) {
            return super.writeData(channelHandlerContext, i, byteBuf, i2, z, channelPromise);
        }
        StreamBufferingEncoder$PendingStream streamBufferingEncoder$PendingStream = this.pendingStreams.get(Integer.valueOf(i));
        if (streamBufferingEncoder$PendingStream != null) {
            streamBufferingEncoder$PendingStream.frames.add(new StreamBufferingEncoder$DataFrame(this, byteBuf, i2, z, channelPromise));
            return channelPromise;
        }
        ReferenceCountUtil.safeRelease(byteBuf);
        channelPromise.setFailure(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream does not exist %d", Integer.valueOf(i)));
        return channelPromise;
    }

    @Override // io.netty.handler.codec.http2.DecoratingHttp2FrameWriter, io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, short s, boolean z, int i3, boolean z2, ChannelPromise channelPromise) {
        if (this.closed) {
            return channelPromise.setFailure(new StreamBufferingEncoder$Http2ChannelClosedException());
        }
        if (isExistingStream(i) || canCreateStream()) {
            return super.writeHeaders(channelHandlerContext, i, http2Headers, i2, s, z, i3, z2, channelPromise);
        }
        if (this.goAwayDetail != null) {
            return channelPromise.setFailure(new StreamBufferingEncoder$Http2GoAwayException(this.goAwayDetail));
        }
        StreamBufferingEncoder$PendingStream streamBufferingEncoder$PendingStream = this.pendingStreams.get(Integer.valueOf(i));
        if (streamBufferingEncoder$PendingStream == null) {
            streamBufferingEncoder$PendingStream = new StreamBufferingEncoder$PendingStream(channelHandlerContext, i);
            this.pendingStreams.put(Integer.valueOf(i), streamBufferingEncoder$PendingStream);
        }
        streamBufferingEncoder$PendingStream.frames.add(new StreamBufferingEncoder$HeadersFrame(this, http2Headers, i2, s, z, i3, z2, channelPromise));
        return channelPromise;
    }

    @Override // io.netty.handler.codec.http2.DecoratingHttp2FrameWriter, io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeRstStream(ChannelHandlerContext channelHandlerContext, int i, long j, ChannelPromise channelPromise) {
        if (isExistingStream(i)) {
            return super.writeRstStream(channelHandlerContext, i, j, channelPromise);
        }
        StreamBufferingEncoder$PendingStream streamBufferingEncoder$PendingStreamRemove = this.pendingStreams.remove(Integer.valueOf(i));
        if (streamBufferingEncoder$PendingStreamRemove == null) {
            channelPromise.setFailure(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Stream does not exist %d", Integer.valueOf(i)));
            return channelPromise;
        }
        streamBufferingEncoder$PendingStreamRemove.close(null);
        channelPromise.setSuccess();
        return channelPromise;
    }

    public StreamBufferingEncoder(Http2ConnectionEncoder http2ConnectionEncoder) {
        this(http2ConnectionEncoder, 100);
    }

    @Override // io.netty.handler.codec.http2.DecoratingHttp2FrameWriter, io.netty.handler.codec.http2.Http2FrameWriter
    public ChannelFuture writeHeaders(ChannelHandlerContext channelHandlerContext, int i, Http2Headers http2Headers, int i2, boolean z, ChannelPromise channelPromise) {
        return writeHeaders(channelHandlerContext, i, http2Headers, 0, (short) 16, false, i2, z, channelPromise);
    }
}

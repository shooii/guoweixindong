package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@Deprecated
public interface RecvByteBufAllocator$Handle {
    ByteBuf allocate(ByteBufAllocator byteBufAllocator);

    int attemptedBytesRead();

    void attemptedBytesRead(int i);

    boolean continueReading();

    int guess();

    void incMessagesRead(int i);

    int lastBytesRead();

    void lastBytesRead(int i);

    void readComplete();

    void reset(ChannelConfig channelConfig);
}

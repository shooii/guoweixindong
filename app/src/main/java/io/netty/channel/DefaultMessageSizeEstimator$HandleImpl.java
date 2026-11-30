package io.netty.channel;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class DefaultMessageSizeEstimator$HandleImpl implements MessageSizeEstimator$Handle {
    private final int unknownSize;

    private DefaultMessageSizeEstimator$HandleImpl(int i) {
        this.unknownSize = i;
    }

    @Override // io.netty.channel.MessageSizeEstimator$Handle
    public int size(Object obj) {
        if (obj instanceof ByteBuf) {
            return ((ByteBuf) obj).readableBytes();
        }
        if (obj instanceof ByteBufHolder) {
            return ((ByteBufHolder) obj).content().readableBytes();
        }
        if (obj instanceof FileRegion) {
            return 0;
        }
        return this.unknownSize;
    }

    public /* synthetic */ DefaultMessageSizeEstimator$HandleImpl(int i, DefaultMessageSizeEstimator$1 defaultMessageSizeEstimator$1) {
        this(i);
    }
}

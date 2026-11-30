package io.netty.channel;

import com.umeng.analytics.pro.bc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ServerChannelRecvByteBufAllocator$1 extends DefaultMaxMessagesRecvByteBufAllocator$MaxMessageHandle {
    final /* synthetic */ ServerChannelRecvByteBufAllocator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServerChannelRecvByteBufAllocator$1(ServerChannelRecvByteBufAllocator serverChannelRecvByteBufAllocator) {
        super(serverChannelRecvByteBufAllocator);
        this.this$0 = serverChannelRecvByteBufAllocator;
    }

    @Override // io.netty.channel.RecvByteBufAllocator$Handle
    public int guess() {
        return bc.d;
    }
}

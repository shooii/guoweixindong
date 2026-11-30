package io.netty.handler.codec.http2;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractHttp2StreamChannel$Http2ChannelUnsafe$2 implements Runnable {
    final /* synthetic */ AbstractHttp2StreamChannel$Http2ChannelUnsafe this$1;
    final /* synthetic */ boolean val$fireChannelInactive;
    final /* synthetic */ ChannelPromise val$promise;

    public AbstractHttp2StreamChannel$Http2ChannelUnsafe$2(AbstractHttp2StreamChannel$Http2ChannelUnsafe abstractHttp2StreamChannel$Http2ChannelUnsafe, boolean z, ChannelPromise channelPromise) {
        this.this$1 = abstractHttp2StreamChannel$Http2ChannelUnsafe;
        this.val$fireChannelInactive = z;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.val$fireChannelInactive) {
            AbstractHttp2StreamChannel.access$1000(this.this$1.this$0).fireChannelInactive();
        }
        if (AbstractHttp2StreamChannel.access$400(this.this$1.this$0)) {
            AbstractHttp2StreamChannel.access$402(this.this$1.this$0, false);
            AbstractHttp2StreamChannel.access$1000(this.this$1.this$0).fireChannelUnregistered();
        }
        AbstractHttp2StreamChannel$Http2ChannelUnsafe.access$1100(this.this$1, this.val$promise);
    }
}

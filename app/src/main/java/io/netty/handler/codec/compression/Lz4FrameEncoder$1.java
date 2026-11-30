package io.netty.handler.codec.compression;

import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.PromiseNotifier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Lz4FrameEncoder$1 implements Runnable {
    final /* synthetic */ Lz4FrameEncoder this$0;
    final /* synthetic */ ChannelPromise val$promise;

    public Lz4FrameEncoder$1(Lz4FrameEncoder lz4FrameEncoder, ChannelPromise channelPromise) {
        this.this$0 = lz4FrameEncoder;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        Lz4FrameEncoder lz4FrameEncoder = this.this$0;
        PromiseNotifier.cascade(Lz4FrameEncoder.access$100(lz4FrameEncoder, Lz4FrameEncoder.access$000(lz4FrameEncoder), this.val$promise), this.val$promise);
    }
}

package io.netty.handler.codec.compression;

import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.PromiseNotifier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JZlibEncoder$1 implements Runnable {
    final /* synthetic */ JZlibEncoder this$0;
    final /* synthetic */ ChannelPromise val$p;
    final /* synthetic */ ChannelPromise val$promise;

    public JZlibEncoder$1(JZlibEncoder jZlibEncoder, ChannelPromise channelPromise, ChannelPromise channelPromise2) {
        this.this$0 = jZlibEncoder;
        this.val$p = channelPromise;
        this.val$promise = channelPromise2;
    }

    @Override // java.lang.Runnable
    public void run() {
        JZlibEncoder jZlibEncoder = this.this$0;
        PromiseNotifier.cascade(JZlibEncoder.access$100(jZlibEncoder, JZlibEncoder.access$000(jZlibEncoder), this.val$p), this.val$promise);
    }
}

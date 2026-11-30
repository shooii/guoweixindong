package io.netty.handler.codec.compression;

import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.PromiseNotifier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class JdkZlibEncoder$1 implements Runnable {
    final /* synthetic */ JdkZlibEncoder this$0;
    final /* synthetic */ ChannelPromise val$p;
    final /* synthetic */ ChannelPromise val$promise;

    public JdkZlibEncoder$1(JdkZlibEncoder jdkZlibEncoder, ChannelPromise channelPromise, ChannelPromise channelPromise2) {
        this.this$0 = jdkZlibEncoder;
        this.val$p = channelPromise;
        this.val$promise = channelPromise2;
    }

    @Override // java.lang.Runnable
    public void run() {
        JdkZlibEncoder jdkZlibEncoder = this.this$0;
        PromiseNotifier.cascade(JdkZlibEncoder.access$100(jdkZlibEncoder, JdkZlibEncoder.access$000(jdkZlibEncoder), this.val$p), this.val$promise);
    }
}

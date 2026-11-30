package io.netty.handler.codec.compression;

import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.PromiseNotifier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Bzip2Encoder$1 implements Runnable {
    final /* synthetic */ Bzip2Encoder this$0;
    final /* synthetic */ ChannelPromise val$promise;

    public Bzip2Encoder$1(Bzip2Encoder bzip2Encoder, ChannelPromise channelPromise) {
        this.this$0 = bzip2Encoder;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bzip2Encoder bzip2Encoder = this.this$0;
        PromiseNotifier.cascade(Bzip2Encoder.access$100(bzip2Encoder, Bzip2Encoder.access$000(bzip2Encoder), this.val$promise), this.val$promise);
    }
}

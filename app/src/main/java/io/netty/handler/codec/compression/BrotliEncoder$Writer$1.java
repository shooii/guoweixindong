package io.netty.handler.codec.compression;

import io.netty.channel.ChannelPromise;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BrotliEncoder$Writer$1 implements Runnable {
    final /* synthetic */ BrotliEncoder$Writer this$0;
    final /* synthetic */ ChannelPromise val$promise;

    public BrotliEncoder$Writer$1(BrotliEncoder$Writer brotliEncoder$Writer, ChannelPromise channelPromise) {
        this.this$0 = brotliEncoder$Writer;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.this$0.finish(this.val$promise);
        } catch (IOException e) {
            this.val$promise.setFailure(new IllegalStateException("Failed to finish encoding", e));
        }
    }
}

package io.netty.handler.ssl;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$1 implements Runnable {
    final /* synthetic */ SslHandler this$0;
    final /* synthetic */ ChannelPromise val$promise;

    public SslHandler$1(SslHandler sslHandler, ChannelPromise channelPromise) {
        this.this$0 = sslHandler;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        SslHandler.access$500(this.this$0, this.val$promise);
    }
}

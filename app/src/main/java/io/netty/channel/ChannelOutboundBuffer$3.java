package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ChannelOutboundBuffer$3 implements Runnable {
    final /* synthetic */ ChannelOutboundBuffer this$0;
    final /* synthetic */ boolean val$allowChannelOpen;
    final /* synthetic */ Throwable val$cause;

    public ChannelOutboundBuffer$3(ChannelOutboundBuffer channelOutboundBuffer, Throwable th, boolean z) {
        this.this$0 = channelOutboundBuffer;
        this.val$cause = th;
        this.val$allowChannelOpen = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.this$0.close(this.val$cause, this.val$allowChannelOpen);
    }
}

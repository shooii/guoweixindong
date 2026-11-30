package io.netty.channel.local;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalChannel$5 implements Runnable {
    final /* synthetic */ LocalChannel this$0;
    final /* synthetic */ LocalChannel val$peer;

    public LocalChannel$5(LocalChannel localChannel, LocalChannel localChannel2) {
        this.this$0 = localChannel;
        this.val$peer = localChannel2;
    }

    @Override // java.lang.Runnable
    public void run() {
        LocalChannel.access$400(this.this$0, this.val$peer);
    }
}

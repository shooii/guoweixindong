package io.netty.channel.local;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalChannel$4 implements Runnable {
    final /* synthetic */ LocalChannel this$0;
    final /* synthetic */ LocalChannel val$peer;
    final /* synthetic */ boolean val$peerIsActive;

    public LocalChannel$4(LocalChannel localChannel, LocalChannel localChannel2, boolean z) {
        this.this$0 = localChannel;
        this.val$peer = localChannel2;
        this.val$peerIsActive = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        LocalChannel.access$300(this.val$peer, this.val$peerIsActive);
    }
}

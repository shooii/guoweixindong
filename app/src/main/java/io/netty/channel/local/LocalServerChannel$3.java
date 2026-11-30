package io.netty.channel.local;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalServerChannel$3 implements Runnable {
    final /* synthetic */ LocalServerChannel this$0;
    final /* synthetic */ LocalChannel val$child;

    public LocalServerChannel$3(LocalServerChannel localServerChannel, LocalChannel localChannel) {
        this.this$0 = localServerChannel;
        this.val$child = localChannel;
    }

    @Override // java.lang.Runnable
    public void run() {
        LocalServerChannel.access$000(this.this$0, this.val$child);
    }
}

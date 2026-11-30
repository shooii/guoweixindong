package io.netty.channel.local;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LocalChannel$2 implements Runnable {
    final /* synthetic */ LocalChannel this$0;

    public LocalChannel$2(LocalChannel localChannel) {
        this.this$0 = localChannel;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.this$0.unsafe().close(this.this$0.unsafe().voidPromise());
    }
}

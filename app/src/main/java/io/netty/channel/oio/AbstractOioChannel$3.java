package io.netty.channel.oio;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractOioChannel$3 implements Runnable {
    final /* synthetic */ AbstractOioChannel this$0;
    final /* synthetic */ boolean val$readPending;

    public AbstractOioChannel$3(AbstractOioChannel abstractOioChannel, boolean z) {
        this.this$0 = abstractOioChannel;
        this.val$readPending = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.this$0.readPending = this.val$readPending;
    }
}

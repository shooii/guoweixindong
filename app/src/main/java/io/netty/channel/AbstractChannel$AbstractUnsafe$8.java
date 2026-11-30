package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannel$AbstractUnsafe$8 implements Runnable {
    final /* synthetic */ AbstractChannel$AbstractUnsafe this$1;
    final /* synthetic */ Exception val$e;

    public AbstractChannel$AbstractUnsafe$8(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe, Exception exc) {
        this.this$1 = abstractChannel$AbstractUnsafe;
        this.val$e = exc;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractChannel.access$500(this.this$1.this$0).m116fireExceptionCaught((Throwable) this.val$e);
    }
}

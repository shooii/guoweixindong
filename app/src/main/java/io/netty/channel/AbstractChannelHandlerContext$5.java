package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannelHandlerContext$5 implements Runnable {
    final /* synthetic */ Throwable val$cause;
    final /* synthetic */ AbstractChannelHandlerContext val$next;

    public AbstractChannelHandlerContext$5(AbstractChannelHandlerContext abstractChannelHandlerContext, Throwable th) {
        this.val$next = abstractChannelHandlerContext;
        this.val$cause = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractChannelHandlerContext.access$400(this.val$next, this.val$cause);
    }
}

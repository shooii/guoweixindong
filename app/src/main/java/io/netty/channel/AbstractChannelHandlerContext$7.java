package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannelHandlerContext$7 implements Runnable {
    final /* synthetic */ Object val$m;
    final /* synthetic */ AbstractChannelHandlerContext val$next;

    public AbstractChannelHandlerContext$7(AbstractChannelHandlerContext abstractChannelHandlerContext, Object obj) {
        this.val$next = abstractChannelHandlerContext;
        this.val$m = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractChannelHandlerContext.access$600(this.val$next, this.val$m);
    }
}

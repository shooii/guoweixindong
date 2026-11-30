package io.netty.channel.nio;

import java.nio.channels.SelectableChannel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NioEventLoop$5 implements Runnable {
    final /* synthetic */ NioEventLoop this$0;
    final /* synthetic */ SelectableChannel val$ch;
    final /* synthetic */ int val$interestOps;
    final /* synthetic */ NioTask val$task;

    public NioEventLoop$5(NioEventLoop nioEventLoop, SelectableChannel selectableChannel, int i, NioTask nioTask) {
        this.this$0 = nioEventLoop;
        this.val$ch = selectableChannel;
        this.val$interestOps = i;
        this.val$task = nioTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        NioEventLoop.access$000(this.this$0, this.val$ch, this.val$interestOps, this.val$task);
    }
}

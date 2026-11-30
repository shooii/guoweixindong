package io.netty.channel.epoll;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractEpollStreamChannel$SpliceOutTask {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final boolean autoRead;
    private final AbstractEpollStreamChannel ch;
    private int len;
    final /* synthetic */ AbstractEpollStreamChannel this$0;

    public AbstractEpollStreamChannel$SpliceOutTask(AbstractEpollStreamChannel abstractEpollStreamChannel, AbstractEpollStreamChannel abstractEpollStreamChannel2, int i, boolean z) {
        this.this$0 = abstractEpollStreamChannel;
        this.ch = abstractEpollStreamChannel2;
        this.len = i;
        this.autoRead = z;
    }

    public boolean spliceOut() throws Exception {
        try {
            int iSplice = this.len - Native.splice(AbstractEpollStreamChannel.access$600(this.ch).intValue(), -1L, this.ch.socket.intValue(), -1L, this.len);
            this.len = iSplice;
            if (iSplice != 0) {
                return false;
            }
            if (this.autoRead) {
                this.this$0.mo155config().setAutoRead(true);
            }
            return true;
        } catch (IOException e) {
            if (this.autoRead) {
                this.this$0.mo155config().setAutoRead(true);
            }
            throw e;
        }
    }
}

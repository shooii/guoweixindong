package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AbstractChannelHandlerContext$Tasks {
    private final AbstractChannelHandlerContext next;
    private final Runnable invokeChannelReadCompleteTask = new AbstractChannelHandlerContext$Tasks$1(this);
    private final Runnable invokeReadTask = new AbstractChannelHandlerContext$Tasks$2(this);
    private final Runnable invokeChannelWritableStateChangedTask = new AbstractChannelHandlerContext$Tasks$3(this);
    private final Runnable invokeFlushTask = new AbstractChannelHandlerContext$Tasks$4(this);

    public AbstractChannelHandlerContext$Tasks(AbstractChannelHandlerContext abstractChannelHandlerContext) {
        this.next = abstractChannelHandlerContext;
    }

    public static /* synthetic */ Runnable access$1400(AbstractChannelHandlerContext$Tasks abstractChannelHandlerContext$Tasks) {
        return abstractChannelHandlerContext$Tasks.invokeReadTask;
    }

    public static /* synthetic */ Runnable access$1500(AbstractChannelHandlerContext$Tasks abstractChannelHandlerContext$Tasks) {
        return abstractChannelHandlerContext$Tasks.invokeFlushTask;
    }

    public static /* synthetic */ AbstractChannelHandlerContext access$1800(AbstractChannelHandlerContext$Tasks abstractChannelHandlerContext$Tasks) {
        return abstractChannelHandlerContext$Tasks.next;
    }

    public static /* synthetic */ Runnable access$700(AbstractChannelHandlerContext$Tasks abstractChannelHandlerContext$Tasks) {
        return abstractChannelHandlerContext$Tasks.invokeChannelReadCompleteTask;
    }

    public static /* synthetic */ Runnable access$800(AbstractChannelHandlerContext$Tasks abstractChannelHandlerContext$Tasks) {
        return abstractChannelHandlerContext$Tasks.invokeChannelWritableStateChangedTask;
    }
}

package io.netty.handler.timeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IdleStateEvent$DefaultIdleStateEvent extends IdleStateEvent {
    private final String representation;

    public IdleStateEvent$DefaultIdleStateEvent(IdleState idleState, boolean z) {
        super(idleState, z);
        StringBuilder sb = new StringBuilder("IdleStateEvent(");
        sb.append(idleState);
        sb.append(z ? ", first" : "");
        sb.append(')');
        this.representation = sb.toString();
    }

    @Override // io.netty.handler.timeout.IdleStateEvent
    public String toString() {
        return this.representation;
    }
}

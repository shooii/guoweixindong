package io.netty.channel.pool;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SimpleChannelPool$ChannelPoolFullException extends IllegalStateException {
    private SimpleChannelPool$ChannelPoolFullException() {
        super("ChannelPool full");
    }

    public /* synthetic */ SimpleChannelPool$ChannelPoolFullException(SimpleChannelPool$1 simpleChannelPool$1) {
        this();
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}

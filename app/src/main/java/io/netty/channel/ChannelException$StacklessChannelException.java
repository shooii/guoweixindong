package io.netty.channel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ChannelException$StacklessChannelException extends ChannelException {
    private static final long serialVersionUID = -6384642137753538579L;

    public ChannelException$StacklessChannelException(String str, Throwable th) {
        super(str, th);
    }

    public ChannelException$StacklessChannelException(String str, Throwable th, boolean z) {
        super(str, th, z);
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}

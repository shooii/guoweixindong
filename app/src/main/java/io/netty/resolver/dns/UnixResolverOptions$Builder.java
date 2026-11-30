package io.netty.resolver.dns;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class UnixResolverOptions$Builder {
    private int attempts;
    private int ndots;
    private int timeout;

    private UnixResolverOptions$Builder() {
        this.ndots = 1;
        this.timeout = 5;
        this.attempts = 16;
    }

    public UnixResolverOptions build() {
        return new UnixResolverOptions(this.ndots, this.timeout, this.attempts);
    }

    public void setAttempts(int i) {
        this.attempts = i;
    }

    public void setNdots(int i) {
        this.ndots = i;
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }

    public /* synthetic */ UnixResolverOptions$Builder(UnixResolverOptions$1 unixResolverOptions$1) {
        this();
    }
}

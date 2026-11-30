package io.netty.resolver.dns;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class UnixResolverOptions {
    private final int attempts;
    private final int ndots;
    private final int timeout;

    public UnixResolverOptions(int i, int i2, int i3) {
        this.ndots = i;
        this.timeout = i2;
        this.attempts = i3;
    }

    public static UnixResolverOptions$Builder newBuilder() {
        return new UnixResolverOptions$Builder(null);
    }

    public int attempts() {
        return this.attempts;
    }

    public int ndots() {
        return this.ndots;
    }

    public int timeout() {
        return this.timeout;
    }
}

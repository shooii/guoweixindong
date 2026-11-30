package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum Http2Stream$State {
    IDLE(false, false),
    RESERVED_LOCAL(false, false),
    RESERVED_REMOTE(false, false),
    OPEN(true, true),
    HALF_CLOSED_LOCAL(false, true),
    HALF_CLOSED_REMOTE(true, false),
    CLOSED(false, false);

    private final boolean localSideOpen;
    private final boolean remoteSideOpen;

    Http2Stream$State(boolean z, boolean z2) {
        this.localSideOpen = z;
        this.remoteSideOpen = z2;
    }

    public boolean localSideOpen() {
        return this.localSideOpen;
    }

    public boolean remoteSideOpen() {
        return this.remoteSideOpen;
    }
}

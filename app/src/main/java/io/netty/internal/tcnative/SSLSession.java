package io.netty.internal.tcnative;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SSLSession {
    private SSLSession() {
    }

    public static native void free(long j);

    public static native byte[] getSessionId(long j);

    public static native long getTime(long j);

    public static native long getTimeout(long j);

    public static native long setTimeout(long j, long j2);

    public static native boolean shouldBeSingleUse(long j);

    public static native boolean upRef(long j);
}

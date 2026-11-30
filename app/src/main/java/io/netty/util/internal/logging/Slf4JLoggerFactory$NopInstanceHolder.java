package io.netty.util.internal.logging;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Slf4JLoggerFactory$NopInstanceHolder {
    private static final InternalLoggerFactory INSTANCE_WITH_NOP_CHECK = new Slf4JLoggerFactory(true);

    private Slf4JLoggerFactory$NopInstanceHolder() {
    }

    public static /* synthetic */ InternalLoggerFactory access$000() {
        return INSTANCE_WITH_NOP_CHECK;
    }
}

package io.netty.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NettyRuntime {
    private static final NettyRuntime$AvailableProcessorsHolder holder = new NettyRuntime$AvailableProcessorsHolder();

    private NettyRuntime() {
    }

    public static int availableProcessors() {
        return holder.availableProcessors();
    }

    public static void setAvailableProcessors(int i) {
        holder.setAvailableProcessors(i);
    }
}

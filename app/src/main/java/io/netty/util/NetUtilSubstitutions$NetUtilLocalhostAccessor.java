package io.netty.util;

import java.net.InetAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NetUtilSubstitutions$NetUtilLocalhostAccessor {
    private NetUtilSubstitutions$NetUtilLocalhostAccessor() {
    }

    public static InetAddress get() {
        return NetUtilSubstitutions$NetUtilLocalhostLazyHolder.access$200();
    }

    public static void set(InetAddress inetAddress) {
    }
}

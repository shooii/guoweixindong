package io.netty.util;

import java.net.Inet6Address;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class NetUtilSubstitutions$NetUtilLocalhost6Accessor {
    private NetUtilSubstitutions$NetUtilLocalhost6Accessor() {
    }

    public static Inet6Address get() {
        return NetUtilSubstitutions$NetUtilLocalhost6LazyHolder.access$100();
    }

    public static void set(Inet6Address inet6Address) {
    }
}

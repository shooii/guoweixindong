package io.netty.util.internal;

import defpackage.d43;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$12 implements PrivilegedAction<InetAddress> {
    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public InetAddress run2() {
        if (PlatformDependent.javaVersion() >= 7) {
            return InetAddress.getLoopbackAddress();
        }
        try {
            return InetAddress.getByName(null);
        } catch (UnknownHostException e) {
            d43.a(e);
            return null;
        }
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ InetAddress run() {
        return run2();
    }
}

package io.netty.util.internal;

import java.net.InetSocketAddress;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$10 implements PrivilegedAction<InetSocketAddress> {
    final /* synthetic */ String val$hostname;
    final /* synthetic */ int val$port;

    public SocketUtils$10(String str, int i) {
        this.val$hostname = str;
        this.val$port = i;
    }

    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public InetSocketAddress run2() {
        return new InetSocketAddress(this.val$hostname, this.val$port);
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ InetSocketAddress run() {
        return run2();
    }
}

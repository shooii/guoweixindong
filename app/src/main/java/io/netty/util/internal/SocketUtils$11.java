package io.netty.util.internal;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.security.PrivilegedAction;
import java.util.Enumeration;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$11 implements PrivilegedAction<Enumeration<InetAddress>> {
    final /* synthetic */ NetworkInterface val$intf;

    public SocketUtils$11(NetworkInterface networkInterface) {
        this.val$intf = networkInterface;
    }

    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Enumeration<InetAddress> run2() {
        return this.val$intf.getInetAddresses();
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Enumeration<InetAddress> run() {
        return run2();
    }
}

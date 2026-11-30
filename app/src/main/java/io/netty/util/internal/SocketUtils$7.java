package io.netty.util.internal;

import java.net.ServerSocket;
import java.net.SocketAddress;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$7 implements PrivilegedAction<SocketAddress> {
    final /* synthetic */ ServerSocket val$socket;

    public SocketUtils$7(ServerSocket serverSocket) {
        this.val$socket = serverSocket;
    }

    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public SocketAddress run2() {
        return this.val$socket.getLocalSocketAddress();
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ SocketAddress run() {
        return run2();
    }
}

package io.netty.util.internal;

import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.SocketChannel;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$4 implements PrivilegedExceptionAction<Void> {
    final /* synthetic */ SocketAddress val$address;
    final /* synthetic */ SocketChannel val$socketChannel;

    public SocketUtils$4(SocketChannel socketChannel, SocketAddress socketAddress) {
        this.val$socketChannel = socketChannel;
        this.val$address = socketAddress;
    }

    @Override // java.security.PrivilegedExceptionAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Void run2() throws IOException {
        this.val$socketChannel.bind(this.val$address);
        return null;
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ Void run() throws Exception {
        return run2();
    }
}

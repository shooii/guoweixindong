package io.netty.util.internal;

import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.SocketChannel;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$3 implements PrivilegedExceptionAction<Boolean> {
    final /* synthetic */ SocketAddress val$remoteAddress;
    final /* synthetic */ SocketChannel val$socketChannel;

    public SocketUtils$3(SocketChannel socketChannel, SocketAddress socketAddress) {
        this.val$socketChannel = socketChannel;
        this.val$remoteAddress = socketAddress;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.security.PrivilegedExceptionAction
    public Boolean run() throws IOException {
        return Boolean.valueOf(this.val$socketChannel.connect(this.val$remoteAddress));
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ Boolean run() throws Exception {
        return run();
    }
}

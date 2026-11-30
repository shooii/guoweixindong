package io.netty.util.internal;

import java.io.IOException;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$5 implements PrivilegedExceptionAction<SocketChannel> {
    final /* synthetic */ ServerSocketChannel val$serverSocketChannel;

    public SocketUtils$5(ServerSocketChannel serverSocketChannel) {
        this.val$serverSocketChannel = serverSocketChannel;
    }

    @Override // java.security.PrivilegedExceptionAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public SocketChannel run2() throws IOException {
        return this.val$serverSocketChannel.accept();
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ SocketChannel run() throws Exception {
        return run2();
    }
}

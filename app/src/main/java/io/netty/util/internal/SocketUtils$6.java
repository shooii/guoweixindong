package io.netty.util.internal;

import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.DatagramChannel;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$6 implements PrivilegedExceptionAction<Void> {
    final /* synthetic */ SocketAddress val$address;
    final /* synthetic */ DatagramChannel val$networkChannel;

    public SocketUtils$6(DatagramChannel datagramChannel, SocketAddress socketAddress) {
        this.val$networkChannel = datagramChannel;
        this.val$address = socketAddress;
    }

    @Override // java.security.PrivilegedExceptionAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Void run2() throws IOException {
        this.val$networkChannel.bind(this.val$address);
        return null;
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ Void run() throws Exception {
        return run2();
    }
}

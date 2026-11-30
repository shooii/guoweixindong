package io.netty.util.internal;

import java.net.NetworkInterface;
import java.net.SocketException;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$13 implements PrivilegedExceptionAction<byte[]> {
    final /* synthetic */ NetworkInterface val$intf;

    public SocketUtils$13(NetworkInterface networkInterface) {
        this.val$intf = networkInterface;
    }

    @Override // java.security.PrivilegedExceptionAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public byte[] run2() throws SocketException {
        return this.val$intf.getHardwareAddress();
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ byte[] run() throws Exception {
        return run2();
    }
}

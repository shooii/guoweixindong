package io.netty.util.internal;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SocketUtils$9 implements PrivilegedExceptionAction<InetAddress[]> {
    final /* synthetic */ String val$hostname;

    public SocketUtils$9(String str) {
        this.val$hostname = str;
    }

    @Override // java.security.PrivilegedExceptionAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public InetAddress[] run2() throws UnknownHostException {
        return InetAddress.getAllByName(this.val$hostname);
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ InetAddress[] run() throws Exception {
        return run2();
    }
}

package io.netty.channel.nio;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NioEventLoop$2 implements PrivilegedAction<Void> {
    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Void run2() {
        System.setProperty("sun.nio.ch.bugLevel", "");
        return null;
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Void run() {
        return run2();
    }
}

package io.netty.util.internal;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SystemPropertyUtil$1 implements PrivilegedAction<String> {
    final /* synthetic */ String val$key;

    public SystemPropertyUtil$1(String str) {
        this.val$key = str;
    }

    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public String run2() {
        return System.getProperty(this.val$key);
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ String run() {
        return run2();
    }
}

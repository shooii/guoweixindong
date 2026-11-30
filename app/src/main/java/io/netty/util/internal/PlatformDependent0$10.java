package io.netty.util.internal;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent0$10 implements PrivilegedAction<ClassLoader> {
    final /* synthetic */ Class val$clazz;

    public PlatformDependent0$10(Class cls) {
        this.val$clazz = cls;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.security.PrivilegedAction
    public ClassLoader run() {
        return this.val$clazz.getClassLoader();
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ ClassLoader run() {
        return run();
    }
}

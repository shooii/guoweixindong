package io.netty.handler.ssl;

import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BouncyCastleAlpnSslUtils$1 implements PrivilegedExceptionAction<Method> {
    final /* synthetic */ Class val$testBCApplicationProtocolSelector;

    public BouncyCastleAlpnSslUtils$1(Class cls) {
        this.val$testBCApplicationProtocolSelector = cls;
    }

    @Override // java.security.PrivilegedExceptionAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Method run2() throws Exception {
        return this.val$testBCApplicationProtocolSelector.getMethod("select", Object.class, List.class);
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ Method run() throws Exception {
        return run2();
    }
}

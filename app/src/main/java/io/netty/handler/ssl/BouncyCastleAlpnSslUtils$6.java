package io.netty.handler.ssl;

import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BouncyCastleAlpnSslUtils$6 implements PrivilegedExceptionAction<Method> {
    final /* synthetic */ Class val$testBCApplicationProtocolSelector;
    final /* synthetic */ Class val$testBCSslEngine;

    public BouncyCastleAlpnSslUtils$6(Class cls, Class cls2) {
        this.val$testBCSslEngine = cls;
        this.val$testBCApplicationProtocolSelector = cls2;
    }

    @Override // java.security.PrivilegedExceptionAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Method run2() throws Exception {
        return this.val$testBCSslEngine.getMethod("setBCHandshakeApplicationProtocolSelector", this.val$testBCApplicationProtocolSelector);
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ Method run() throws Exception {
        return run2();
    }
}

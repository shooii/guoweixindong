package io.netty.handler.ssl;

import java.lang.reflect.Method;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BouncyCastleAlpnSslUtils$3 implements PrivilegedExceptionAction<Method> {
    final /* synthetic */ Class val$testBCSslParameters;

    public BouncyCastleAlpnSslUtils$3(Class cls) {
        this.val$testBCSslParameters = cls;
    }

    @Override // java.security.PrivilegedExceptionAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Method run2() throws Exception {
        return this.val$testBCSslParameters.getMethod("setApplicationProtocols", String[].class);
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ Method run() throws Exception {
        return run2();
    }
}

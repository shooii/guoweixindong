package io.netty.handler.ssl.util;

import io.netty.util.concurrent.FastThreadLocal;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SimpleKeyManagerFactory$2 extends FastThreadLocal<SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.util.concurrent.FastThreadLocal
    public SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi initialValue() {
        return new SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi(null);
    }

    @Override // io.netty.util.concurrent.FastThreadLocal
    public /* bridge */ /* synthetic */ SimpleKeyManagerFactory$SimpleKeyManagerFactorySpi initialValue() throws Exception {
        return initialValue();
    }
}

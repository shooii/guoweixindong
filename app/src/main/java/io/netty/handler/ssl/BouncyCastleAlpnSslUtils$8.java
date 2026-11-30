package io.netty.handler.ssl;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLEngine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BouncyCastleAlpnSslUtils$8 implements InvocationHandler {
    final /* synthetic */ BiFunction val$selector;

    public BouncyCastleAlpnSslUtils$8(BiFunction biFunction) {
        this.val$selector = biFunction;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        if (!method.getName().equals("select")) {
            throw new UnsupportedOperationException(String.format("Method '%s' not supported.", method.getName()));
        }
        try {
            return this.val$selector.apply((SSLEngine) objArr[0], (List) objArr[1]);
        } catch (ClassCastException e) {
            uy4.a("BCApplicationProtocolSelector select method parameter of invalid type.", e);
            return null;
        }
    }
}

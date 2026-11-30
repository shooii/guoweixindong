package io.netty.handler.ssl;

import java.util.List;
import java.util.function.BiFunction;
import javax.net.ssl.SSLEngine;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class BouncyCastleAlpnSslUtils$9 implements BiFunction<SSLEngine, List<String>, String> {
    final /* synthetic */ Object val$selector;

    public BouncyCastleAlpnSslUtils$9(Object obj) {
        this.val$selector = obj;
    }

    /* JADX INFO: renamed from: apply, reason: avoid collision after fix types in other method */
    public String apply2(SSLEngine sSLEngine, List<String> list) {
        try {
            return (String) BouncyCastleAlpnSslUtils.access$000().invoke(this.val$selector, sSLEngine, list);
        } catch (Exception e) {
            uy4.a("Could not call getHandshakeApplicationProtocolSelector", e);
            return null;
        }
    }

    @Override // java.util.function.BiFunction
    public /* bridge */ /* synthetic */ String apply(SSLEngine sSLEngine, List<String> list) {
        return apply2(sSLEngine, list);
    }
}

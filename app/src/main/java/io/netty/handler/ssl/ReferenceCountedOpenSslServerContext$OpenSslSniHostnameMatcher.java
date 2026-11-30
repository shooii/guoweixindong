package io.netty.handler.ssl;

import io.netty.internal.tcnative.SniHostNameMatcher;
import io.netty.util.CharsetUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher implements SniHostNameMatcher {
    private final OpenSslEngineMap engineMap;

    public ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher(OpenSslEngineMap openSslEngineMap) {
        this.engineMap = openSslEngineMap;
    }

    @Override // io.netty.internal.tcnative.SniHostNameMatcher
    public boolean match(long j, String str) {
        ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine = this.engineMap.get(j);
        if (referenceCountedOpenSslEngine != null) {
            return referenceCountedOpenSslEngine.checkSniHostnameMatch(str.getBytes(CharsetUtil.UTF_8));
        }
        ReferenceCountedOpenSslServerContext.access$000().warn("No ReferenceCountedOpenSslEngine found for SSL pointer: {}", Long.valueOf(j));
        return false;
    }
}

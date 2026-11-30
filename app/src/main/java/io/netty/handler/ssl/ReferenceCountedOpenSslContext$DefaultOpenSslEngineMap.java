package io.netty.handler.ssl;

import io.netty.util.internal.PlatformDependent;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ReferenceCountedOpenSslContext$DefaultOpenSslEngineMap implements OpenSslEngineMap {
    private final Map<Long, ReferenceCountedOpenSslEngine> engines;

    private ReferenceCountedOpenSslContext$DefaultOpenSslEngineMap() {
        this.engines = PlatformDependent.newConcurrentHashMap();
    }

    @Override // io.netty.handler.ssl.OpenSslEngineMap
    public void add(ReferenceCountedOpenSslEngine referenceCountedOpenSslEngine) {
        this.engines.put(Long.valueOf(referenceCountedOpenSslEngine.sslPointer()), referenceCountedOpenSslEngine);
    }

    @Override // io.netty.handler.ssl.OpenSslEngineMap
    public ReferenceCountedOpenSslEngine get(long j) {
        return this.engines.get(Long.valueOf(j));
    }

    @Override // io.netty.handler.ssl.OpenSslEngineMap
    public ReferenceCountedOpenSslEngine remove(long j) {
        return this.engines.remove(Long.valueOf(j));
    }

    public /* synthetic */ ReferenceCountedOpenSslContext$DefaultOpenSslEngineMap(ReferenceCountedOpenSslContext$1 referenceCountedOpenSslContext$1) {
        this();
    }
}

package io.netty.handler.ssl;

import java.util.LinkedHashMap;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class OpenSslSessionCache$1 extends LinkedHashMap<OpenSslSessionId, OpenSslSessionCache$NativeSslSession> {
    private static final long serialVersionUID = -7773696788135734448L;
    final /* synthetic */ OpenSslSessionCache this$0;

    public OpenSslSessionCache$1(OpenSslSessionCache openSslSessionCache) {
        this.this$0 = openSslSessionCache;
    }

    @Override // java.util.LinkedHashMap
    public boolean removeEldestEntry(Map$Entry<OpenSslSessionId, OpenSslSessionCache$NativeSslSession> map$Entry) {
        int i = OpenSslSessionCache.access$000(this.this$0).get();
        if (i < 0 || size() <= i) {
            return false;
        }
        this.this$0.removeSessionWithId(map$Entry.getKey());
        return false;
    }
}

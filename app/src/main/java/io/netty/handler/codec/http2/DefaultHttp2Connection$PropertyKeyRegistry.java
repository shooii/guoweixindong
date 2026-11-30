package io.netty.handler.codec.http2;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2Connection$PropertyKeyRegistry {
    final List<DefaultHttp2Connection$DefaultPropertyKey> keys;
    final /* synthetic */ DefaultHttp2Connection this$0;

    private DefaultHttp2Connection$PropertyKeyRegistry(DefaultHttp2Connection defaultHttp2Connection) {
        this.this$0 = defaultHttp2Connection;
        this.keys = new ArrayList(4);
    }

    public DefaultHttp2Connection$DefaultPropertyKey newKey() {
        DefaultHttp2Connection$DefaultPropertyKey defaultHttp2Connection$DefaultPropertyKey = new DefaultHttp2Connection$DefaultPropertyKey(this.this$0, this.keys.size());
        this.keys.add(defaultHttp2Connection$DefaultPropertyKey);
        return defaultHttp2Connection$DefaultPropertyKey;
    }

    public int size() {
        return this.keys.size();
    }

    public /* synthetic */ DefaultHttp2Connection$PropertyKeyRegistry(DefaultHttp2Connection defaultHttp2Connection, DefaultHttp2Connection$1 defaultHttp2Connection$1) {
        this(defaultHttp2Connection);
    }
}

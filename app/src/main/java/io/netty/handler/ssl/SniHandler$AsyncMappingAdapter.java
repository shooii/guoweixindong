package io.netty.handler.ssl;

import io.netty.util.AsyncMapping;
import io.netty.util.Mapping;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SniHandler$AsyncMappingAdapter implements AsyncMapping<String, SslContext> {
    private final Mapping<? super String, ? extends SslContext> mapping;

    private SniHandler$AsyncMappingAdapter(Mapping<? super String, ? extends SslContext> mapping) {
        this.mapping = (Mapping) ObjectUtil.checkNotNull(mapping, "mapping");
    }

    /* JADX INFO: renamed from: map, reason: avoid collision after fix types in other method */
    public Future<SslContext> map2(String str, Promise<SslContext> promise) {
        try {
            return promise.setSuccess(this.mapping.map(str));
        } catch (Throwable th) {
            return promise.setFailure(th);
        }
    }

    public /* synthetic */ SniHandler$AsyncMappingAdapter(Mapping mapping, SniHandler$1 sniHandler$1) {
        this(mapping);
    }

    @Override // io.netty.util.AsyncMapping
    public /* bridge */ /* synthetic */ Future<SslContext> map(String str, Promise<SslContext> promise) {
        return map2(str, promise);
    }
}

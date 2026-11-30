package io.netty.handler.codec.http.cors;

import java.util.Date;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CorsConfigBuilder$DateValueGenerator implements Callable<Date> {
    static final CorsConfigBuilder$DateValueGenerator INSTANCE = new CorsConfigBuilder$DateValueGenerator();

    private CorsConfigBuilder$DateValueGenerator() {
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Date call2() throws Exception {
        return new Date();
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Date call() throws Exception {
        return call2();
    }
}

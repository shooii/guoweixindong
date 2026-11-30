package io.netty.handler.codec.http.cors;

import io.netty.util.internal.ObjectUtil;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CorsConfigBuilder$ConstantValueGenerator implements Callable<Object> {
    private final Object value;

    private CorsConfigBuilder$ConstantValueGenerator(Object obj) {
        this.value = ObjectUtil.checkNotNullWithIAE(obj, "value");
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.value;
    }

    public /* synthetic */ CorsConfigBuilder$ConstantValueGenerator(Object obj, CorsConfigBuilder$1 corsConfigBuilder$1) {
        this(obj);
    }
}

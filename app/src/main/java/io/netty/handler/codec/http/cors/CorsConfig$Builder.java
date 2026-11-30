package io.netty.handler.codec.http.cors;

import io.netty.handler.codec.http.HttpMethod;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
@Deprecated
public class CorsConfig$Builder {
    private final CorsConfigBuilder builder;

    @Deprecated
    public CorsConfig$Builder(String... strArr) {
        this.builder = new CorsConfigBuilder(strArr);
    }

    @Deprecated
    public CorsConfig$Builder allowCredentials() {
        this.builder.allowCredentials();
        return this;
    }

    @Deprecated
    public CorsConfig$Builder allowNullOrigin() {
        this.builder.allowNullOrigin();
        return this;
    }

    @Deprecated
    public CorsConfig$Builder allowedRequestHeaders(String... strArr) {
        this.builder.allowedRequestHeaders(strArr);
        return this;
    }

    @Deprecated
    public CorsConfig$Builder allowedRequestMethods(HttpMethod... httpMethodArr) {
        this.builder.allowedRequestMethods(httpMethodArr);
        return this;
    }

    @Deprecated
    public CorsConfig build() {
        return this.builder.build();
    }

    @Deprecated
    public CorsConfig$Builder disable() {
        this.builder.disable();
        return this;
    }

    @Deprecated
    public CorsConfig$Builder exposeHeaders(String... strArr) {
        this.builder.exposeHeaders(strArr);
        return this;
    }

    @Deprecated
    public CorsConfig$Builder maxAge(long j) {
        this.builder.maxAge(j);
        return this;
    }

    @Deprecated
    public CorsConfig$Builder noPreflightResponseHeaders() {
        this.builder.noPreflightResponseHeaders();
        return this;
    }

    @Deprecated
    public CorsConfig$Builder preflightResponseHeader(CharSequence charSequence, Object... objArr) {
        this.builder.preflightResponseHeader(charSequence, objArr);
        return this;
    }

    @Deprecated
    public CorsConfig$Builder shortCurcuit() {
        this.builder.shortCircuit();
        return this;
    }

    @Deprecated
    public <T> CorsConfig$Builder preflightResponseHeader(CharSequence charSequence, Iterable<T> iterable) {
        this.builder.preflightResponseHeader(charSequence, iterable);
        return this;
    }

    @Deprecated
    public <T> CorsConfig$Builder preflightResponseHeader(String str, Callable<T> callable) {
        this.builder.preflightResponseHeader(str, callable);
        return this;
    }

    @Deprecated
    public CorsConfig$Builder() {
        this.builder = new CorsConfigBuilder();
    }
}

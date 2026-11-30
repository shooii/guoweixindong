package io.netty.resolver.dns;

import io.netty.resolver.NameResolver;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.List;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
final class InflightNameResolver<T> implements NameResolver<T> {
    private final NameResolver<T> delegate;
    private final EventExecutor executor;
    private final ConcurrentMap<String, Promise<List<T>>> resolveAllsInProgress;
    private final ConcurrentMap<String, Promise<T>> resolvesInProgress;

    public InflightNameResolver(EventExecutor eventExecutor, NameResolver<T> nameResolver, ConcurrentMap<String, Promise<T>> concurrentMap, ConcurrentMap<String, Promise<List<T>>> concurrentMap2) {
        this.executor = (EventExecutor) ObjectUtil.checkNotNull(eventExecutor, "executor");
        this.delegate = (NameResolver) ObjectUtil.checkNotNull(nameResolver, "delegate");
        this.resolvesInProgress = (ConcurrentMap) ObjectUtil.checkNotNull(concurrentMap, "resolvesInProgress");
        this.resolveAllsInProgress = (ConcurrentMap) ObjectUtil.checkNotNull(concurrentMap2, "resolveAllsInProgress");
    }

    public static /* synthetic */ void access$000(Future future, Promise promise) {
        transferResult(future, promise);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [io.netty.util.concurrent.Future, io.netty.util.concurrent.Promise, java.util.concurrent.Future] */
    private <U> Promise<U> resolve(ConcurrentMap<String, Promise<U>> concurrentMap, String str, Promise<U> promise, boolean z) {
        Promise<U> promisePutIfAbsent = concurrentMap.putIfAbsent(str, promise);
        if (promisePutIfAbsent != 0) {
            if (promisePutIfAbsent.isDone()) {
                transferResult(promisePutIfAbsent, promise);
                return promise;
            }
            promisePutIfAbsent.addListener(new InflightNameResolver$1(this, promise));
            return promise;
        }
        NameResolver<T> nameResolver = this.delegate;
        try {
            if (z) {
                nameResolver.resolveAll(str, promise);
            } else {
                nameResolver.resolve(str, promise);
            }
            if (promise.isDone()) {
                concurrentMap.remove(str);
                return promise;
            }
            promise.addListener(new InflightNameResolver$2(this, concurrentMap, str));
            return promise;
        } catch (Throwable th) {
            if (promise.isDone()) {
                concurrentMap.remove(str);
            } else {
                promise.addListener(new InflightNameResolver$2(this, concurrentMap, str));
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void transferResult(Future<T> future, Promise<T> promise) {
        if (future.isSuccess()) {
            promise.trySuccess(future.getNow());
        } else {
            promise.tryFailure(future.cause());
        }
    }

    @Override // io.netty.resolver.NameResolver, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    @Override // io.netty.resolver.NameResolver
    public Future<List<T>> resolveAll(String str) {
        return resolveAll(str, (Promise) this.executor.newPromise());
    }

    public String toString() {
        return StringUtil.simpleClassName(this) + '(' + this.delegate + ')';
    }

    @Override // io.netty.resolver.NameResolver
    public /* bridge */ /* synthetic */ Future resolveAll(String str, Promise promise) {
        return resolveAll(str, promise);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.resolver.NameResolver
    public Promise<List<T>> resolveAll(String str, Promise<List<T>> promise) {
        return (Promise<List<T>>) resolve(this.resolveAllsInProgress, str, promise, true);
    }

    @Override // io.netty.resolver.NameResolver
    public Future<T> resolve(String str) {
        return resolve(str, (Promise) this.executor.newPromise());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.resolver.NameResolver
    public Promise<T> resolve(String str, Promise<T> promise) {
        return (Promise<T>) resolve(this.resolvesInProgress, str, promise, false);
    }

    @Override // io.netty.resolver.NameResolver
    public /* bridge */ /* synthetic */ Future resolve(String str, Promise promise) {
        return resolve(str, promise);
    }
}

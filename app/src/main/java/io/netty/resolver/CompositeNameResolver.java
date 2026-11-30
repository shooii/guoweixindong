package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CompositeNameResolver<T> extends SimpleNameResolver<T> {
    private final NameResolver<T>[] resolvers;

    public CompositeNameResolver(EventExecutor eventExecutor, NameResolver<T>... nameResolverArr) {
        super(eventExecutor);
        ObjectUtil.checkNotNull(nameResolverArr, "resolvers");
        for (int i = 0; i < nameResolverArr.length; i++) {
            ObjectUtil.checkNotNull(nameResolverArr[i], "resolvers[" + i + ']');
        }
        if (nameResolverArr.length < 2) {
            s84.a("resolvers: ", Arrays.asList(nameResolverArr), " (expected: at least 2 resolvers)");
            throw null;
        }
        this.resolvers = (NameResolver[]) nameResolverArr.clone();
    }

    public static /* synthetic */ void access$000(CompositeNameResolver compositeNameResolver, String str, Promise promise, int i, Throwable th) throws Exception {
        compositeNameResolver.doResolveRec(str, promise, i, th);
    }

    public static /* synthetic */ void access$100(CompositeNameResolver compositeNameResolver, String str, Promise promise, int i, Throwable th) throws Exception {
        compositeNameResolver.doResolveAllRec(str, promise, i, th);
    }

    private void doResolveAllRec(String str, Promise<List<T>> promise, int i, Throwable th) throws Exception {
        NameResolver<T>[] nameResolverArr = this.resolvers;
        if (i >= nameResolverArr.length) {
            promise.setFailure(th);
        } else {
            nameResolverArr[i].resolveAll(str).addListener(new CompositeNameResolver$2(this, promise, str, i));
        }
    }

    private void doResolveRec(String str, Promise<T> promise, int i, Throwable th) throws Exception {
        NameResolver<T>[] nameResolverArr = this.resolvers;
        if (i >= nameResolverArr.length) {
            promise.setFailure(th);
        } else {
            nameResolverArr[i].resolve(str).addListener(new CompositeNameResolver$1(this, promise, str, i));
        }
    }

    @Override // io.netty.resolver.SimpleNameResolver
    public void doResolve(String str, Promise<T> promise) throws Exception {
        doResolveRec(str, promise, 0, null);
    }

    @Override // io.netty.resolver.SimpleNameResolver
    public void doResolveAll(String str, Promise<List<T>> promise) throws Exception {
        doResolveAllRec(str, promise, 0, null);
    }
}

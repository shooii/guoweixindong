package io.netty.resolver;

import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.Closeable;
import java.net.SocketAddress;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class AddressResolverGroup<T extends SocketAddress> implements Closeable {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) AddressResolverGroup.class);
    private final Map<EventExecutor, AddressResolver<T>> resolvers = new IdentityHashMap();
    private final Map<EventExecutor, GenericFutureListener<Future<Object>>> executorTerminationListeners = new IdentityHashMap();

    public static /* synthetic */ Map access$000(AddressResolverGroup addressResolverGroup) {
        return addressResolverGroup.resolvers;
    }

    public static /* synthetic */ Map access$100(AddressResolverGroup addressResolverGroup) {
        return addressResolverGroup.executorTerminationListeners;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i;
        AddressResolver[] addressResolverArr;
        Map$Entry[] map$EntryArr;
        synchronized (this.resolvers) {
            addressResolverArr = (AddressResolver[]) this.resolvers.values().toArray(new AddressResolver[0]);
            this.resolvers.clear();
            map$EntryArr = (Map$Entry[]) this.executorTerminationListeners.entrySet().toArray(new Map$Entry[0]);
            this.executorTerminationListeners.clear();
        }
        for (Map$Entry map$Entry : map$EntryArr) {
            ((EventExecutor) map$Entry.getKey()).terminationFuture().removeListener((GenericFutureListener) map$Entry.getValue());
        }
        for (AddressResolver addressResolver : addressResolverArr) {
            try {
                addressResolver.close();
            } catch (Throwable th) {
                logger.warn("Failed to close a resolver:", th);
            }
        }
    }

    public AddressResolver<T> getResolver(EventExecutor eventExecutor) {
        AddressResolver<T> addressResolverNewResolver;
        ObjectUtil.checkNotNull(eventExecutor, "executor");
        if (eventExecutor.isShuttingDown()) {
            uk5.a("executor not accepting a task");
            return null;
        }
        synchronized (this.resolvers) {
            try {
                addressResolverNewResolver = this.resolvers.get(eventExecutor);
                if (addressResolverNewResolver == null) {
                    try {
                        addressResolverNewResolver = newResolver(eventExecutor);
                        this.resolvers.put(eventExecutor, addressResolverNewResolver);
                        AddressResolverGroup$1 addressResolverGroup$1 = new AddressResolverGroup$1(this, eventExecutor, addressResolverNewResolver);
                        this.executorTerminationListeners.put(eventExecutor, addressResolverGroup$1);
                        eventExecutor.terminationFuture().addListener(addressResolverGroup$1);
                    } catch (Exception e) {
                        throw new IllegalStateException("failed to create a new resolver", e);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return addressResolverNewResolver;
    }

    public abstract AddressResolver<T> newResolver(EventExecutor eventExecutor) throws Exception;
}

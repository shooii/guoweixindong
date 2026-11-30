package io.netty.handler.ssl;

import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.DecoderException;
import io.netty.util.AsyncMapping;
import io.netty.util.DomainNameMapping;
import io.netty.util.Mapping;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.concurrent.Future;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SniHandler extends AbstractSniHandler<SslContext> {
    private static final SniHandler$Selection EMPTY_SELECTION = new SniHandler$Selection(null, null);
    protected final AsyncMapping<String, SslContext> mapping;
    private volatile SniHandler$Selection selection;

    public SniHandler(AsyncMapping<? super String, ? extends SslContext> asyncMapping, long j) {
        super(j);
        this.selection = EMPTY_SELECTION;
        this.mapping = (AsyncMapping) ObjectUtil.checkNotNull(asyncMapping, "mapping");
    }

    public String hostname() {
        return this.selection.hostname;
    }

    @Override // io.netty.handler.ssl.AbstractSniHandler
    public Future<SslContext> lookup(ChannelHandlerContext channelHandlerContext, String str) throws Exception {
        return this.mapping.map(str, channelHandlerContext.executor().newPromise());
    }

    public SslHandler newSslHandler(SslContext sslContext, ByteBufAllocator byteBufAllocator) {
        SslHandler sslHandlerNewHandler = sslContext.newHandler(byteBufAllocator);
        sslHandlerNewHandler.setHandshakeTimeoutMillis(this.handshakeTimeoutMillis);
        return sslHandlerNewHandler;
    }

    @Override // io.netty.handler.ssl.AbstractSniHandler
    public final void onLookupComplete(ChannelHandlerContext channelHandlerContext, String str, Future<SslContext> future) throws Exception {
        if (!future.isSuccess()) {
            Throwable thCause = future.cause();
            if (thCause instanceof Error) {
                throw ((Error) thCause);
            }
            throw new DecoderException("failed to get the SslContext for " + str, thCause);
        }
        SslContext sslContext = (SslContext) future.getNow();
        this.selection = new SniHandler$Selection(sslContext, str);
        try {
            replaceHandler(channelHandlerContext, str, sslContext);
        } catch (Throwable th) {
            this.selection = EMPTY_SELECTION;
            PlatformDependent.throwException(th);
        }
    }

    public void replaceHandler(ChannelHandlerContext channelHandlerContext, String str, SslContext sslContext) throws Exception {
        SslHandler sslHandlerNewSslHandler = null;
        try {
            sslHandlerNewSslHandler = newSslHandler(sslContext, channelHandlerContext.alloc());
            channelHandlerContext.pipeline().replace(this, SslHandler.class.getName(), sslHandlerNewSslHandler);
        } catch (Throwable th) {
            if (sslHandlerNewSslHandler != null) {
                ReferenceCountUtil.safeRelease(sslHandlerNewSslHandler.engine());
            }
            throw th;
        }
    }

    public SslContext sslContext() {
        return this.selection.context;
    }

    public SniHandler(Mapping<? super String, ? extends SslContext> mapping, long j) {
        this(new SniHandler$AsyncMappingAdapter(mapping, null), j);
    }

    public SniHandler(DomainNameMapping<? extends SslContext> domainNameMapping) {
        this((Mapping<? super String, ? extends SslContext>) domainNameMapping);
    }

    public SniHandler(AsyncMapping<? super String, ? extends SslContext> asyncMapping) {
        this(asyncMapping, 0L);
    }

    public SniHandler(Mapping<? super String, ? extends SslContext> mapping) {
        this(new SniHandler$AsyncMappingAdapter(mapping, null));
    }
}

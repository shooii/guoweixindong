package io.netty.handler.codec.http2;

import io.netty.channel.Channel;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelPipeline;
import io.netty.util.AttributeKey;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.channels.ClosedChannelException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2StreamChannelBootstrap {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Channel channel;
    private volatile ChannelHandler handler;
    private volatile ChannelHandlerContext multiplexCtx;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance((Class<?>) Http2StreamChannelBootstrap.class);
    private static final Map$Entry<ChannelOption<?>, Object>[] EMPTY_OPTION_ARRAY = new Map$Entry[0];
    private static final Map$Entry<AttributeKey<?>, Object>[] EMPTY_ATTRIBUTE_ARRAY = new Map$Entry[0];
    private final Map<ChannelOption<?>, Object> options = new LinkedHashMap();
    private final Map<AttributeKey<?>, Object> attrs = new ConcurrentHashMap();

    public Http2StreamChannelBootstrap(Channel channel) {
        this.channel = (Channel) ObjectUtil.checkNotNull(channel, "channel");
    }

    public static /* synthetic */ Channel access$000(Http2StreamChannelBootstrap http2StreamChannelBootstrap) {
        return http2StreamChannelBootstrap.channel;
    }

    private ChannelHandlerContext findCtx() throws ClosedChannelException {
        ChannelHandlerContext channelHandlerContext = this.multiplexCtx;
        if (channelHandlerContext != null && !channelHandlerContext.isRemoved()) {
            return channelHandlerContext;
        }
        ChannelPipeline channelPipelinePipeline = this.channel.pipeline();
        ChannelHandlerContext channelHandlerContextContext = channelPipelinePipeline.context(Http2MultiplexCodec.class);
        if (channelHandlerContextContext == null) {
            channelHandlerContextContext = channelPipelinePipeline.context(Http2MultiplexHandler.class);
        }
        if (channelHandlerContextContext != null) {
            this.multiplexCtx = channelHandlerContextContext;
            return channelHandlerContextContext;
        }
        if (!this.channel.isActive()) {
            throw new ClosedChannelException();
        }
        throw new IllegalStateException(StringUtil.simpleClassName((Class<?>) Http2MultiplexCodec.class) + " or " + StringUtil.simpleClassName((Class<?>) Http2MultiplexHandler.class) + " must be in the ChannelPipeline of Channel " + this.channel);
    }

    private void init(Channel channel) {
        Map$Entry[] map$EntryArr;
        ChannelPipeline channelPipelinePipeline = channel.pipeline();
        ChannelHandler channelHandler = this.handler;
        if (channelHandler != null) {
            channelPipelinePipeline.addLast(channelHandler);
        }
        synchronized (this.options) {
            map$EntryArr = (Map$Entry[]) this.options.entrySet().toArray(EMPTY_OPTION_ARRAY);
        }
        setChannelOptions(channel, map$EntryArr);
        setAttributes(channel, (Map$Entry[]) this.attrs.entrySet().toArray(EMPTY_ATTRIBUTE_ARRAY));
    }

    private static void setAttributes(Channel channel, Map$Entry<AttributeKey<?>, Object>[] map$EntryArr) {
        for (Map$Entry<AttributeKey<?>, Object> map$Entry : map$EntryArr) {
            channel.attr(map$Entry.getKey()).set(map$Entry.getValue());
        }
    }

    private static void setChannelOption(Channel channel, ChannelOption<?> channelOption, Object obj) {
        try {
            if (channel.config().setOption(channelOption, obj)) {
                return;
            }
            logger.warn("Unknown channel option '{}' for channel '{}'", channelOption, channel);
        } catch (Throwable th) {
            logger.warn("Failed to set channel option '{}' with value '{}' for channel '{}'", channelOption, obj, channel, th);
        }
    }

    private static void setChannelOptions(Channel channel, Map$Entry<ChannelOption<?>, Object>[] map$EntryArr) {
        for (Map$Entry<ChannelOption<?>, Object> map$Entry : map$EntryArr) {
            setChannelOption(channel, map$Entry.getKey(), map$Entry.getValue());
        }
    }

    public <T> Http2StreamChannelBootstrap attr(AttributeKey<T> attributeKey, T t) {
        ObjectUtil.checkNotNull(attributeKey, "key");
        Map<AttributeKey<?>, Object> map = this.attrs;
        if (t == null) {
            map.remove(attributeKey);
            return this;
        }
        map.put(attributeKey, t);
        return this;
    }

    public Http2StreamChannelBootstrap handler(ChannelHandler channelHandler) {
        this.handler = (ChannelHandler) ObjectUtil.checkNotNull(channelHandler, "handler");
        return this;
    }

    public Future<Http2StreamChannel> open(Promise<Http2StreamChannel> promise) {
        try {
            ChannelHandlerContext channelHandlerContextFindCtx = findCtx();
            EventExecutor eventExecutorExecutor = channelHandlerContextFindCtx.executor();
            if (eventExecutorExecutor.inEventLoop()) {
                open0(channelHandlerContextFindCtx, promise);
                return promise;
            }
            eventExecutorExecutor.execute(new Http2StreamChannelBootstrap$1(this, channelHandlerContextFindCtx, promise));
            return promise;
        } catch (Throwable th) {
            promise.setFailure(th);
            return promise;
        }
    }

    @Deprecated
    public void open0(ChannelHandlerContext channelHandlerContext, Promise<Http2StreamChannel> promise) {
        if (promise.setUncancellable()) {
            try {
                Http2StreamChannel http2StreamChannelNewOutboundStream = channelHandlerContext.handler() instanceof Http2MultiplexCodec ? ((Http2MultiplexCodec) channelHandlerContext.handler()).newOutboundStream() : channelHandlerContext.handler().newOutboundStream();
                try {
                    init(http2StreamChannelNewOutboundStream);
                    channelHandlerContext.channel().eventLoop().register(http2StreamChannelNewOutboundStream).addListener(new Http2StreamChannelBootstrap$2(this, promise, http2StreamChannelNewOutboundStream));
                } catch (Exception e) {
                    http2StreamChannelNewOutboundStream.unsafe().closeForcibly();
                    promise.setFailure(e);
                }
            } catch (Exception e2) {
                promise.setFailure(e2);
            }
        }
    }

    public <T> Http2StreamChannelBootstrap option(ChannelOption<T> channelOption, T t) {
        ObjectUtil.checkNotNull(channelOption, "option");
        synchronized (this.options) {
            Map<ChannelOption<?>, Object> map = this.options;
            try {
                if (t == null) {
                    map.remove(channelOption);
                } else {
                    map.put(channelOption, t);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this;
    }

    public Future<Http2StreamChannel> open() {
        return open(this.channel.eventLoop().newPromise());
    }
}

package io.netty.channel;

import defpackage.uk5;
import defpackage.wf0;
import io.netty.channel.ChannelInboundHandler;
import io.netty.channel.ChannelOutboundHandler;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CombinedChannelDuplexHandler<I extends ChannelInboundHandler, O extends ChannelOutboundHandler> extends ChannelDuplexHandler {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(CombinedChannelDuplexHandler.class);
    private volatile boolean handlerAdded;
    private CombinedChannelDuplexHandler$DelegatingChannelHandlerContext inboundCtx;
    private I inboundHandler;
    private CombinedChannelDuplexHandler$DelegatingChannelHandlerContext outboundCtx;
    private O outboundHandler;

    public CombinedChannelDuplexHandler(I i, O o) {
        ensureNotSharable();
        init(i, o);
    }

    public static /* synthetic */ CombinedChannelDuplexHandler$DelegatingChannelHandlerContext access$000(CombinedChannelDuplexHandler combinedChannelDuplexHandler) {
        return combinedChannelDuplexHandler.outboundCtx;
    }

    public static /* synthetic */ ChannelOutboundHandler access$100(CombinedChannelDuplexHandler combinedChannelDuplexHandler) {
        return combinedChannelDuplexHandler.outboundHandler;
    }

    public static /* synthetic */ InternalLogger access$200() {
        return logger;
    }

    private void checkAdded() {
        if (this.handlerAdded) {
            return;
        }
        uk5.a("handler not added to pipeline yet");
    }

    private void validate(I i, O o) {
        if (this.inboundHandler != null) {
            pz1.a("init() can not be invoked if ", CombinedChannelDuplexHandler.class.getSimpleName(), " was constructed with non-default constructor.");
            return;
        }
        ObjectUtil.checkNotNull(i, "inboundHandler");
        ObjectUtil.checkNotNull(o, "outboundHandler");
        if (i instanceof ChannelOutboundHandler) {
            s84.a("inboundHandler must not implement ", ChannelOutboundHandler.class.getSimpleName(), " to get combined.");
        } else if (o instanceof ChannelInboundHandler) {
            s84.a("outboundHandler must not implement ", ChannelInboundHandler.class.getSimpleName(), " to get combined.");
        }
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void bind(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, ChannelPromise channelPromise) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.outboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.bind(socketAddress, channelPromise);
        } else {
            this.outboundHandler.bind(combinedChannelDuplexHandler$DelegatingChannelHandlerContext, socketAddress, channelPromise);
        }
    }

    public void channelActive(ChannelHandlerContext channelHandlerContext) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.inboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.fireChannelActive();
        } else {
            this.inboundHandler.channelActive(combinedChannelDuplexHandler$DelegatingChannelHandlerContext);
        }
    }

    public void channelInactive(ChannelHandlerContext channelHandlerContext) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.inboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.fireChannelInactive();
        } else {
            this.inboundHandler.channelInactive(combinedChannelDuplexHandler$DelegatingChannelHandlerContext);
        }
    }

    public void channelRead(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.inboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.fireChannelRead(obj);
        } else {
            this.inboundHandler.channelRead(combinedChannelDuplexHandler$DelegatingChannelHandlerContext, obj);
        }
    }

    public void channelReadComplete(ChannelHandlerContext channelHandlerContext) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.inboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.fireChannelReadComplete();
        } else {
            this.inboundHandler.channelReadComplete(combinedChannelDuplexHandler$DelegatingChannelHandlerContext);
        }
    }

    public void channelRegistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.inboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.fireChannelRegistered();
        } else {
            this.inboundHandler.channelRegistered(combinedChannelDuplexHandler$DelegatingChannelHandlerContext);
        }
    }

    public void channelUnregistered(ChannelHandlerContext channelHandlerContext) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.inboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.fireChannelUnregistered();
        } else {
            this.inboundHandler.channelUnregistered(combinedChannelDuplexHandler$DelegatingChannelHandlerContext);
        }
    }

    public void channelWritabilityChanged(ChannelHandlerContext channelHandlerContext) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.inboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.fireChannelWritabilityChanged();
        } else {
            this.inboundHandler.channelWritabilityChanged(combinedChannelDuplexHandler$DelegatingChannelHandlerContext);
        }
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void close(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.outboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.close(channelPromise);
        } else {
            this.outboundHandler.close(combinedChannelDuplexHandler$DelegatingChannelHandlerContext, channelPromise);
        }
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void connect(ChannelHandlerContext channelHandlerContext, SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.outboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.connect(socketAddress, socketAddress2, channelPromise);
        } else {
            this.outboundHandler.connect(combinedChannelDuplexHandler$DelegatingChannelHandlerContext, socketAddress, socketAddress2, channelPromise);
        }
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void deregister(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.outboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.deregister(channelPromise);
        } else {
            this.outboundHandler.deregister(combinedChannelDuplexHandler$DelegatingChannelHandlerContext, channelPromise);
        }
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void disconnect(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.outboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.disconnect(channelPromise);
        } else {
            this.outboundHandler.disconnect(combinedChannelDuplexHandler$DelegatingChannelHandlerContext, channelPromise);
        }
    }

    @Override // io.netty.channel.ChannelHandler
    public void exceptionCaught(ChannelHandlerContext channelHandlerContext, Throwable th) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.inboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.fireExceptionCaught(th);
        } else {
            this.inboundHandler.exceptionCaught(combinedChannelDuplexHandler$DelegatingChannelHandlerContext, th);
        }
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void flush(ChannelHandlerContext channelHandlerContext) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.outboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.flush();
        } else {
            this.outboundHandler.flush(combinedChannelDuplexHandler$DelegatingChannelHandlerContext);
        }
    }

    @Override // io.netty.channel.ChannelHandler
    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        if (this.inboundHandler == null) {
            wf0.a("init() must be invoked before being added to a ", ChannelPipeline.class.getSimpleName(), " if ", CombinedChannelDuplexHandler.class.getSimpleName(), " was constructed with the default constructor.");
            return;
        }
        this.outboundCtx = new CombinedChannelDuplexHandler$DelegatingChannelHandlerContext(channelHandlerContext, this.outboundHandler);
        this.inboundCtx = new CombinedChannelDuplexHandler$1(this, channelHandlerContext, this.inboundHandler);
        this.handlerAdded = true;
        try {
            this.inboundHandler.handlerAdded(this.inboundCtx);
        } finally {
            this.outboundHandler.handlerAdded(this.outboundCtx);
        }
    }

    @Override // io.netty.channel.ChannelHandler
    public void handlerRemoved(ChannelHandlerContext channelHandlerContext) throws Exception {
        try {
            this.inboundCtx.remove();
        } finally {
            this.outboundCtx.remove();
        }
    }

    public final I inboundHandler() {
        return this.inboundHandler;
    }

    public final void init(I i, O o) {
        validate(i, o);
        this.inboundHandler = i;
        this.outboundHandler = o;
    }

    public final O outboundHandler() {
        return this.outboundHandler;
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void read(ChannelHandlerContext channelHandlerContext) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.outboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.read();
        } else {
            this.outboundHandler.read(combinedChannelDuplexHandler$DelegatingChannelHandlerContext);
        }
    }

    public final void removeInboundHandler() {
        checkAdded();
        this.inboundCtx.remove();
    }

    public final void removeOutboundHandler() {
        checkAdded();
        this.outboundCtx.remove();
    }

    public void userEventTriggered(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.inboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.fireUserEventTriggered(obj);
        } else {
            this.inboundHandler.userEventTriggered(combinedChannelDuplexHandler$DelegatingChannelHandlerContext, obj);
        }
    }

    @Override // io.netty.channel.ChannelDuplexHandler, io.netty.channel.ChannelOutboundHandler
    public void write(ChannelHandlerContext channelHandlerContext, Object obj, ChannelPromise channelPromise) throws Exception {
        CombinedChannelDuplexHandler$DelegatingChannelHandlerContext combinedChannelDuplexHandler$DelegatingChannelHandlerContext = this.outboundCtx;
        if (combinedChannelDuplexHandler$DelegatingChannelHandlerContext.removed) {
            combinedChannelDuplexHandler$DelegatingChannelHandlerContext.write(obj, channelPromise);
        } else {
            this.outboundHandler.write(combinedChannelDuplexHandler$DelegatingChannelHandlerContext, obj, channelPromise);
        }
    }

    public CombinedChannelDuplexHandler() {
        ensureNotSharable();
    }
}

package io.netty.channel;

import defpackage.uk5;
import io.netty.buffer.ByteBufAllocator;
import io.netty.util.DefaultAttributeMap;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AbstractChannel extends DefaultAttributeMap implements Channel {
    private static final InternalLogger logger = InternalLoggerFactory.getInstance(AbstractChannel.class);
    private final AbstractChannel$CloseFuture closeFuture;
    private boolean closeInitiated;
    private volatile EventLoop eventLoop;
    private final ChannelId id;
    private Throwable initialCloseCause;
    private volatile SocketAddress localAddress;
    private final Channel parent;
    private final DefaultChannelPipeline pipeline;
    private volatile boolean registered;
    private volatile SocketAddress remoteAddress;
    private String strVal;
    private boolean strValActive;
    private final Channel$Unsafe unsafe;
    private final VoidChannelPromise unsafeVoidPromise;

    public AbstractChannel(Channel channel) {
        this.unsafeVoidPromise = new VoidChannelPromise(this, false);
        this.closeFuture = new AbstractChannel$CloseFuture(this);
        this.parent = channel;
        this.id = newId();
        this.unsafe = newUnsafe();
        this.pipeline = newChannelPipeline();
    }

    public static /* synthetic */ boolean access$000(AbstractChannel abstractChannel) {
        return abstractChannel.registered;
    }

    public static /* synthetic */ boolean access$002(AbstractChannel abstractChannel, boolean z) {
        abstractChannel.registered = z;
        return z;
    }

    public static /* synthetic */ EventLoop access$100(AbstractChannel abstractChannel) {
        return abstractChannel.eventLoop;
    }

    public static /* synthetic */ EventLoop access$102(AbstractChannel abstractChannel, EventLoop eventLoop) {
        abstractChannel.eventLoop = eventLoop;
        return eventLoop;
    }

    public static /* synthetic */ Throwable access$1200(AbstractChannel abstractChannel) {
        return abstractChannel.initialCloseCause;
    }

    public static /* synthetic */ Throwable access$1202(AbstractChannel abstractChannel, Throwable th) {
        abstractChannel.initialCloseCause = th;
        return th;
    }

    public static /* synthetic */ VoidChannelPromise access$1300(AbstractChannel abstractChannel) {
        return abstractChannel.unsafeVoidPromise;
    }

    public static /* synthetic */ InternalLogger access$300() {
        return logger;
    }

    public static /* synthetic */ AbstractChannel$CloseFuture access$400(AbstractChannel abstractChannel) {
        return abstractChannel.closeFuture;
    }

    public static /* synthetic */ DefaultChannelPipeline access$500(AbstractChannel abstractChannel) {
        return abstractChannel.pipeline;
    }

    public static /* synthetic */ SocketAddress access$602(AbstractChannel abstractChannel, SocketAddress socketAddress) {
        abstractChannel.remoteAddress = socketAddress;
        return socketAddress;
    }

    public static /* synthetic */ SocketAddress access$702(AbstractChannel abstractChannel, SocketAddress socketAddress) {
        abstractChannel.localAddress = socketAddress;
        return socketAddress;
    }

    public static /* synthetic */ boolean access$800(AbstractChannel abstractChannel) {
        return abstractChannel.closeInitiated;
    }

    public static /* synthetic */ boolean access$802(AbstractChannel abstractChannel, boolean z) {
        abstractChannel.closeInitiated = z;
        return z;
    }

    public ByteBufAllocator alloc() {
        return config().getAllocator();
    }

    public ChannelFuture bind(SocketAddress socketAddress) {
        return this.pipeline.bind(socketAddress);
    }

    public long bytesBeforeUnwritable() {
        ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = this.unsafe.outboundBuffer();
        if (channelOutboundBufferOutboundBuffer != null) {
            return channelOutboundBufferOutboundBuffer.bytesBeforeUnwritable();
        }
        return 0L;
    }

    public long bytesBeforeWritable() {
        ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = this.unsafe.outboundBuffer();
        if (channelOutboundBufferOutboundBuffer != null) {
            return channelOutboundBufferOutboundBuffer.bytesBeforeWritable();
        }
        return Long.MAX_VALUE;
    }

    public ChannelFuture close() {
        return this.pipeline.close();
    }

    public ChannelFuture closeFuture() {
        return this.closeFuture;
    }

    public final int compareTo(Channel channel) {
        if (this == channel) {
            return 0;
        }
        return id().compareTo(channel.id());
    }

    public ChannelFuture connect(SocketAddress socketAddress) {
        return this.pipeline.connect(socketAddress);
    }

    public ChannelFuture deregister() {
        return this.pipeline.deregister();
    }

    public ChannelFuture disconnect() {
        return this.pipeline.disconnect();
    }

    public abstract void doBeginRead() throws Exception;

    public abstract void doBind(SocketAddress socketAddress) throws Exception;

    public abstract void doClose() throws Exception;

    public abstract void doDisconnect() throws Exception;

    public void doShutdownOutput() throws Exception {
        doClose();
    }

    public abstract void doWrite(ChannelOutboundBuffer channelOutboundBuffer) throws Exception;

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public EventLoop eventLoop() {
        EventLoop eventLoop = this.eventLoop;
        if (eventLoop != null) {
            return eventLoop;
        }
        uk5.a("channel not registered to an event loop");
        return null;
    }

    public Channel flush() {
        this.pipeline.m118flush();
        return this;
    }

    public final int hashCode() {
        return this.id.hashCode();
    }

    public final ChannelId id() {
        return this.id;
    }

    @Deprecated
    public void invalidateLocalAddress() {
        this.localAddress = null;
    }

    @Deprecated
    public void invalidateRemoteAddress() {
        this.remoteAddress = null;
    }

    public abstract boolean isCompatible(EventLoop eventLoop);

    public boolean isRegistered() {
        return this.registered;
    }

    public boolean isWritable() {
        ChannelOutboundBuffer channelOutboundBufferOutboundBuffer = this.unsafe.outboundBuffer();
        return channelOutboundBufferOutboundBuffer != null && channelOutboundBufferOutboundBuffer.isWritable();
    }

    public SocketAddress localAddress() {
        SocketAddress socketAddress = this.localAddress;
        if (socketAddress != null) {
            return socketAddress;
        }
        try {
            SocketAddress socketAddressLocalAddress = unsafe().localAddress();
            this.localAddress = socketAddressLocalAddress;
            return socketAddressLocalAddress;
        } catch (Error e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    public abstract SocketAddress localAddress0();

    public final int maxMessagesPerWrite() {
        ChannelConfig channelConfigConfig = config();
        if (channelConfigConfig instanceof DefaultChannelConfig) {
            return ((DefaultChannelConfig) channelConfigConfig).getMaxMessagesPerWrite();
        }
        Integer num = (Integer) channelConfigConfig.getOption(ChannelOption.MAX_MESSAGES_PER_WRITE);
        if (num == null) {
            return Integer.MAX_VALUE;
        }
        return num.intValue();
    }

    public DefaultChannelPipeline newChannelPipeline() {
        return new DefaultChannelPipeline(this);
    }

    public ChannelFuture newFailedFuture(Throwable th) {
        return this.pipeline.newFailedFuture(th);
    }

    public ChannelId newId() {
        return DefaultChannelId.newInstance();
    }

    public ChannelProgressivePromise newProgressivePromise() {
        return this.pipeline.newProgressivePromise();
    }

    public ChannelPromise newPromise() {
        return this.pipeline.newPromise();
    }

    public ChannelFuture newSucceededFuture() {
        return this.pipeline.newSucceededFuture();
    }

    public abstract AbstractChannel$AbstractUnsafe newUnsafe();

    public Channel parent() {
        return this.parent;
    }

    public ChannelPipeline pipeline() {
        return this.pipeline;
    }

    public Channel read() {
        this.pipeline.m119read();
        return this;
    }

    public SocketAddress remoteAddress() {
        SocketAddress socketAddress = this.remoteAddress;
        if (socketAddress != null) {
            return socketAddress;
        }
        try {
            SocketAddress socketAddressRemoteAddress = unsafe().remoteAddress();
            this.remoteAddress = socketAddressRemoteAddress;
            return socketAddressRemoteAddress;
        } catch (Error e) {
            throw e;
        } catch (Throwable unused) {
            return null;
        }
    }

    public abstract SocketAddress remoteAddress0();

    public String toString() {
        String string;
        String str;
        boolean zIsActive = isActive();
        if (this.strValActive == zIsActive && (str = this.strVal) != null) {
            return str;
        }
        SocketAddress socketAddressRemoteAddress = remoteAddress();
        SocketAddress socketAddressLocalAddress = localAddress();
        if (socketAddressRemoteAddress != null) {
            StringBuilder sb = new StringBuilder(96);
            sb.append("[id: 0x");
            sb.append(this.id.asShortText());
            sb.append(", L:");
            sb.append(socketAddressLocalAddress);
            sb.append(zIsActive ? " - " : " ! ");
            sb.append("R:");
            sb.append(socketAddressRemoteAddress);
            sb.append(']');
            string = sb.toString();
            this.strVal = string;
        } else if (socketAddressLocalAddress != null) {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("[id: 0x");
            sb2.append(this.id.asShortText());
            sb2.append(", L:");
            sb2.append(socketAddressLocalAddress);
            sb2.append(']');
            string = sb2.toString();
            this.strVal = string;
        } else {
            StringBuilder sb3 = new StringBuilder(16);
            sb3.append("[id: 0x");
            sb3.append(this.id.asShortText());
            sb3.append(']');
            string = sb3.toString();
            this.strVal = string;
        }
        this.strValActive = zIsActive;
        return string;
    }

    public Channel$Unsafe unsafe() {
        return this.unsafe;
    }

    public void validateFileRegion(DefaultFileRegion defaultFileRegion, long j) throws IOException {
        DefaultFileRegion.validate(defaultFileRegion, j);
    }

    public final ChannelPromise voidPromise() {
        return this.pipeline.voidPromise();
    }

    public ChannelFuture write(Object obj) {
        return this.pipeline.write(obj);
    }

    public ChannelFuture writeAndFlush(Object obj) {
        return this.pipeline.writeAndFlush(obj);
    }

    /* JADX INFO: renamed from: flush, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ChannelOutboundInvoker m92flush() {
        return flush();
    }

    /* JADX INFO: renamed from: read, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ ChannelOutboundInvoker m93read() {
        return read();
    }

    public ChannelFuture bind(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return this.pipeline.bind(socketAddress, channelPromise);
    }

    public ChannelFuture close(ChannelPromise channelPromise) {
        return this.pipeline.close(channelPromise);
    }

    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2) {
        return this.pipeline.connect(socketAddress, socketAddress2);
    }

    public ChannelFuture deregister(ChannelPromise channelPromise) {
        return this.pipeline.deregister(channelPromise);
    }

    public ChannelFuture disconnect(ChannelPromise channelPromise) {
        return this.pipeline.disconnect(channelPromise);
    }

    public ChannelFuture write(Object obj, ChannelPromise channelPromise) {
        return this.pipeline.write(obj, channelPromise);
    }

    public ChannelFuture writeAndFlush(Object obj, ChannelPromise channelPromise) {
        return this.pipeline.writeAndFlush(obj, channelPromise);
    }

    public ChannelFuture connect(SocketAddress socketAddress, ChannelPromise channelPromise) {
        return this.pipeline.connect(socketAddress, channelPromise);
    }

    public ChannelFuture connect(SocketAddress socketAddress, SocketAddress socketAddress2, ChannelPromise channelPromise) {
        return this.pipeline.connect(socketAddress, socketAddress2, channelPromise);
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((Channel) obj);
    }

    public void doDeregister() throws Exception {
    }

    public void doRegister() throws Exception {
    }

    public Object filterOutboundMessage(Object obj) throws Exception {
        return obj;
    }

    public AbstractChannel(Channel channel, ChannelId channelId) {
        this.unsafeVoidPromise = new VoidChannelPromise(this, false);
        this.closeFuture = new AbstractChannel$CloseFuture(this);
        this.parent = channel;
        this.id = channelId;
        this.unsafe = newUnsafe();
        this.pipeline = newChannelPipeline();
    }
}

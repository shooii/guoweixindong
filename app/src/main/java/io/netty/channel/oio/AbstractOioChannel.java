package io.netty.channel.oio;

import io.netty.channel.AbstractChannel;
import io.netty.channel.AbstractChannel$AbstractUnsafe;
import io.netty.channel.Channel;
import io.netty.channel.EventLoop;
import io.netty.channel.ThreadPerChannelEventLoop;
import io.netty.util.concurrent.OrderedEventExecutor;
import java.net.SocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@Deprecated
public abstract class AbstractOioChannel extends AbstractChannel {
    protected static final int SO_TIMEOUT = 1000;
    private final Runnable clearReadPendingRunnable;
    boolean readPending;
    final Runnable readTask;
    boolean readWhenInactive;

    public AbstractOioChannel(Channel channel) {
        super(channel);
        this.readTask = new AbstractOioChannel$1(this);
        this.clearReadPendingRunnable = new AbstractOioChannel$2(this);
    }

    public final void clearReadPending() {
        if (!isRegistered()) {
            this.readPending = false;
            return;
        }
        OrderedEventExecutor orderedEventExecutorEventLoop = eventLoop();
        if (orderedEventExecutorEventLoop.inEventLoop()) {
            this.readPending = false;
        } else {
            orderedEventExecutorEventLoop.execute(this.clearReadPendingRunnable);
        }
    }

    @Override // io.netty.channel.AbstractChannel
    public void doBeginRead() throws Exception {
        if (this.readPending) {
            return;
        }
        if (!isActive()) {
            this.readWhenInactive = true;
        } else {
            this.readPending = true;
            eventLoop().execute(this.readTask);
        }
    }

    public abstract void doConnect(SocketAddress socketAddress, SocketAddress socketAddress2) throws Exception;

    public abstract void doRead();

    @Override // io.netty.channel.AbstractChannel
    public boolean isCompatible(EventLoop eventLoop) {
        return eventLoop instanceof ThreadPerChannelEventLoop;
    }

    @Deprecated
    public boolean isReadPending() {
        return this.readPending;
    }

    @Override // io.netty.channel.AbstractChannel
    public AbstractChannel$AbstractUnsafe newUnsafe() {
        return new AbstractOioChannel$DefaultOioUnsafe(this, null);
    }

    @Deprecated
    public void setReadPending(boolean z) {
        if (!isRegistered()) {
            this.readPending = z;
            return;
        }
        OrderedEventExecutor orderedEventExecutorEventLoop = eventLoop();
        if (orderedEventExecutorEventLoop.inEventLoop()) {
            this.readPending = z;
        } else {
            orderedEventExecutorEventLoop.execute(new AbstractOioChannel$3(this, z));
        }
    }
}

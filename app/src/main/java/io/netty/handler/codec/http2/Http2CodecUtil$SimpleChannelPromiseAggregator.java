package io.netty.handler.codec.http2;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultChannelPromise;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2CodecUtil$SimpleChannelPromiseAggregator extends DefaultChannelPromise {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Throwable aggregateFailure;
    private boolean doneAllocating;
    private int doneCount;
    private int expectedCount;
    private final ChannelPromise promise;

    public Http2CodecUtil$SimpleChannelPromiseAggregator(ChannelPromise channelPromise, Channel channel, EventExecutor eventExecutor) {
        super(channel, eventExecutor);
        this.promise = channelPromise;
    }

    private boolean allPromisesDone() {
        return this.doneCount == this.expectedCount && this.doneAllocating;
    }

    private boolean allowFailure() {
        return awaitingPromises() || this.expectedCount == 0;
    }

    private boolean awaitingPromises() {
        return this.doneCount < this.expectedCount;
    }

    private void setAggregateFailure(Throwable th) {
        if (this.aggregateFailure == null) {
            this.aggregateFailure = th;
        }
    }

    private ChannelPromise setPromise() {
        Throwable th = this.aggregateFailure;
        ChannelPromise channelPromise = this.promise;
        if (th == null) {
            channelPromise.setSuccess();
            return super.setSuccess((Void) null);
        }
        channelPromise.setFailure(th);
        return super.setFailure(this.aggregateFailure);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean tryPromise() {
        Throwable th = this.aggregateFailure;
        ChannelPromise channelPromise = this.promise;
        if (th == null) {
            channelPromise.trySuccess();
            return super/*io.netty.util.concurrent.DefaultPromise*/.trySuccess((Object) null);
        }
        channelPromise.tryFailure(th);
        return super/*io.netty.util.concurrent.DefaultPromise*/.tryFailure(this.aggregateFailure);
    }

    public ChannelPromise doneAllocatingPromises() {
        if (this.doneAllocating) {
            return this;
        }
        this.doneAllocating = true;
        int i = this.doneCount;
        int i2 = this.expectedCount;
        return (i == i2 || i2 == 0) ? setPromise() : this;
    }

    public ChannelPromise newPromise() {
        this.expectedCount++;
        return this;
    }

    public ChannelPromise setFailure(Throwable th) {
        if (!allowFailure()) {
            return this;
        }
        this.doneCount++;
        setAggregateFailure(th);
        return allPromisesDone() ? setPromise() : this;
    }

    public ChannelPromise setSuccess(Void r1) {
        if (awaitingPromises()) {
            this.doneCount++;
            if (allPromisesDone()) {
                setPromise();
            }
        }
        return this;
    }

    public boolean tryFailure(Throwable th) {
        if (!allowFailure()) {
            return false;
        }
        this.doneCount++;
        setAggregateFailure(th);
        if (allPromisesDone()) {
            return tryPromise();
        }
        return true;
    }

    public boolean trySuccess(Void r2) {
        if (!awaitingPromises()) {
            return false;
        }
        this.doneCount++;
        if (allPromisesDone()) {
            return tryPromise();
        }
        return true;
    }

    public /* bridge */ /* synthetic */ Promise setSuccess(Object obj) {
        return setSuccess((Void) obj);
    }

    /* JADX INFO: renamed from: setFailure, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Promise m86setFailure(Throwable th) {
        return setFailure(th);
    }

    public /* bridge */ /* synthetic */ boolean trySuccess(Object obj) {
        return trySuccess((Void) obj);
    }
}

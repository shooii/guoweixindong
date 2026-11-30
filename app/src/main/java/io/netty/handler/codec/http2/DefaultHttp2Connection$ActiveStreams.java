package io.netty.handler.codec.http2;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2Connection$ActiveStreams {
    private final List<Http2Connection$Listener> listeners;
    private int pendingIterations;
    final /* synthetic */ DefaultHttp2Connection this$0;
    private final Queue<DefaultHttp2Connection$Event> pendingEvents = new ArrayDeque(4);
    private final Set<Http2Stream> streams = new LinkedHashSet();

    public DefaultHttp2Connection$ActiveStreams(DefaultHttp2Connection defaultHttp2Connection, List<Http2Connection$Listener> list) {
        this.this$0 = defaultHttp2Connection;
        this.listeners = list;
    }

    public void activate(DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream) {
        if (allowModifications()) {
            addToActiveStreams(defaultHttp2Connection$DefaultStream);
        } else {
            this.pendingEvents.add(new DefaultHttp2Connection$ActiveStreams$1(this, defaultHttp2Connection$DefaultStream));
        }
    }

    public void addToActiveStreams(DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream) {
        if (this.streams.add(defaultHttp2Connection$DefaultStream)) {
            defaultHttp2Connection$DefaultStream.createdBy().numActiveStreams++;
            for (int i = 0; i < this.listeners.size(); i++) {
                try {
                    this.listeners.get(i).onStreamActive(defaultHttp2Connection$DefaultStream);
                } catch (Throwable th) {
                    DefaultHttp2Connection.access$400().error("Caught Throwable from listener onStreamActive.", th);
                }
            }
        }
    }

    public boolean allowModifications() {
        return this.pendingIterations == 0;
    }

    public void deactivate(DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream, Iterator<?> it) {
        if (allowModifications() || it != null) {
            removeFromActiveStreams(defaultHttp2Connection$DefaultStream, it);
        } else {
            this.pendingEvents.add(new DefaultHttp2Connection$ActiveStreams$2(this, defaultHttp2Connection$DefaultStream, it));
        }
    }

    public void decrementPendingIterations() {
        this.pendingIterations--;
        if (!allowModifications()) {
            return;
        }
        while (true) {
            DefaultHttp2Connection$Event defaultHttp2Connection$EventPoll = this.pendingEvents.poll();
            if (defaultHttp2Connection$EventPoll == null) {
                return;
            }
            try {
                defaultHttp2Connection$EventPoll.process();
            } catch (Throwable th) {
                DefaultHttp2Connection.access$400().error("Caught Throwable while processing pending ActiveStreams$Event.", th);
            }
        }
    }

    public Http2Stream forEachActiveStream(Http2StreamVisitor http2StreamVisitor) throws Http2Exception {
        incrementPendingIterations();
        try {
            for (Http2Stream http2Stream : this.streams) {
                if (!http2StreamVisitor.visit(http2Stream)) {
                    return http2Stream;
                }
            }
            return null;
        } finally {
            decrementPendingIterations();
        }
    }

    public void incrementPendingIterations() {
        this.pendingIterations++;
    }

    public void removeFromActiveStreams(DefaultHttp2Connection$DefaultStream defaultHttp2Connection$DefaultStream, Iterator<?> it) {
        if (this.streams.remove(defaultHttp2Connection$DefaultStream)) {
            defaultHttp2Connection$DefaultStream.createdBy().numActiveStreams--;
            this.this$0.notifyClosed(defaultHttp2Connection$DefaultStream);
        }
        this.this$0.removeStream(defaultHttp2Connection$DefaultStream, it);
    }

    public int size() {
        return this.streams.size();
    }
}

package io.netty.util.internal;

import io.netty.util.internal.shaded.org.jctools.queues.MpscChunkedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.MpscUnboundedArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscChunkedAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.queues.atomic.MpscUnboundedAtomicArrayQueue;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import java.security.AccessController;
import java.util.Queue;
import okio.Segment;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PlatformDependent$Mpsc {
    private static final boolean USE_MPSC_CHUNKED_ARRAY_QUEUE;

    static {
        if ((PlatformDependent.hasUnsafe() ? AccessController.doPrivileged(new PlatformDependent$Mpsc$1()) : null) == null) {
            PlatformDependent.access$200().debug("org.jctools-core.MpscChunkedArrayQueue: unavailable");
            USE_MPSC_CHUNKED_ARRAY_QUEUE = false;
        } else {
            PlatformDependent.access$200().debug("org.jctools-core.MpscChunkedArrayQueue: available");
            USE_MPSC_CHUNKED_ARRAY_QUEUE = true;
        }
    }

    private PlatformDependent$Mpsc() {
    }

    public static <T> Queue<T> newChunkedMpscQueue(int i, int i2) {
        return USE_MPSC_CHUNKED_ARRAY_QUEUE ? new MpscChunkedArrayQueue(i, i2) : new MpscChunkedAtomicArrayQueue(i, i2);
    }

    public static <T> Queue<T> newMpscQueue(int i) {
        return newChunkedMpscQueue(Segment.SHARE_MINIMUM, Math.max(Math.min(i, Pow2.MAX_POW2), 2048));
    }

    public static <T> Queue<T> newMpscQueue() {
        return USE_MPSC_CHUNKED_ARRAY_QUEUE ? new MpscUnboundedArrayQueue(Segment.SHARE_MINIMUM) : new MpscUnboundedAtomicArrayQueue(Segment.SHARE_MINIMUM);
    }
}

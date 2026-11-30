package io.netty.util.internal.shaded.org.jctools.queues;

import io.netty.handler.codec.http2.Http2CodecUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class IndexedQueueSizeUtil {
    public static boolean isEmpty(IndexedQueueSizeUtil$IndexedQueue indexedQueueSizeUtil$IndexedQueue) {
        return indexedQueueSizeUtil$IndexedQueue.lvConsumerIndex() >= indexedQueueSizeUtil$IndexedQueue.lvProducerIndex();
    }

    public static int size(IndexedQueueSizeUtil$IndexedQueue indexedQueueSizeUtil$IndexedQueue) {
        long jLvProducerIndex;
        long jLvConsumerIndex;
        long jLvConsumerIndex2 = indexedQueueSizeUtil$IndexedQueue.lvConsumerIndex();
        while (true) {
            jLvProducerIndex = indexedQueueSizeUtil$IndexedQueue.lvProducerIndex();
            jLvConsumerIndex = indexedQueueSizeUtil$IndexedQueue.lvConsumerIndex();
            if (jLvConsumerIndex2 == jLvConsumerIndex) {
                break;
            }
            jLvConsumerIndex2 = jLvConsumerIndex;
        }
        long j = jLvProducerIndex - jLvConsumerIndex;
        if (j > 2147483647L) {
            return Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE;
        }
        if (j < 0) {
            return 0;
        }
        return (indexedQueueSizeUtil$IndexedQueue.capacity() == -1 || j <= ((long) indexedQueueSizeUtil$IndexedQueue.capacity())) ? (int) j : indexedQueueSizeUtil$IndexedQueue.capacity();
    }
}

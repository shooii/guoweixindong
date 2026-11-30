package io.netty.util;

import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ResourceLeakDetector$DefaultResourceLeak<T> extends WeakReference<Object> implements ResourceLeakTracker<T>, ResourceLeak {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final Set<ResourceLeakDetector$DefaultResourceLeak<?>> allLeaks;
    private volatile int droppedRecords;
    private volatile ResourceLeakDetector$TraceRecord head;
    private final int trackedHash;
    private static final AtomicReferenceFieldUpdater<ResourceLeakDetector$DefaultResourceLeak<?>, ResourceLeakDetector$TraceRecord> headUpdater = AtomicReferenceFieldUpdater.newUpdater(ResourceLeakDetector$DefaultResourceLeak.class, ResourceLeakDetector$TraceRecord.class, "head");
    private static final AtomicIntegerFieldUpdater<ResourceLeakDetector$DefaultResourceLeak<?>> droppedRecordsUpdater = AtomicIntegerFieldUpdater.newUpdater(ResourceLeakDetector$DefaultResourceLeak.class, "droppedRecords");

    public ResourceLeakDetector$DefaultResourceLeak(Object obj, ReferenceQueue<Object> referenceQueue, Set<ResourceLeakDetector$DefaultResourceLeak<?>> set, Object obj2) {
        super(obj, referenceQueue);
        this.trackedHash = System.identityHashCode(obj);
        set.add(this);
        headUpdater.set(this, obj2 == null ? new ResourceLeakDetector$TraceRecord(ResourceLeakDetector$TraceRecord.access$100()) : new ResourceLeakDetector$TraceRecord(ResourceLeakDetector$TraceRecord.access$100(), obj2));
        this.allLeaks = set;
    }

    private String generateReport(ResourceLeakDetector$TraceRecord resourceLeakDetector$TraceRecord) {
        if (resourceLeakDetector$TraceRecord == null) {
            return "";
        }
        int i = droppedRecordsUpdater.get(this);
        int i2 = 1;
        int iAccess$300 = ResourceLeakDetector$TraceRecord.access$300(resourceLeakDetector$TraceRecord) + 1;
        StringBuilder sb = new StringBuilder(iAccess$300 * 2048);
        String str = StringUtil.NEWLINE;
        sb.append(str);
        sb.append("Recent access records: ");
        sb.append(str);
        HashSet hashSet = new HashSet(iAccess$300);
        int i3 = 0;
        while (resourceLeakDetector$TraceRecord != ResourceLeakDetector$TraceRecord.access$100()) {
            String string = resourceLeakDetector$TraceRecord.toString();
            if (!hashSet.add(string)) {
                i3++;
            } else if (ResourceLeakDetector$TraceRecord.access$400(resourceLeakDetector$TraceRecord) == ResourceLeakDetector$TraceRecord.access$100()) {
                sb.append("Created at:");
                sb.append(StringUtil.NEWLINE);
                sb.append(string);
            } else {
                sb.append('#');
                sb.append(i2);
                sb.append(':');
                sb.append(StringUtil.NEWLINE);
                sb.append(string);
                i2++;
            }
            resourceLeakDetector$TraceRecord = ResourceLeakDetector$TraceRecord.access$400(resourceLeakDetector$TraceRecord);
        }
        if (i3 > 0) {
            sb.append(": ");
            sb.append(i3);
            sb.append(" leak records were discarded because they were duplicates");
            sb.append(StringUtil.NEWLINE);
        }
        if (i > 0) {
            sb.append(": ");
            sb.append(i);
            sb.append(" leak records were discarded because the leak record count is targeted to ");
            sb.append(ResourceLeakDetector.access$200());
            sb.append(". Use system property io.netty.leakDetection.targetRecords to increase the limit.");
            sb.append(StringUtil.NEWLINE);
        }
        sb.setLength(sb.length() - StringUtil.NEWLINE.length());
        return sb.toString();
    }

    private static void reachabilityFence0(Object obj) {
        if (obj != null) {
            synchronized (obj) {
            }
        }
    }

    private void record0(Object obj) {
        AtomicReferenceFieldUpdater<ResourceLeakDetector$DefaultResourceLeak<?>, ResourceLeakDetector$TraceRecord> atomicReferenceFieldUpdater;
        ResourceLeakDetector$TraceRecord resourceLeakDetector$TraceRecord;
        boolean z;
        ResourceLeakDetector$TraceRecord resourceLeakDetector$TraceRecordAccess$400;
        if (ResourceLeakDetector.access$200() > 0) {
            do {
                atomicReferenceFieldUpdater = headUpdater;
                resourceLeakDetector$TraceRecord = atomicReferenceFieldUpdater.get(this);
                if (resourceLeakDetector$TraceRecord == null) {
                    return;
                }
                int iAccess$300 = ResourceLeakDetector$TraceRecord.access$300(resourceLeakDetector$TraceRecord) + 1;
                z = false;
                if (iAccess$300 >= ResourceLeakDetector.access$200()) {
                    boolean z2 = PlatformDependent.threadLocalRandom().nextInt(1 << Math.min(iAccess$300 - ResourceLeakDetector.access$200(), 30)) != 0;
                    resourceLeakDetector$TraceRecordAccess$400 = z2 ? ResourceLeakDetector$TraceRecord.access$400(resourceLeakDetector$TraceRecord) : resourceLeakDetector$TraceRecord;
                    z = z2;
                } else {
                    resourceLeakDetector$TraceRecordAccess$400 = resourceLeakDetector$TraceRecord;
                }
            } while (!j1.a(atomicReferenceFieldUpdater, this, resourceLeakDetector$TraceRecord, obj != null ? new ResourceLeakDetector$TraceRecord(resourceLeakDetector$TraceRecordAccess$400, obj) : new ResourceLeakDetector$TraceRecord(resourceLeakDetector$TraceRecordAccess$400)));
            if (z) {
                droppedRecordsUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // io.netty.util.ResourceLeak
    public boolean close() {
        if (!this.allLeaks.remove(this)) {
            return false;
        }
        clear();
        headUpdater.set(this, null);
        return true;
    }

    public boolean dispose() {
        clear();
        return this.allLeaks.remove(this);
    }

    public String getReportAndClearRecords() {
        return generateReport(headUpdater.getAndSet(this, null));
    }

    @Override // io.netty.util.ResourceLeakTracker, io.netty.util.ResourceLeak
    public void record() {
        record0(null);
    }

    public String toString() {
        return generateReport(headUpdater.get(this));
    }

    @Override // io.netty.util.ResourceLeakTracker, io.netty.util.ResourceLeak
    public void record(Object obj) {
        record0(obj);
    }

    @Override // io.netty.util.ResourceLeakTracker
    public boolean close(T t) {
        try {
            return close();
        } finally {
            reachabilityFence0(t);
        }
    }
}

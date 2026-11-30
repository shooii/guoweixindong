package defpackage;

import java.lang.ref.ReferenceQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class dr2$m extends ReentrantLock {
    volatile int count;
    final dr2 map;
    int modCount;
    final AtomicInteger readCount = new AtomicInteger();

    @CheckForNull
    volatile AtomicReferenceArray<dr2$i> table;
    int threshold;

    public dr2$m(dr2 dr2Var, int i) {
        this.map = dr2Var;
        initTable(newEntryArray(i));
    }

    public static <K, V, E extends dr2$i> boolean isCollected(E e) {
        return e.getValue() == null;
    }

    public abstract dr2$i castForTesting(dr2$i dr2_i);

    public void clear() {
        if (this.count != 0) {
            lock();
            try {
                AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
                for (int i = 0; i < atomicReferenceArray.length(); i++) {
                    atomicReferenceArray.set(i, null);
                }
                maybeClearReferenceQueues();
                this.readCount.set(0);
                this.modCount++;
                this.count = 0;
            } finally {
                unlock();
            }
        }
    }

    public <T> void clearReferenceQueue(ReferenceQueue<T> referenceQueue) {
        while (referenceQueue.poll() != null) {
        }
    }

    public boolean clearValueForTesting(Object obj, int i, dr2$e0 dr2_e0) {
        lock();
        try {
            AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            dr2$i dr2_i = atomicReferenceArray.get(length);
            for (dr2$i dr2_iC = dr2_i; dr2_iC != null; dr2_iC = dr2_iC.c()) {
                Object key = dr2_iC.getKey();
                if (dr2_iC.b() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    if (((dr2$d0) dr2_iC).a() != dr2_e0) {
                        return false;
                    }
                    atomicReferenceArray.set(length, removeFromChain(dr2_i, dr2_iC));
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
        }
    }

    public boolean containsKey(Object obj, int i) {
        try {
            boolean z = false;
            if (this.count == 0) {
                return false;
            }
            dr2$i liveEntry = getLiveEntry(obj, i);
            if (liveEntry != null && liveEntry.getValue() != null) {
                z = true;
            }
            return z;
        } finally {
            postReadCleanup();
        }
    }

    public boolean containsValue(Object obj) {
        try {
            if (this.count != 0) {
                AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
                int length = atomicReferenceArray.length();
                for (int i = 0; i < length; i++) {
                    for (dr2$i dr2_iC = atomicReferenceArray.get(i); dr2_iC != null; dr2_iC = dr2_iC.c()) {
                        Object liveValue = getLiveValue(dr2_iC);
                        if (liveValue != null && this.map.valueEquivalence().equivalent(obj, liveValue)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } finally {
            postReadCleanup();
        }
    }

    @CheckForNull
    public dr2$i copyEntry(dr2$i dr2_i, dr2$i dr2_i2) {
        return this.map.entryHelper.f(self(), dr2_i, dr2_i2);
    }

    public dr2$i copyForTesting(dr2$i dr2_i, @CheckForNull dr2$i dr2_i2) {
        return this.map.entryHelper.f(self(), castForTesting(dr2_i), castForTesting(dr2_i2));
    }

    public void drainKeyReferenceQueue(ReferenceQueue<Object> referenceQueue) {
        int i = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            this.map.reclaimKey((dr2$i) objPoll);
            i++;
        } while (i != 16);
    }

    public void drainValueReferenceQueue(ReferenceQueue<Object> referenceQueue) {
        int i = 0;
        do {
            Object objPoll = referenceQueue.poll();
            if (objPoll == null) {
                return;
            }
            this.map.reclaimValue((dr2$e0) objPoll);
            i++;
        } while (i != 16);
    }

    public void expand() {
        AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
        int length = atomicReferenceArray.length();
        if (length >= 1073741824) {
            return;
        }
        int i = this.count;
        AtomicReferenceArray<dr2$i> atomicReferenceArrayNewEntryArray = newEntryArray(length << 1);
        this.threshold = (atomicReferenceArrayNewEntryArray.length() * 3) / 4;
        int length2 = atomicReferenceArrayNewEntryArray.length() - 1;
        for (int i2 = 0; i2 < length; i2++) {
            dr2$i dr2_iC = atomicReferenceArray.get(i2);
            if (dr2_iC != null) {
                dr2$i dr2_iC2 = dr2_iC.c();
                int iB = dr2_iC.b() & length2;
                if (dr2_iC2 == null) {
                    atomicReferenceArrayNewEntryArray.set(iB, dr2_iC);
                } else {
                    dr2$i dr2_i = dr2_iC;
                    while (dr2_iC2 != null) {
                        int iB2 = dr2_iC2.b() & length2;
                        if (iB2 != iB) {
                            dr2_i = dr2_iC2;
                            iB = iB2;
                        }
                        dr2_iC2 = dr2_iC2.c();
                    }
                    atomicReferenceArrayNewEntryArray.set(iB, dr2_i);
                    while (dr2_iC != dr2_i) {
                        int iB3 = dr2_iC.b() & length2;
                        dr2$i dr2_iCopyEntry = copyEntry(dr2_iC, atomicReferenceArrayNewEntryArray.get(iB3));
                        if (dr2_iCopyEntry != null) {
                            atomicReferenceArrayNewEntryArray.set(iB3, dr2_iCopyEntry);
                        } else {
                            i--;
                        }
                        dr2_iC = dr2_iC.c();
                    }
                }
            }
        }
        this.table = atomicReferenceArrayNewEntryArray;
        this.count = i;
    }

    @CheckForNull
    public Object get(Object obj, int i) {
        try {
            dr2$i liveEntry = getLiveEntry(obj, i);
            if (liveEntry == null) {
                return null;
            }
            Object value = liveEntry.getValue();
            if (value == null) {
                tryDrainReferenceQueues();
            }
            return value;
        } finally {
            postReadCleanup();
        }
    }

    @CheckForNull
    public dr2$i getEntry(Object obj, int i) {
        if (this.count == 0) {
            return null;
        }
        for (dr2$i first = getFirst(i); first != null; first = first.c()) {
            if (first.b() == i) {
                Object key = first.getKey();
                if (key == null) {
                    tryDrainReferenceQueues();
                } else if (this.map.keyEquivalence.equivalent(obj, key)) {
                    return first;
                }
            }
        }
        return null;
    }

    @CheckForNull
    public dr2$i getFirst(int i) {
        AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
        return atomicReferenceArray.get(i & (atomicReferenceArray.length() - 1));
    }

    public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
        throw new AssertionError();
    }

    @CheckForNull
    public dr2$i getLiveEntry(Object obj, int i) {
        return getEntry(obj, i);
    }

    @CheckForNull
    public Object getLiveValue(dr2$i dr2_i) {
        if (dr2_i.getKey() == null) {
            tryDrainReferenceQueues();
            return null;
        }
        Object value = dr2_i.getValue();
        if (value != null) {
            return value;
        }
        tryDrainReferenceQueues();
        return null;
    }

    @CheckForNull
    public Object getLiveValueForTesting(dr2$i dr2_i) {
        return getLiveValue(castForTesting(dr2_i));
    }

    public ReferenceQueue<Object> getValueReferenceQueueForTesting() {
        throw new AssertionError();
    }

    public dr2$e0 getWeakValueReferenceForTesting(dr2$i dr2_i) {
        throw new AssertionError();
    }

    public void initTable(AtomicReferenceArray<dr2$i> atomicReferenceArray) {
        this.threshold = (atomicReferenceArray.length() * 3) / 4;
        this.table = atomicReferenceArray;
    }

    public AtomicReferenceArray<dr2$i> newEntryArray(int i) {
        return new AtomicReferenceArray<>(i);
    }

    public dr2$i newEntryForTesting(Object obj, int i, @CheckForNull dr2$i dr2_i) {
        return this.map.entryHelper.c(self(), obj, i, castForTesting(dr2_i));
    }

    public dr2$e0 newWeakValueReferenceForTesting(dr2$i dr2_i, Object obj) {
        throw new AssertionError();
    }

    public void postReadCleanup() {
        if ((this.readCount.incrementAndGet() & 63) == 0) {
            runCleanup();
        }
    }

    public void preWriteCleanup() {
        runLockedCleanup();
    }

    @CheckForNull
    public Object put(Object obj, int i, Object obj2, boolean z) {
        lock();
        try {
            preWriteCleanup();
            int i2 = this.count + 1;
            if (i2 > this.threshold) {
                expand();
                i2 = this.count + 1;
            }
            AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            dr2$i dr2_i = atomicReferenceArray.get(length);
            for (dr2$i dr2_iC = dr2_i; dr2_iC != null; dr2_iC = dr2_iC.c()) {
                Object key = dr2_iC.getKey();
                if (dr2_iC.b() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    Object value = dr2_iC.getValue();
                    if (value == null) {
                        this.modCount++;
                        setValue(dr2_iC, obj2);
                        this.count = this.count;
                        return null;
                    }
                    if (z) {
                        return value;
                    }
                    this.modCount++;
                    setValue(dr2_iC, obj2);
                    return value;
                }
            }
            this.modCount++;
            dr2$i dr2_iC2 = this.map.entryHelper.c(self(), obj, i, dr2_i);
            setValue(dr2_iC2, obj2);
            atomicReferenceArray.set(length, dr2_iC2);
            this.count = i2;
            return null;
        } finally {
            unlock();
        }
    }

    public boolean reclaimKey(dr2$i dr2_i, int i) {
        lock();
        try {
            AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
            int length = i & (atomicReferenceArray.length() - 1);
            dr2$i dr2_i2 = atomicReferenceArray.get(length);
            for (dr2$i dr2_iC = dr2_i2; dr2_iC != null; dr2_iC = dr2_iC.c()) {
                if (dr2_iC == dr2_i) {
                    this.modCount++;
                    dr2$i dr2_iRemoveFromChain = removeFromChain(dr2_i2, dr2_iC);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, dr2_iRemoveFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
        }
    }

    public boolean reclaimValue(Object obj, int i, dr2$e0 dr2_e0) {
        lock();
        try {
            AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            dr2$i dr2_i = atomicReferenceArray.get(length);
            for (dr2$i dr2_iC = dr2_i; dr2_iC != null; dr2_iC = dr2_iC.c()) {
                Object key = dr2_iC.getKey();
                if (dr2_iC.b() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    if (((dr2$d0) dr2_iC).a() != dr2_e0) {
                        return false;
                    }
                    this.modCount++;
                    dr2$i dr2_iRemoveFromChain = removeFromChain(dr2_i, dr2_iC);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, dr2_iRemoveFromChain);
                    this.count = i2;
                    return true;
                }
            }
            return false;
        } finally {
            unlock();
        }
    }

    public boolean remove(Object obj, int i, Object obj2) {
        lock();
        try {
            preWriteCleanup();
            AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            dr2$i dr2_i = atomicReferenceArray.get(length);
            dr2$i dr2_iC = dr2_i;
            while (true) {
                boolean z = false;
                if (dr2_iC == null) {
                    return false;
                }
                Object key = dr2_iC.getKey();
                if (dr2_iC.b() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    if (this.map.valueEquivalence().equivalent(obj2, dr2_iC.getValue())) {
                        z = true;
                    } else if (!isCollected(dr2_iC)) {
                        return false;
                    }
                    this.modCount++;
                    dr2$i dr2_iRemoveFromChain = removeFromChain(dr2_i, dr2_iC);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, dr2_iRemoveFromChain);
                    this.count = i2;
                    return z;
                }
                dr2_iC = dr2_iC.c();
            }
        } finally {
            unlock();
        }
    }

    public boolean removeEntryForTesting(dr2$i dr2_i) {
        int iB = dr2_i.b();
        AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
        int length = iB & (atomicReferenceArray.length() - 1);
        dr2$i dr2_i2 = atomicReferenceArray.get(length);
        for (dr2$i dr2_iC = dr2_i2; dr2_iC != null; dr2_iC = dr2_iC.c()) {
            if (dr2_iC == dr2_i) {
                this.modCount++;
                dr2$i dr2_iRemoveFromChain = removeFromChain(dr2_i2, dr2_iC);
                int i = this.count - 1;
                atomicReferenceArray.set(length, dr2_iRemoveFromChain);
                this.count = i;
                return true;
            }
        }
        return false;
    }

    @CheckForNull
    public dr2$i removeFromChain(dr2$i dr2_i, dr2$i dr2_i2) {
        int i = this.count;
        dr2$i dr2_iC = dr2_i2.c();
        while (dr2_i != dr2_i2) {
            dr2$i dr2_iCopyEntry = copyEntry(dr2_i, dr2_iC);
            if (dr2_iCopyEntry != null) {
                dr2_iC = dr2_iCopyEntry;
            } else {
                i--;
            }
            dr2_i = dr2_i.c();
        }
        this.count = i;
        return dr2_iC;
    }

    @CheckForNull
    public dr2$i removeFromChainForTesting(dr2$i dr2_i, dr2$i dr2_i2) {
        return removeFromChain(castForTesting(dr2_i), castForTesting(dr2_i2));
    }

    public boolean removeTableEntryForTesting(dr2$i dr2_i) {
        return removeEntryForTesting(castForTesting(dr2_i));
    }

    public boolean replace(Object obj, int i, Object obj2, Object obj3) {
        lock();
        try {
            preWriteCleanup();
            AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            dr2$i dr2_i = atomicReferenceArray.get(length);
            for (dr2$i dr2_iC = dr2_i; dr2_iC != null; dr2_iC = dr2_iC.c()) {
                Object key = dr2_iC.getKey();
                if (dr2_iC.b() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    Object value = dr2_iC.getValue();
                    if (value != null) {
                        if (!this.map.valueEquivalence().equivalent(obj2, value)) {
                            return false;
                        }
                        this.modCount++;
                        setValue(dr2_iC, obj3);
                        return true;
                    }
                    if (isCollected(dr2_iC)) {
                        this.modCount++;
                        dr2$i dr2_iRemoveFromChain = removeFromChain(dr2_i, dr2_iC);
                        int i2 = this.count - 1;
                        atomicReferenceArray.set(length, dr2_iRemoveFromChain);
                        this.count = i2;
                    }
                    return false;
                }
            }
            return false;
        } finally {
            unlock();
        }
    }

    public void runCleanup() {
        runLockedCleanup();
    }

    public void runLockedCleanup() {
        if (tryLock()) {
            try {
                maybeDrainReferenceQueues();
                this.readCount.set(0);
            } finally {
                unlock();
            }
        }
    }

    public abstract dr2$m self();

    public void setTableEntryForTesting(int i, dr2$i dr2_i) {
        this.table.set(i, castForTesting(dr2_i));
    }

    public void setValue(dr2$i dr2_i, Object obj) {
        this.map.entryHelper.b(self(), dr2_i, obj);
    }

    public void setValueForTesting(dr2$i dr2_i, Object obj) {
        this.map.entryHelper.b(self(), castForTesting(dr2_i), obj);
    }

    public void setWeakValueReferenceForTesting(dr2$i dr2_i, dr2$e0 dr2_e0) {
        throw new AssertionError();
    }

    public void tryDrainReferenceQueues() {
        if (tryLock()) {
            try {
                maybeDrainReferenceQueues();
            } finally {
                unlock();
            }
        }
    }

    public void maybeClearReferenceQueues() {
    }

    public void maybeDrainReferenceQueues() {
    }

    @CheckForNull
    public Object remove(Object obj, int i) {
        lock();
        try {
            preWriteCleanup();
            AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            dr2$i dr2_i = atomicReferenceArray.get(length);
            for (dr2$i dr2_iC = dr2_i; dr2_iC != null; dr2_iC = dr2_iC.c()) {
                Object key = dr2_iC.getKey();
                if (dr2_iC.b() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    Object value = dr2_iC.getValue();
                    if (value == null && !isCollected(dr2_iC)) {
                        return null;
                    }
                    this.modCount++;
                    dr2$i dr2_iRemoveFromChain = removeFromChain(dr2_i, dr2_iC);
                    int i2 = this.count - 1;
                    atomicReferenceArray.set(length, dr2_iRemoveFromChain);
                    this.count = i2;
                    return value;
                }
            }
            return null;
        } finally {
            unlock();
        }
    }

    @CheckForNull
    public Object replace(Object obj, int i, Object obj2) {
        lock();
        try {
            preWriteCleanup();
            AtomicReferenceArray<dr2$i> atomicReferenceArray = this.table;
            int length = (atomicReferenceArray.length() - 1) & i;
            dr2$i dr2_i = atomicReferenceArray.get(length);
            for (dr2$i dr2_iC = dr2_i; dr2_iC != null; dr2_iC = dr2_iC.c()) {
                Object key = dr2_iC.getKey();
                if (dr2_iC.b() == i && key != null && this.map.keyEquivalence.equivalent(obj, key)) {
                    Object value = dr2_iC.getValue();
                    if (value == null) {
                        if (isCollected(dr2_iC)) {
                            this.modCount++;
                            dr2$i dr2_iRemoveFromChain = removeFromChain(dr2_i, dr2_iC);
                            int i2 = this.count - 1;
                            atomicReferenceArray.set(length, dr2_iRemoveFromChain);
                            this.count = i2;
                        }
                        return null;
                    }
                    this.modCount++;
                    setValue(dr2_iC, obj2);
                    return value;
                }
            }
            return null;
        } finally {
            unlock();
        }
    }
}

package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dr2 extends AbstractMap implements ConcurrentMap, Serializable {
    static final int CONTAINS_VALUE_RETRIES = 3;
    static final int DRAIN_MAX = 16;
    static final int DRAIN_THRESHOLD = 63;
    static final int MAXIMUM_CAPACITY = 1073741824;
    static final int MAX_SEGMENTS = 65536;
    static final dr2$e0 UNSET_WEAK_VALUE_REFERENCE = new dr2$a();
    private static final long serialVersionUID = 5;
    final int concurrencyLevel;
    final transient dr2$j entryHelper;

    @CheckForNull
    transient Set<Map$Entry<Object, Object>> entrySet;
    final y81 keyEquivalence;

    @CheckForNull
    transient Set<Object> keySet;
    final transient int segmentMask;
    final transient int segmentShift;
    final transient dr2$m[] segments;

    @CheckForNull
    transient Collection<Object> values;

    private dr2(cr2 cr2Var, dr2$j dr2_j) {
        this.concurrencyLevel = Math.min(cr2Var.b(), MAX_SEGMENTS);
        this.keyEquivalence = cr2Var.d();
        this.entryHelper = dr2_j;
        int iMin = Math.min(cr2Var.c(), MAXIMUM_CAPACITY);
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        int i4 = 1;
        while (i4 < this.concurrencyLevel) {
            i3++;
            i4 <<= 1;
        }
        this.segmentShift = 32 - i3;
        this.segmentMask = i4 - 1;
        this.segments = newSegmentArray(i4);
        int i5 = iMin / i4;
        while (i2 < (i4 * i5 < iMin ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        while (true) {
            dr2$m[] dr2_mArr = this.segments;
            if (i >= dr2_mArr.length) {
                return;
            }
            dr2_mArr[i] = createSegment(i2);
            i++;
        }
    }

    public static <K, V> dr2 create(cr2 cr2Var) {
        dr2$o dr2_oE = cr2Var.e();
        dr2$o dr2_o = dr2$o.STRONG;
        if (dr2_oE == dr2_o && cr2Var.f() == dr2_o) {
            return new dr2(cr2Var, dr2$r$a.h());
        }
        if (cr2Var.e() == dr2_o && cr2Var.f() == dr2$o.WEAK) {
            return new dr2(cr2Var, dr2$t$a.h());
        }
        dr2$o dr2_oE2 = cr2Var.e();
        dr2$o dr2_o2 = dr2$o.WEAK;
        if (dr2_oE2 == dr2_o2 && cr2Var.f() == dr2_o) {
            return new dr2(cr2Var, dr2$z$a.h());
        }
        if (cr2Var.e() == dr2_o2 && cr2Var.f() == dr2_o2) {
            return new dr2(cr2Var, dr2$b0$a.h());
        }
        mj5.a();
        return null;
    }

    public static <K> dr2 createWithDummyValues(cr2 cr2Var) {
        dr2$o dr2_oE = cr2Var.e();
        dr2$o dr2_o = dr2$o.STRONG;
        if (dr2_oE == dr2_o && cr2Var.f() == dr2_o) {
            return new dr2(cr2Var, dr2$p$a.h());
        }
        dr2$o dr2_oE2 = cr2Var.e();
        dr2$o dr2_o2 = dr2$o.WEAK;
        if (dr2_oE2 == dr2_o2 && cr2Var.f() == dr2_o) {
            return new dr2(cr2Var, dr2$x$a.h());
        }
        if (cr2Var.f() == dr2_o2) {
            xm5.a("Map cannot have both weak and dummy values");
            return null;
        }
        mj5.a();
        return null;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializationProxy");
    }

    public static int rehash(int i) {
        int i2 = i + ((i << 15) ^ (-12931));
        int i3 = i2 ^ (i2 >>> 10);
        int i4 = i3 + (i3 << 3);
        int i5 = i4 ^ (i4 >>> 6);
        int i6 = i5 + (i5 << 2) + (i5 << 14);
        return i6 ^ (i6 >>> 16);
    }

    public static <K, V, E extends dr2$i> dr2$e0 unsetWeakValueReference() {
        return UNSET_WEAK_VALUE_REFERENCE;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        for (dr2$m dr2_m : this.segments) {
            dr2_m.clear();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        if (obj == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).containsKey(obj, iHash);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [int] */
    /* JADX WARN: Type inference failed for: r13v3 */
    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        dr2$m[] dr2_mArr = this.segments;
        long j = -1;
        int i = 0;
        while (i < 3) {
            int length = dr2_mArr.length;
            long j2 = 0;
            for (?? r10 = z; r10 < length; r10++) {
                dr2$m dr2_m = dr2_mArr[r10];
                int i2 = dr2_m.count;
                AtomicReferenceArray<dr2$i> atomicReferenceArray = dr2_m.table;
                for (?? r13 = z; r13 < atomicReferenceArray.length(); r13++) {
                    dr2$i dr2_iC = atomicReferenceArray.get(r13);
                    while (dr2_iC != null) {
                        Object liveValue = dr2_m.getLiveValue(dr2_iC);
                        boolean z2 = z;
                        if (liveValue != null && valueEquivalence().equivalent(obj, liveValue)) {
                            return true;
                        }
                        dr2_iC = dr2_iC.c();
                        z = z2;
                    }
                }
                j2 += (long) dr2_m.modCount;
                z = z;
            }
            boolean z3 = z;
            if (j2 == j) {
                return z3;
            }
            i++;
            j = j2;
            z = z3;
        }
        return z;
    }

    public dr2$i copyEntry(dr2$i dr2_i, dr2$i dr2_i2) {
        return segmentFor(dr2_i.b()).copyEntry(dr2_i, dr2_i2);
    }

    public dr2$m createSegment(int i) {
        return this.entryHelper.d(this, i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map$Entry<Object, Object>> entrySet() {
        Set<Map$Entry<Object, Object>> set = this.entrySet;
        if (set != null) {
            return set;
        }
        dr2$g dr2_g = new dr2$g(this);
        this.entrySet = dr2_g;
        return dr2_g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public Object get(@CheckForNull Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).get(obj, iHash);
    }

    @CheckForNull
    public dr2$i getEntry(@CheckForNull Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).getEntry(obj, iHash);
    }

    @CheckForNull
    public Object getLiveValue(dr2$i dr2_i) {
        if (dr2_i.getKey() == null) {
            return null;
        }
        return dr2_i.getValue();
    }

    public int hash(Object obj) {
        return rehash(this.keyEquivalence.hash(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        dr2$m[] dr2_mArr = this.segments;
        long j = 0;
        for (int i = 0; i < dr2_mArr.length; i++) {
            if (dr2_mArr[i].count != 0) {
                return false;
            }
            j += (long) dr2_mArr[i].modCount;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < dr2_mArr.length; i2++) {
            if (dr2_mArr[i2].count != 0) {
                return false;
            }
            j -= (long) dr2_mArr[i2].modCount;
        }
        return j == 0;
    }

    public boolean isLiveForTesting(dr2$i dr2_i) {
        return segmentFor(dr2_i.b()).getLiveValueForTesting(dr2_i) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        dr2$l dr2_l = new dr2$l(this);
        this.keySet = dr2_l;
        return dr2_l;
    }

    public dr2$o keyStrength() {
        return this.entryHelper.e();
    }

    public final dr2$m[] newSegmentArray(int i) {
        return new dr2$m[i];
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public Object put(Object obj, Object obj2) {
        fw3.n(obj);
        fw3.n(obj2);
        int iHash = hash(obj);
        return segmentFor(iHash).put(obj, iHash, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map<Object, Object> map) {
        for (Map$Entry<Object, Object> map$Entry : map.entrySet()) {
            put(map$Entry.getKey(), map$Entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CheckForNull
    public Object putIfAbsent(Object obj, Object obj2) {
        fw3.n(obj);
        fw3.n(obj2);
        int iHash = hash(obj);
        return segmentFor(iHash).put(obj, iHash, obj2, true);
    }

    public void reclaimKey(dr2$i dr2_i) {
        int iB = dr2_i.b();
        segmentFor(iB).reclaimKey(dr2_i, iB);
    }

    public void reclaimValue(dr2$e0 dr2_e0) {
        dr2$i dr2_iA = dr2_e0.a();
        int iB = dr2_iA.b();
        segmentFor(iB).reclaimValue(dr2_iA.getKey(), iB, dr2_e0);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash, obj2);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public boolean replace(Object obj, @CheckForNull Object obj2, Object obj3) {
        fw3.n(obj);
        fw3.n(obj3);
        if (obj2 == null) {
            return false;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).replace(obj, iHash, obj2, obj3);
    }

    public dr2$m segmentFor(int i) {
        return this.segments[this.segmentMask & (i >>> this.segmentShift)];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        long j = 0;
        for (dr2$m dr2_m : this.segments) {
            j += (long) dr2_m.count;
        }
        return qc2.m(j);
    }

    public y81 valueEquivalence() {
        return this.entryHelper.a().defaultEquivalence();
    }

    public dr2$o valueStrength() {
        return this.entryHelper.a();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<Object> values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        dr2$w dr2_w = new dr2$w(this);
        this.values = dr2_w;
        return dr2_w;
    }

    public Object writeReplace() {
        return new dr2$n(this.entryHelper.e(), this.entryHelper.a(), this.keyEquivalence, this.entryHelper.a().defaultEquivalence(), this.concurrencyLevel, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public Object remove(@CheckForNull Object obj) {
        if (obj == null) {
            return null;
        }
        int iHash = hash(obj);
        return segmentFor(iHash).remove(obj, iHash);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    @CheckForNull
    public Object replace(Object obj, Object obj2) {
        fw3.n(obj);
        fw3.n(obj2);
        int iHash = hash(obj);
        return segmentFor(iHash).replace(obj, iHash, obj2);
    }
}

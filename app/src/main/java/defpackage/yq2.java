package defpackage;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class yq2 implements Map, Serializable, ai2 {
    public static final yq2$a Companion = new yq2$a(null);
    private static final yq2 Empty;
    private static final int INITIAL_CAPACITY = 8;
    private static final int INITIAL_MAX_PROBE_DISTANCE = 2;
    private static final int MAGIC = -1640531527;
    private static final int TOMBSTONE = -1;
    private zq2 entriesView;
    private int[] hashArray;
    private int hashShift;
    private boolean isReadOnly;
    private Object[] keysArray;
    private ar2 keysView;
    private int length;
    private int maxProbeDistance;
    private int modCount;
    private int[] presenceArray;
    private int size;
    private Object[] valuesArray;
    private br2 valuesView;

    static {
        yq2 yq2Var = new yq2(0);
        yq2Var.isReadOnly = true;
        Empty = yq2Var;
    }

    private yq2(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i, int i2) {
        this.keysArray = objArr;
        this.valuesArray = objArr2;
        this.presenceArray = iArr;
        this.hashArray = iArr2;
        this.maxProbeDistance = i;
        this.length = i2;
        this.hashShift = yq2$a.b(Companion, getHashSize());
    }

    public static final /* synthetic */ Object[] access$allocateValuesArray(yq2 yq2Var) {
        return yq2Var.allocateValuesArray();
    }

    public static final /* synthetic */ yq2 access$getEmpty$cp() {
        return Empty;
    }

    public static final /* synthetic */ Object[] access$getKeysArray$p(yq2 yq2Var) {
        return yq2Var.keysArray;
    }

    public static final /* synthetic */ int access$getLength$p(yq2 yq2Var) {
        return yq2Var.length;
    }

    public static final /* synthetic */ int access$getModCount$p(yq2 yq2Var) {
        return yq2Var.modCount;
    }

    public static final /* synthetic */ int[] access$getPresenceArray$p(yq2 yq2Var) {
        return yq2Var.presenceArray;
    }

    public static final /* synthetic */ Object[] access$getValuesArray$p(yq2 yq2Var) {
        return yq2Var.valuesArray;
    }

    public static final /* synthetic */ void access$removeEntryAt(yq2 yq2Var, int i) {
        yq2Var.removeEntryAt(i);
    }

    private final Object[] allocateValuesArray() {
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrD = pl2.d(getCapacity$kotlin_stdlib());
        this.valuesArray = objArrD;
        return objArrD;
    }

    private final void compact(boolean z) {
        int i;
        Object[] objArr = this.valuesArray;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.length;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.presenceArray;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.keysArray;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.hashArray[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        pl2.g(this.keysArray, i3, i);
        if (objArr != null) {
            pl2.g(objArr, i3, this.length);
        }
        this.length = i3;
    }

    private final boolean contentEquals(Map<?, ?> map) {
        return size() == map.size() && containsAllEntries$kotlin_stdlib(map.entrySet());
    }

    private final void ensureCapacity(int i) {
        if (i < 0) {
            throw new OutOfMemoryError();
        }
        if (i > getCapacity$kotlin_stdlib()) {
            int iE = x0.Companion.e(getCapacity$kotlin_stdlib(), i);
            this.keysArray = pl2.e(this.keysArray, iE);
            Object[] objArr = this.valuesArray;
            this.valuesArray = objArr != null ? pl2.e(objArr, iE) : null;
            this.presenceArray = Arrays.copyOf(this.presenceArray, iE);
            int iA = yq2$a.a(Companion, iE);
            if (iA > getHashSize()) {
                rehash(iA);
            }
        }
    }

    private final void ensureExtraCapacity(int i) {
        if (shouldCompact(i)) {
            compact(true);
        } else {
            ensureCapacity(this.length + i);
        }
    }

    private final int findKey(Object obj) {
        int iHash = hash(obj);
        int i = this.maxProbeDistance;
        while (true) {
            int i2 = this.hashArray[iHash];
            if (i2 == 0) {
                return -1;
            }
            if (i2 > 0) {
                int i3 = i2 - 1;
                if (nc2.a(this.keysArray[i3], obj)) {
                    return i3;
                }
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iHash = iHash == 0 ? getHashSize() - 1 : iHash - 1;
        }
    }

    private final int findValue(Object obj) {
        int i = this.length;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.presenceArray[i] >= 0) {
                Object[] objArr = this.valuesArray;
                objArr.getClass();
                if (nc2.a(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    private final int getHashSize() {
        return this.hashArray.length;
    }

    private final int hash(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * MAGIC) >>> this.hashShift;
    }

    private final boolean putAllEntries(Collection<? extends Map$Entry<Object, Object>> collection) {
        boolean z = false;
        if (collection.isEmpty()) {
            return false;
        }
        ensureExtraCapacity(collection.size());
        Iterator<? extends Map$Entry<Object, Object>> it = collection.iterator();
        while (it.hasNext()) {
            if (putEntry(it.next())) {
                z = true;
            }
        }
        return z;
    }

    private final boolean putEntry(Map$Entry<Object, Object> map$Entry) {
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(map$Entry.getKey());
        Object[] objArrAllocateValuesArray = allocateValuesArray();
        if (iAddKey$kotlin_stdlib >= 0) {
            objArrAllocateValuesArray[iAddKey$kotlin_stdlib] = map$Entry.getValue();
            return true;
        }
        int i = (-iAddKey$kotlin_stdlib) - 1;
        if (nc2.a(map$Entry.getValue(), objArrAllocateValuesArray[i])) {
            return false;
        }
        objArrAllocateValuesArray[i] = map$Entry.getValue();
        return true;
    }

    private final boolean putRehash(int i) {
        int iHash = hash(this.keysArray[i]);
        int i2 = this.maxProbeDistance;
        while (true) {
            int[] iArr = this.hashArray;
            if (iArr[iHash] == 0) {
                iArr[iHash] = i + 1;
                this.presenceArray[i] = iHash;
                return true;
            }
            i2--;
            if (i2 < 0) {
                return false;
            }
            iHash = iHash == 0 ? getHashSize() - 1 : iHash - 1;
        }
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final void registerModification() {
        this.modCount++;
    }

    private final void rehash(int i) {
        registerModification();
        int i2 = 0;
        if (this.length > size()) {
            compact(false);
        }
        this.hashArray = new int[i];
        this.hashShift = yq2$a.b(Companion, i);
        while (i2 < this.length) {
            int i3 = i2 + 1;
            if (!putRehash(i2)) {
                uk5.a("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                return;
            }
            i2 = i3;
        }
    }

    private final void removeEntryAt(int i) {
        pl2.f(this.keysArray, i);
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            pl2.f(objArr, i);
        }
        removeHashAt(this.presenceArray[i]);
        this.presenceArray[i] = -1;
        this.size = size() - 1;
        registerModification();
    }

    private final void removeHashAt(int i) {
        int iC = l34.c(this.maxProbeDistance * 2, getHashSize() / 2);
        int i2 = 0;
        int i3 = i;
        do {
            i = i == 0 ? getHashSize() - 1 : i - 1;
            i2++;
            int i4 = this.maxProbeDistance;
            int[] iArr = this.hashArray;
            if (i2 > i4) {
                iArr[i3] = 0;
                return;
            }
            int i5 = iArr[i];
            if (i5 == 0) {
                iArr[i3] = 0;
                return;
            }
            if (i5 < 0) {
                iArr[i3] = -1;
            } else {
                int i6 = i5 - 1;
                if (((hash(this.keysArray[i6]) - i) & (getHashSize() - 1)) >= i2) {
                    this.hashArray[i3] = i5;
                    this.presenceArray[i6] = i3;
                }
                iC--;
            }
            i3 = i;
            i2 = 0;
            iC--;
        } while (iC >= 0);
        this.hashArray[i3] = -1;
    }

    private final boolean shouldCompact(int i) {
        int capacity$kotlin_stdlib = getCapacity$kotlin_stdlib();
        int i2 = this.length;
        int i3 = capacity$kotlin_stdlib - i2;
        int size = i2 - size();
        return i3 < i && i3 + size >= i && size >= getCapacity$kotlin_stdlib() / 4;
    }

    private final Object writeReplace() throws NotSerializableException {
        if (this.isReadOnly) {
            return new ue4(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int addKey$kotlin_stdlib(Object obj) {
        checkIsMutable$kotlin_stdlib();
        while (true) {
            int iHash = hash(obj);
            int iC = l34.c(this.maxProbeDistance * 2, getHashSize() / 2);
            int i = 0;
            while (true) {
                int i2 = this.hashArray[iHash];
                if (i2 <= 0) {
                    if (this.length >= getCapacity$kotlin_stdlib()) {
                        ensureExtraCapacity(1);
                        break;
                    }
                    int i3 = this.length;
                    int i4 = i3 + 1;
                    this.length = i4;
                    this.keysArray[i3] = obj;
                    this.presenceArray[i3] = iHash;
                    this.hashArray[iHash] = i4;
                    this.size = size() + 1;
                    registerModification();
                    if (i > this.maxProbeDistance) {
                        this.maxProbeDistance = i;
                    }
                    return i3;
                }
                if (nc2.a(this.keysArray[i2 - 1], obj)) {
                    return -i2;
                }
                i++;
                if (i > iC) {
                    rehash(getHashSize() * 2);
                    break;
                }
                iHash = iHash == 0 ? getHashSize() - 1 : iHash - 1;
            }
        }
    }

    public final Map<Object, Object> build() {
        checkIsMutable$kotlin_stdlib();
        this.isReadOnly = true;
        if (size() > 0) {
            return this;
        }
        yq2 yq2Var = Empty;
        yq2Var.getClass();
        return yq2Var;
    }

    public final void checkIsMutable$kotlin_stdlib() {
        if (this.isReadOnly) {
            p71.a();
        }
    }

    @Override // java.util.Map
    public void clear() {
        checkIsMutable$kotlin_stdlib();
        int i = this.length - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.presenceArray;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.hashArray[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        pl2.g(this.keysArray, 0, this.length);
        Object[] objArr = this.valuesArray;
        if (objArr != null) {
            pl2.g(objArr, 0, this.length);
        }
        this.size = 0;
        this.length = 0;
        registerModification();
    }

    public final boolean containsAllEntries$kotlin_stdlib(Collection<?> collection) {
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!containsEntry$kotlin_stdlib((Map$Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final boolean containsEntry$kotlin_stdlib(Map$Entry<Object, Object> map$Entry) {
        map$Entry.getClass();
        int iFindKey = findKey(map$Entry.getKey());
        if (iFindKey < 0) {
            return false;
        }
        Object[] objArr = this.valuesArray;
        objArr.getClass();
        return nc2.a(objArr[iFindKey], map$Entry.getValue());
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return findKey(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return findValue(obj) >= 0;
    }

    public final yq2$b entriesIterator$kotlin_stdlib() {
        return new yq2$b(this);
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Map$Entry<Object, Object>> entrySet() {
        return getEntries();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && contentEquals((Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iFindKey = findKey(obj);
        if (iFindKey < 0) {
            return null;
        }
        Object[] objArr = this.valuesArray;
        objArr.getClass();
        return objArr[iFindKey];
    }

    public final int getCapacity$kotlin_stdlib() {
        return this.keysArray.length;
    }

    public Set<Map$Entry<Object, Object>> getEntries() {
        zq2 zq2Var = this.entriesView;
        if (zq2Var != null) {
            return zq2Var;
        }
        zq2 zq2Var2 = new zq2(this);
        this.entriesView = zq2Var2;
        return zq2Var2;
    }

    public Set<Object> getKeys() {
        ar2 ar2Var = this.keysView;
        if (ar2Var != null) {
            return ar2Var;
        }
        ar2 ar2Var2 = new ar2(this);
        this.keysView = ar2Var2;
        return ar2Var2;
    }

    public int getSize() {
        return this.size;
    }

    public Collection<Object> getValues() {
        br2 br2Var = this.valuesView;
        if (br2Var != null) {
            return br2Var;
        }
        br2 br2Var2 = new br2(this);
        this.valuesView = br2Var2;
        return br2Var2;
    }

    @Override // java.util.Map
    public int hashCode() {
        yq2$b yq2_bEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int iJ = 0;
        while (yq2_bEntriesIterator$kotlin_stdlib.hasNext()) {
            iJ += yq2_bEntriesIterator$kotlin_stdlib.j();
        }
        return iJ;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    public final boolean isReadOnly$kotlin_stdlib() {
        return this.isReadOnly;
    }

    @Override // java.util.Map
    public final /* bridge */ Set<Object> keySet() {
        return getKeys();
    }

    public final yq2$e keysIterator$kotlin_stdlib() {
        return new yq2$e(this);
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        checkIsMutable$kotlin_stdlib();
        int iAddKey$kotlin_stdlib = addKey$kotlin_stdlib(obj);
        Object[] objArrAllocateValuesArray = allocateValuesArray();
        if (iAddKey$kotlin_stdlib >= 0) {
            objArrAllocateValuesArray[iAddKey$kotlin_stdlib] = obj2;
            return null;
        }
        int i = (-iAddKey$kotlin_stdlib) - 1;
        Object obj3 = objArrAllocateValuesArray[i];
        objArrAllocateValuesArray[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map<Object, Object> map) {
        map.getClass();
        checkIsMutable$kotlin_stdlib();
        putAllEntries(map.entrySet());
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(obj);
        if (iFindKey < 0) {
            return null;
        }
        Object[] objArr = this.valuesArray;
        objArr.getClass();
        Object obj2 = objArr[iFindKey];
        removeEntryAt(iFindKey);
        return obj2;
    }

    public final boolean removeEntry$kotlin_stdlib(Map$Entry<Object, Object> map$Entry) {
        map$Entry.getClass();
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(map$Entry.getKey());
        if (iFindKey < 0) {
            return false;
        }
        Object[] objArr = this.valuesArray;
        objArr.getClass();
        if (!nc2.a(objArr[iFindKey], map$Entry.getValue())) {
            return false;
        }
        removeEntryAt(iFindKey);
        return true;
    }

    public final boolean removeKey$kotlin_stdlib(Object obj) {
        checkIsMutable$kotlin_stdlib();
        int iFindKey = findKey(obj);
        if (iFindKey < 0) {
            return false;
        }
        removeEntryAt(iFindKey);
        return true;
    }

    public final boolean removeValue$kotlin_stdlib(Object obj) {
        checkIsMutable$kotlin_stdlib();
        int iFindValue = findValue(obj);
        if (iFindValue < 0) {
            return false;
        }
        removeEntryAt(iFindValue);
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return getSize();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((size() * 3) + 2);
        sb.append("{");
        yq2$b yq2_bEntriesIterator$kotlin_stdlib = entriesIterator$kotlin_stdlib();
        int i = 0;
        while (yq2_bEntriesIterator$kotlin_stdlib.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            yq2_bEntriesIterator$kotlin_stdlib.i(sb);
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection<Object> values() {
        return getValues();
    }

    public final yq2$f valuesIterator$kotlin_stdlib() {
        return new yq2$f(this);
    }

    public yq2() {
        this(8);
    }

    public yq2(int i) {
        this(pl2.d(i), null, new int[i], new int[yq2$a.a(Companion, i)], 2, 0);
    }
}

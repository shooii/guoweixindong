package defpackage;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cg0 extends AbstractMap implements Serializable {
    static final double HASH_FLOODING_FPP = 0.001d;
    private static final int MAX_HASH_BUCKET_LENGTH = 9;
    private static final Object NOT_FOUND = new Object();

    @CheckForNull
    transient int[] entries;

    @CheckForNull
    private transient Set<Map$Entry<Object, Object>> entrySetView;

    @CheckForNull
    private transient Set<Object> keySetView;

    @CheckForNull
    transient Object[] keys;
    private transient int metadata;
    private transient int size;

    @CheckForNull
    private transient Object table;

    @CheckForNull
    transient Object[] values;

    @CheckForNull
    private transient Collection<Object> valuesView;

    public cg0() {
        init(3);
    }

    public static /* synthetic */ int access$000(cg0 cg0Var) {
        return cg0Var.metadata;
    }

    public static /* synthetic */ Object access$100(cg0 cg0Var, int i) {
        return cg0Var.key(i);
    }

    public static /* synthetic */ Object[] access$1000(cg0 cg0Var) {
        return cg0Var.requireKeys();
    }

    public static /* synthetic */ Object[] access$1100(cg0 cg0Var) {
        return cg0Var.requireValues();
    }

    public static /* synthetic */ int access$1210(cg0 cg0Var) {
        int i = cg0Var.size;
        cg0Var.size = i - 1;
        return i;
    }

    public static /* synthetic */ void access$1300(cg0 cg0Var, int i, Object obj) {
        cg0Var.setValue(i, obj);
    }

    public static /* synthetic */ Object access$200(cg0 cg0Var, Object obj) {
        return cg0Var.removeHelper(obj);
    }

    public static /* synthetic */ Object access$300() {
        return NOT_FOUND;
    }

    public static /* synthetic */ int access$500(cg0 cg0Var, Object obj) {
        return cg0Var.indexOf(obj);
    }

    public static /* synthetic */ Object access$600(cg0 cg0Var, int i) {
        return cg0Var.value(i);
    }

    public static /* synthetic */ int access$700(cg0 cg0Var) {
        return cg0Var.hashTableMask();
    }

    public static /* synthetic */ Object access$800(cg0 cg0Var) {
        return cg0Var.requireTable();
    }

    public static /* synthetic */ int[] access$900(cg0 cg0Var) {
        return cg0Var.requireEntries();
    }

    public static <K, V> cg0 create() {
        return new cg0();
    }

    public static <K, V> cg0 createWithExpectedSize(int i) {
        return new cg0(i);
    }

    private int entry(int i) {
        return requireEntries()[i];
    }

    private int hashTableMask() {
        return (1 << (this.metadata & 31)) - 1;
    }

    private int indexOf(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return -1;
        }
        int iC = qz1.c(obj);
        int iHashTableMask = hashTableMask();
        int iH = eg0.h(requireTable(), iC & iHashTableMask);
        if (iH == 0) {
            return -1;
        }
        int iB = eg0.b(iC, iHashTableMask);
        do {
            int i = iH - 1;
            int iEntry = entry(i);
            if (eg0.b(iEntry, iHashTableMask) == iB && ci3.a(obj, key(i))) {
                return i;
            }
            iH = eg0.c(iEntry, iHashTableMask);
        } while (iH != 0);
        return -1;
    }

    private Object key(int i) {
        return requireKeys()[i];
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            bg0.a("Invalid size: ", i);
            return;
        }
        init(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private Object removeHelper(@CheckForNull Object obj) {
        if (needsAllocArrays()) {
            return NOT_FOUND;
        }
        int iHashTableMask = hashTableMask();
        int iF = eg0.f(obj, null, iHashTableMask, requireTable(), requireEntries(), requireKeys(), null);
        if (iF == -1) {
            return NOT_FOUND;
        }
        Object objValue = value(iF);
        moveLastEntry(iF, iHashTableMask);
        this.size--;
        incrementModCount();
        return objValue;
    }

    private int[] requireEntries() {
        int[] iArr = this.entries;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    private Object[] requireKeys() {
        Object[] objArr = this.keys;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private Object requireTable() {
        Object obj = this.table;
        Objects.requireNonNull(obj);
        return obj;
    }

    private Object[] requireValues() {
        Object[] objArr = this.values;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    private void resizeMeMaybe(int i) {
        int iMin;
        int length = requireEntries().length;
        if (i <= length || (iMin = Math.min(1073741823, (Math.max(1, length >>> 1) + length) | 1)) == length) {
            return;
        }
        resizeEntries(iMin);
    }

    private int resizeTable(int i, int i2, int i3, int i4) {
        Object objA = eg0.a(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            eg0.i(objA, i3 & i5, i4 + 1);
        }
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        for (int i6 = 0; i6 <= i; i6++) {
            int iH = eg0.h(objRequireTable, i6);
            while (iH != 0) {
                int i7 = iH - 1;
                int i8 = iArrRequireEntries[i7];
                int iB = eg0.b(i8, i) | i6;
                int i9 = iB & i5;
                int iH2 = eg0.h(objA, i9);
                eg0.i(objA, i9, iH);
                iArrRequireEntries[i7] = eg0.d(iB, iH2, i5);
                iH = eg0.c(i8, i);
            }
        }
        this.table = objA;
        setHashTableMask(i5);
        return i5;
    }

    private void setEntry(int i, int i2) {
        requireEntries()[i] = i2;
    }

    private void setHashTableMask(int i) {
        this.metadata = eg0.d(this.metadata, 32 - Integer.numberOfLeadingZeros(i), 31);
    }

    private void setKey(int i, Object obj) {
        requireKeys()[i] = obj;
    }

    private void setValue(int i, Object obj) {
        requireValues()[i] = obj;
    }

    private Object value(int i) {
        return requireValues()[i];
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Iterator<Map$Entry<Object, Object>> itEntrySetIterator = entrySetIterator();
        while (itEntrySetIterator.hasNext()) {
            Map$Entry<Object, Object> next = itEntrySetIterator.next();
            objectOutputStream.writeObject(next.getKey());
            objectOutputStream.writeObject(next.getValue());
        }
    }

    public int adjustAfterRemove(int i, int i2) {
        return i - 1;
    }

    public int allocArrays() {
        fw3.t(needsAllocArrays(), "Arrays already allocated");
        int i = this.metadata;
        int iJ = eg0.j(i);
        this.table = eg0.a(iJ);
        setHashTableMask(iJ - 1);
        this.entries = new int[i];
        this.keys = new Object[i];
        this.values = new Object[i];
        return i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        if (needsAllocArrays()) {
            return;
        }
        incrementModCount();
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            this.metadata = qc2.g(size(), 3, 1073741823);
            mapDelegateOrNull.clear();
            this.table = null;
            this.size = 0;
            return;
        }
        Arrays.fill(requireKeys(), 0, this.size, (Object) null);
        Arrays.fill(requireValues(), 0, this.size, (Object) null);
        eg0.g(requireTable());
        Arrays.fill(requireEntries(), 0, this.size, 0);
        this.size = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsKey(obj);
        }
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsValue(@CheckForNull Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.containsValue(obj);
        }
        for (int i = 0; i < this.size; i++) {
            if (ci3.a(obj, value(i))) {
                return true;
            }
        }
        return false;
    }

    public Map<Object, Object> convertToHashFloodingResistantImplementation() {
        Map<Object, Object> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(hashTableMask() + 1);
        int iFirstEntryIndex = firstEntryIndex();
        while (iFirstEntryIndex >= 0) {
            mapCreateHashFloodingResistantDelegate.put(key(iFirstEntryIndex), value(iFirstEntryIndex));
            iFirstEntryIndex = getSuccessor(iFirstEntryIndex);
        }
        this.table = mapCreateHashFloodingResistantDelegate;
        this.entries = null;
        this.keys = null;
        this.values = null;
        incrementModCount();
        return mapCreateHashFloodingResistantDelegate;
    }

    public Set<Map$Entry<Object, Object>> createEntrySet() {
        return new cg0$d(this);
    }

    public Map<Object, Object> createHashFloodingResistantDelegate(int i) {
        return new LinkedHashMap(i, 1.0f);
    }

    public Set<Object> createKeySet() {
        return new cg0$f(this);
    }

    public Collection<Object> createValues() {
        return new cg0$h(this);
    }

    @CheckForNull
    public Map<Object, Object> delegateOrNull() {
        Object obj = this.table;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Map$Entry<Object, Object>> entrySet() {
        Set<Map$Entry<Object, Object>> set = this.entrySetView;
        if (set != null) {
            return set;
        }
        Set<Map$Entry<Object, Object>> setCreateEntrySet = createEntrySet();
        this.entrySetView = setCreateEntrySet;
        return setCreateEntrySet;
    }

    public Iterator<Map$Entry<Object, Object>> entrySetIterator() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.entrySet().iterator() : new cg0$b(this);
    }

    public int firstEntryIndex() {
        return isEmpty() ? -1 : 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public Object get(@CheckForNull Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.get(obj);
        }
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return null;
        }
        accessEntry(iIndexOf);
        return value(iIndexOf);
    }

    public int getSuccessor(int i) {
        int i2 = i + 1;
        if (i2 < this.size) {
            return i2;
        }
        return -1;
    }

    public void incrementModCount() {
        this.metadata += 32;
    }

    public void init(int i) {
        fw3.e(i >= 0, "Expected size must be >= 0");
        this.metadata = qc2.g(i, 1, 1073741823);
    }

    public void insertEntry(int i, Object obj, Object obj2, int i2, int i3) {
        setEntry(i, eg0.d(i2, 0, i3));
        setKey(i, obj);
        setValue(i, obj2);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set<Object> keySet() {
        Set<Object> set = this.keySetView;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.keySetView = setCreateKeySet;
        return setCreateKeySet;
    }

    public Iterator<Object> keySetIterator() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.keySet().iterator() : new cg0$a(this);
    }

    public void moveLastEntry(int i, int i2) {
        Object objRequireTable = requireTable();
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrRequireKeys[i] = null;
            objArrRequireValues[i] = null;
            iArrRequireEntries[i] = 0;
            return;
        }
        Object obj = objArrRequireKeys[i3];
        objArrRequireKeys[i] = obj;
        objArrRequireValues[i] = objArrRequireValues[i3];
        objArrRequireKeys[i3] = null;
        objArrRequireValues[i3] = null;
        iArrRequireEntries[i] = iArrRequireEntries[i3];
        iArrRequireEntries[i3] = 0;
        int iC = qz1.c(obj) & i2;
        int iH = eg0.h(objRequireTable, iC);
        if (iH == size) {
            eg0.i(objRequireTable, iC, i + 1);
            return;
        }
        while (true) {
            int i4 = iH - 1;
            int i5 = iArrRequireEntries[i4];
            int iC2 = eg0.c(i5, i2);
            if (iC2 == size) {
                iArrRequireEntries[i4] = eg0.d(i5, i + 1, i2);
                return;
            }
            iH = iC2;
        }
    }

    public boolean needsAllocArrays() {
        return this.table == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public Object put(Object obj, Object obj2) {
        if (needsAllocArrays()) {
            allocArrays();
        }
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.put(obj, obj2);
        }
        int[] iArrRequireEntries = requireEntries();
        Object[] objArrRequireKeys = requireKeys();
        Object[] objArrRequireValues = requireValues();
        int i = this.size;
        int i2 = i + 1;
        int iC = qz1.c(obj);
        int iHashTableMask = hashTableMask();
        int i3 = iC & iHashTableMask;
        int iH = eg0.h(requireTable(), i3);
        if (iH != 0) {
            int iB = eg0.b(iC, iHashTableMask);
            int i4 = 0;
            while (true) {
                int i5 = iH - 1;
                int i6 = iArrRequireEntries[i5];
                if (eg0.b(i6, iHashTableMask) == iB && ci3.a(obj, objArrRequireKeys[i5])) {
                    Object obj3 = objArrRequireValues[i5];
                    objArrRequireValues[i5] = obj2;
                    accessEntry(i5);
                    return obj3;
                }
                int iC2 = eg0.c(i6, iHashTableMask);
                i4++;
                if (iC2 == 0) {
                    if (i4 < 9) {
                        if (i2 <= iHashTableMask) {
                            iArrRequireEntries[i5] = eg0.d(i6, i2, iHashTableMask);
                            break;
                        }
                        iHashTableMask = resizeTable(iHashTableMask, eg0.e(iHashTableMask), iC, i);
                        break;
                    }
                    return convertToHashFloodingResistantImplementation().put(obj, obj2);
                }
                iH = iC2;
            }
        } else if (i2 > iHashTableMask) {
            iHashTableMask = resizeTable(iHashTableMask, eg0.e(iHashTableMask), iC, i);
        } else {
            eg0.i(requireTable(), i3, i2);
        }
        int i7 = iHashTableMask;
        resizeMeMaybe(i2);
        insertEntry(i, obj, obj2, iC, i7);
        this.size = i2;
        incrementModCount();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public Object remove(@CheckForNull Object obj) {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.remove(obj);
        }
        Object objRemoveHelper = removeHelper(obj);
        if (objRemoveHelper == NOT_FOUND) {
            return null;
        }
        return objRemoveHelper;
    }

    public void resizeEntries(int i) {
        this.entries = Arrays.copyOf(requireEntries(), i);
        this.keys = Arrays.copyOf(requireKeys(), i);
        this.values = Arrays.copyOf(requireValues(), i);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.size() : this.size;
    }

    public void trimToSize() {
        if (needsAllocArrays()) {
            return;
        }
        Map<? extends Object, ? extends Object> mapDelegateOrNull = delegateOrNull();
        if (mapDelegateOrNull != null) {
            Map<Object, Object> mapCreateHashFloodingResistantDelegate = createHashFloodingResistantDelegate(size());
            mapCreateHashFloodingResistantDelegate.putAll(mapDelegateOrNull);
            this.table = mapCreateHashFloodingResistantDelegate;
            return;
        }
        int i = this.size;
        if (i < requireEntries().length) {
            resizeEntries(i);
        }
        int iJ = eg0.j(i);
        int iHashTableMask = hashTableMask();
        if (iJ < iHashTableMask) {
            resizeTable(iHashTableMask, iJ, 0, 0);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Collection<Object> values() {
        Collection<Object> collection = this.valuesView;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.valuesView = collectionCreateValues;
        return collectionCreateValues;
    }

    public Iterator<Object> valuesIterator() {
        Map<Object, Object> mapDelegateOrNull = delegateOrNull();
        return mapDelegateOrNull != null ? mapDelegateOrNull.values().iterator() : new cg0$c(this);
    }

    public cg0(int i) {
        init(i);
    }

    public void accessEntry(int i) {
    }
}

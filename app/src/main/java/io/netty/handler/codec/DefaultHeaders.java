package io.netty.handler.codec;

import defpackage.j34;
import defpackage.pt0;
import io.netty.handler.codec.Headers;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map$Entry;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHeaders<K, V, T extends Headers<K, V, T>> implements Headers<K, V, T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int HASH_CODE_SEED = -1028477387;
    private final DefaultHeaders$HeaderEntry<K, V>[] entries;
    private final byte hashMask;
    private final HashingStrategy<K> hashingStrategy;
    protected final DefaultHeaders$HeaderEntry<K, V> head;
    private final DefaultHeaders$NameValidator<K> nameValidator;
    int size;
    private final ValueConverter<V> valueConverter;
    private final DefaultHeaders$ValueValidator<V> valueValidator;

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, DefaultHeaders$NameValidator<K> defaultHeaders$NameValidator, int i, DefaultHeaders$ValueValidator<V> defaultHeaders$ValueValidator) {
        this.valueConverter = (ValueConverter) ObjectUtil.checkNotNull(valueConverter, "valueConverter");
        this.nameValidator = (DefaultHeaders$NameValidator) ObjectUtil.checkNotNull(defaultHeaders$NameValidator, "nameValidator");
        this.hashingStrategy = (HashingStrategy) ObjectUtil.checkNotNull(hashingStrategy, "nameHashingStrategy");
        this.valueValidator = (DefaultHeaders$ValueValidator) ObjectUtil.checkNotNull(defaultHeaders$ValueValidator, "valueValidator");
        DefaultHeaders$HeaderEntry<K, V>[] defaultHeaders$HeaderEntryArr = new DefaultHeaders$HeaderEntry[MathUtil.findNextPositivePowerOfTwo(Math.max(2, Math.min(i, 128)))];
        this.entries = defaultHeaders$HeaderEntryArr;
        this.hashMask = (byte) (defaultHeaders$HeaderEntryArr.length - 1);
        this.head = new DefaultHeaders$HeaderEntry<>();
    }

    public static /* synthetic */ HashingStrategy access$100(DefaultHeaders defaultHeaders) {
        return defaultHeaders.hashingStrategy;
    }

    public static /* synthetic */ DefaultHeaders$HeaderEntry[] access$200(DefaultHeaders defaultHeaders) {
        return defaultHeaders.entries;
    }

    public static /* synthetic */ int access$300(DefaultHeaders defaultHeaders, int i) {
        return defaultHeaders.index(i);
    }

    private void add0(int i, int i2, K k, V v) {
        DefaultHeaders$HeaderEntry<K, V>[] defaultHeaders$HeaderEntryArr = this.entries;
        defaultHeaders$HeaderEntryArr[i2] = newHeaderEntry(i, k, v, defaultHeaders$HeaderEntryArr[i2]);
        this.size++;
    }

    private V fromBoolean(K k, boolean z) {
        try {
            return this.valueConverter.convertBoolean(z);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert boolean value for header '", k, e);
            return null;
        }
    }

    private V fromByte(K k, byte b) {
        try {
            return this.valueConverter.convertByte(b);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert byte value for header '", k, e);
            return null;
        }
    }

    private V fromChar(K k, char c) {
        try {
            return this.valueConverter.convertChar(c);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert char value for header '", k, e);
            return null;
        }
    }

    private V fromDouble(K k, double d) {
        try {
            return this.valueConverter.convertDouble(d);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert double value for header '", k, e);
            return null;
        }
    }

    private V fromFloat(K k, float f) {
        try {
            return this.valueConverter.convertFloat(f);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert float value for header '", k, e);
            return null;
        }
    }

    private V fromInt(K k, int i) {
        try {
            return this.valueConverter.convertInt(i);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert int value for header '", k, e);
            return null;
        }
    }

    private V fromLong(K k, long j) {
        try {
            return this.valueConverter.convertLong(j);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert long value for header '", k, e);
            return null;
        }
    }

    private V fromObject(K k, Object obj) {
        try {
            return this.valueConverter.convertObject(ObjectUtil.checkNotNull(obj, "value"));
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert object value for header '", k, e);
            return null;
        }
    }

    private V fromShort(K k, short s) {
        try {
            return this.valueConverter.convertShort(s);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert short value for header '", k, e);
            return null;
        }
    }

    private V fromTimeMillis(K k, long j) {
        try {
            return this.valueConverter.convertTimeMillis(j);
        } catch (IllegalArgumentException e) {
            pt0.a("Failed to convert millsecond value for header '", k, e);
            return null;
        }
    }

    private int index(int i) {
        return this.hashMask & i;
    }

    private V remove0(int i, int i2, K k) {
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.entries[i2];
        V v = null;
        if (defaultHeaders$HeaderEntry == null) {
            return null;
        }
        for (DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry2 = defaultHeaders$HeaderEntry.next; defaultHeaders$HeaderEntry2 != null; defaultHeaders$HeaderEntry2 = defaultHeaders$HeaderEntry.next) {
            if (defaultHeaders$HeaderEntry2.hash == i && this.hashingStrategy.equals(k, defaultHeaders$HeaderEntry2.key)) {
                v = defaultHeaders$HeaderEntry2.value;
                defaultHeaders$HeaderEntry.next = defaultHeaders$HeaderEntry2.next;
                defaultHeaders$HeaderEntry2.remove();
                this.size--;
            } else {
                defaultHeaders$HeaderEntry = defaultHeaders$HeaderEntry2;
            }
        }
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry3 = this.entries[i2];
        if (defaultHeaders$HeaderEntry3.hash == i && this.hashingStrategy.equals(k, defaultHeaders$HeaderEntry3.key)) {
            if (v == null) {
                v = defaultHeaders$HeaderEntry3.value;
            }
            this.entries[i2] = defaultHeaders$HeaderEntry3.next;
            defaultHeaders$HeaderEntry3.remove();
            this.size--;
        }
        return v;
    }

    private boolean toBoolean(K k, V v) {
        try {
            return this.valueConverter.convertToBoolean(v);
        } catch (IllegalArgumentException unused) {
            j34.a("Failed to convert header value to boolean for header '", k, 39);
            return false;
        }
    }

    private byte toByte(K k, V v) {
        try {
            return this.valueConverter.convertToByte(v);
        } catch (IllegalArgumentException unused) {
            j34.a("Failed to convert header value to byte for header '", k, 39);
            return (byte) 0;
        }
    }

    private char toChar(K k, V v) {
        try {
            return this.valueConverter.convertToChar(v);
        } catch (IllegalArgumentException unused) {
            j34.a("Failed to convert header value to char for header '", k, 39);
            return (char) 0;
        }
    }

    private double toDouble(K k, V v) {
        try {
            return this.valueConverter.convertToDouble(v);
        } catch (IllegalArgumentException unused) {
            j34.a("Failed to convert header value to double for header '", k, 39);
            return 0.0d;
        }
    }

    private float toFloat(K k, V v) {
        try {
            return this.valueConverter.convertToFloat(v);
        } catch (IllegalArgumentException unused) {
            j34.a("Failed to convert header value to float for header '", k, 39);
            return 0.0f;
        }
    }

    private int toInt(K k, V v) {
        try {
            return this.valueConverter.convertToInt(v);
        } catch (IllegalArgumentException unused) {
            j34.a("Failed to convert header value to int for header '", k, 39);
            return 0;
        }
    }

    private long toLong(K k, V v) {
        try {
            return this.valueConverter.convertToLong(v);
        } catch (IllegalArgumentException unused) {
            j34.a("Failed to convert header value to long for header '", k, 39);
            return 0L;
        }
    }

    private short toShort(K k, V v) {
        try {
            return this.valueConverter.convertToShort(v);
        } catch (IllegalArgumentException unused) {
            j34.a("Failed to convert header value to short for header '", k, 39);
            return (short) 0;
        }
    }

    private long toTimeMillis(K k, V v) {
        try {
            return this.valueConverter.convertToTimeMillis(v);
        } catch (IllegalArgumentException unused) {
            j34.a("Failed to convert header value to millsecond for header '", k, 39);
            return 0L;
        }
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k, Iterable<? extends V> iterable) {
        validateName(this.nameValidator, true, k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        for (V v : iterable) {
            validateValue(this.valueValidator, k, v);
            add0(iHashCode, iIndex, k, v);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T addBoolean(K k, boolean z) {
        return (T) add(k, fromBoolean(k, z));
    }

    @Override // io.netty.handler.codec.Headers
    public T addByte(K k, byte b) {
        return (T) add(k, fromByte(k, b));
    }

    @Override // io.netty.handler.codec.Headers
    public T addChar(K k, char c) {
        return (T) add(k, fromChar(k, c));
    }

    @Override // io.netty.handler.codec.Headers
    public T addDouble(K k, double d) {
        return (T) add(k, fromDouble(k, d));
    }

    @Override // io.netty.handler.codec.Headers
    public T addFloat(K k, float f) {
        return (T) add(k, fromFloat(k, f));
    }

    public void addImpl(Headers<? extends K, ? extends V, ?> headers) {
        if (!(headers instanceof DefaultHeaders)) {
            for (Map$Entry<? extends K, ? extends V> map$Entry : headers) {
                add(map$Entry.getKey(), map$Entry.getValue());
            }
            return;
        }
        DefaultHeaders defaultHeaders = (DefaultHeaders) headers;
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = defaultHeaders.head.after;
        if (defaultHeaders.hashingStrategy == this.hashingStrategy && defaultHeaders.nameValidator == this.nameValidator) {
            while (defaultHeaders$HeaderEntry != defaultHeaders.head) {
                int i = defaultHeaders$HeaderEntry.hash;
                add0(i, index(i), defaultHeaders$HeaderEntry.key, defaultHeaders$HeaderEntry.value);
                defaultHeaders$HeaderEntry = defaultHeaders$HeaderEntry.after;
            }
        } else {
            while (defaultHeaders$HeaderEntry != defaultHeaders.head) {
                add(defaultHeaders$HeaderEntry.key, defaultHeaders$HeaderEntry.value);
                defaultHeaders$HeaderEntry = defaultHeaders$HeaderEntry.after;
            }
        }
    }

    @Override // io.netty.handler.codec.Headers
    public T addInt(K k, int i) {
        return (T) add(k, fromInt(k, i));
    }

    @Override // io.netty.handler.codec.Headers
    public T addLong(K k, long j) {
        return (T) add(k, fromLong(k, j));
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k, Iterable<?> iterable) {
        Iterator<?> it = iterable.iterator();
        while (it.hasNext()) {
            addObject(k, it.next());
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T addShort(K k, short s) {
        return (T) add(k, fromShort(k, s));
    }

    @Override // io.netty.handler.codec.Headers
    public T addTimeMillis(K k, long j) {
        return (T) add(k, fromTimeMillis(k, j));
    }

    @Override // io.netty.handler.codec.Headers
    public T clear() {
        Arrays.fill(this.entries, (Object) null);
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.head;
        defaultHeaders$HeaderEntry.after = defaultHeaders$HeaderEntry;
        defaultHeaders$HeaderEntry.before = defaultHeaders$HeaderEntry;
        this.size = 0;
        return (T) thisT();
    }

    public final boolean contains(K k, V v, HashingStrategy<? super V> hashingStrategy) {
        ObjectUtil.checkNotNull(k, "name");
        int iHashCode = this.hashingStrategy.hashCode(k);
        for (DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.entries[index(iHashCode)]; defaultHeaders$HeaderEntry != null; defaultHeaders$HeaderEntry = defaultHeaders$HeaderEntry.next) {
            if (defaultHeaders$HeaderEntry.hash == iHashCode && this.hashingStrategy.equals(k, defaultHeaders$HeaderEntry.key) && hashingStrategy.equals(v, defaultHeaders$HeaderEntry.value)) {
                return true;
            }
        }
        return false;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsBoolean(K k, boolean z) {
        return contains(k, fromBoolean(k, z));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsByte(K k, byte b) {
        return contains(k, fromByte(k, b));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsChar(K k, char c) {
        return contains(k, fromChar(k, c));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsDouble(K k, double d) {
        return contains(k, fromDouble(k, d));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsFloat(K k, float f) {
        return contains(k, fromFloat(k, f));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsInt(K k, int i) {
        return contains(k, fromInt(k, i));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsLong(K k, long j) {
        return contains(k, fromLong(k, j));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsObject(K k, Object obj) {
        return contains(k, fromObject(k, obj));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsShort(K k, short s) {
        return contains(k, fromShort(k, s));
    }

    @Override // io.netty.handler.codec.Headers
    public boolean containsTimeMillis(K k, long j) {
        return contains(k, fromTimeMillis(k, j));
    }

    public DefaultHeaders<K, V, T> copy() {
        DefaultHeaders<K, V, T> defaultHeaders = new DefaultHeaders<>(this.hashingStrategy, this.valueConverter, this.nameValidator, this.entries.length);
        defaultHeaders.addImpl(this);
        return defaultHeaders;
    }

    public final boolean equals(Headers<K, V, ?> headers, HashingStrategy<V> hashingStrategy) {
        if (headers.size() != size()) {
            return false;
        }
        if (this == headers) {
            return true;
        }
        for (K k : names()) {
            List<V> all = headers.getAll(k);
            List<V> all2 = getAll(k);
            if (all.size() != all2.size()) {
                return false;
            }
            for (int i = 0; i < all.size(); i++) {
                if (!hashingStrategy.equals(all.get(i), all2.get(i))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k) {
        ObjectUtil.checkNotNull(k, "name");
        int iHashCode = this.hashingStrategy.hashCode(k);
        V v = null;
        for (DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.entries[index(iHashCode)]; defaultHeaders$HeaderEntry != null; defaultHeaders$HeaderEntry = defaultHeaders$HeaderEntry.next) {
            if (defaultHeaders$HeaderEntry.hash == iHashCode && this.hashingStrategy.equals(k, defaultHeaders$HeaderEntry.key)) {
                v = defaultHeaders$HeaderEntry.value;
            }
        }
        return v;
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAll(K k) {
        ObjectUtil.checkNotNull(k, "name");
        LinkedList linkedList = new LinkedList();
        int iHashCode = this.hashingStrategy.hashCode(k);
        for (DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.entries[index(iHashCode)]; defaultHeaders$HeaderEntry != null; defaultHeaders$HeaderEntry = defaultHeaders$HeaderEntry.next) {
            if (defaultHeaders$HeaderEntry.hash == iHashCode && this.hashingStrategy.equals(k, defaultHeaders$HeaderEntry.key)) {
                linkedList.addFirst(defaultHeaders$HeaderEntry.getValue());
            }
        }
        return linkedList;
    }

    @Override // io.netty.handler.codec.Headers
    public List<V> getAllAndRemove(K k) {
        List<V> all = getAll(k);
        remove(k);
        return all;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k) {
        int iHashCode = this.hashingStrategy.hashCode(k);
        return (V) remove0(iHashCode, index(iHashCode), ObjectUtil.checkNotNull(k, "name"));
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBoolean(K k) {
        V v = get(k);
        if (v != null) {
            try {
                return Boolean.valueOf(toBoolean(k, v));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Boolean getBooleanAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Boolean.valueOf(toBoolean(k, andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByte(K k) {
        V v = get(k);
        if (v != null) {
            try {
                return Byte.valueOf(toByte(k, v));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Byte getByteAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Byte.valueOf(toByte(k, andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Character getChar(K k) {
        V v = get(k);
        if (v != null) {
            try {
                return Character.valueOf(toChar(k, v));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Character getCharAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Character.valueOf(toChar(k, andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDouble(K k) {
        V v = get(k);
        if (v != null) {
            try {
                return Double.valueOf(toDouble(k, v));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Double getDoubleAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Double.valueOf(toDouble(k, andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloat(K k) {
        V v = get(k);
        if (v != null) {
            try {
                return Float.valueOf(toFloat(k, v));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Float getFloatAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Float.valueOf(toFloat(k, andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getInt(K k) {
        V v = get(k);
        if (v != null) {
            try {
                return Integer.valueOf(toInt(k, v));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Integer getIntAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Integer.valueOf(toInt(k, andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLong(K k) {
        V v = get(k);
        if (v != null) {
            try {
                return Long.valueOf(toLong(k, v));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getLongAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Long.valueOf(toLong(k, andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShort(K k) {
        V v = get(k);
        if (v != null) {
            try {
                return Short.valueOf(toShort(k, v));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Short getShortAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Short.valueOf(toShort(k, andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillis(K k) {
        V v = get(k);
        if (v != null) {
            try {
                return Long.valueOf(toTimeMillis(k, v));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public Long getTimeMillisAndRemove(K k) {
        V andRemove = getAndRemove(k);
        if (andRemove != null) {
            try {
                return Long.valueOf(toTimeMillis(k, andRemove));
            } catch (RuntimeException unused) {
            }
        }
        return null;
    }

    public final int hashCode(HashingStrategy<V> hashingStrategy) {
        int iHashCode = HASH_CODE_SEED;
        for (K k : names()) {
            iHashCode = (iHashCode * 31) + this.hashingStrategy.hashCode(k);
            List<V> all = getAll(k);
            for (int i = 0; i < all.size(); i++) {
                iHashCode = (iHashCode * 31) + hashingStrategy.hashCode(all.get(i));
            }
        }
        return iHashCode;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean isEmpty() {
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.head;
        return defaultHeaders$HeaderEntry == defaultHeaders$HeaderEntry.after;
    }

    @Override // io.netty.handler.codec.Headers, java.lang.Iterable
    public Iterator<Map$Entry<K, V>> iterator() {
        return new DefaultHeaders$HeaderIterator(this, null);
    }

    public DefaultHeaders$NameValidator<K> nameValidator() {
        return this.nameValidator;
    }

    @Override // io.netty.handler.codec.Headers
    public Set<K> names() {
        if (isEmpty()) {
            return Collections.EMPTY_SET;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(size());
        for (DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry = this.head.after; defaultHeaders$HeaderEntry != this.head; defaultHeaders$HeaderEntry = defaultHeaders$HeaderEntry.after) {
            linkedHashSet.add(defaultHeaders$HeaderEntry.getKey());
        }
        return linkedHashSet;
    }

    public DefaultHeaders$HeaderEntry<K, V> newHeaderEntry(int i, K k, V v, DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry) {
        return new DefaultHeaders$HeaderEntry<>(i, k, v, defaultHeaders$HeaderEntry, this.head);
    }

    @Override // io.netty.handler.codec.Headers
    public boolean remove(K k) {
        return getAndRemove(k) != null;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k, Iterable<? extends V> iterable) {
        V next;
        validateName(this.nameValidator, false, k);
        ObjectUtil.checkNotNull(iterable, "values");
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        Iterator<? extends V> it = iterable.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            validateValue(this.valueValidator, k, next);
            add0(iHashCode, iIndex, k, next);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setAll(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            Iterator<? extends K> it = headers.names().iterator();
            while (it.hasNext()) {
                remove(it.next());
            }
            addImpl(headers);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setBoolean(K k, boolean z) {
        return (T) set(k, fromBoolean(k, z));
    }

    @Override // io.netty.handler.codec.Headers
    public T setByte(K k, byte b) {
        return (T) set(k, fromByte(k, b));
    }

    @Override // io.netty.handler.codec.Headers
    public T setChar(K k, char c) {
        return (T) set(k, fromChar(k, c));
    }

    @Override // io.netty.handler.codec.Headers
    public T setDouble(K k, double d) {
        return (T) set(k, fromDouble(k, d));
    }

    @Override // io.netty.handler.codec.Headers
    public T setFloat(K k, float f) {
        return (T) set(k, fromFloat(k, f));
    }

    @Override // io.netty.handler.codec.Headers
    public T setInt(K k, int i) {
        return (T) set(k, fromInt(k, i));
    }

    @Override // io.netty.handler.codec.Headers
    public T setLong(K k, long j) {
        return (T) set(k, fromLong(k, j));
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k, Iterable<?> iterable) {
        Object next;
        validateName(this.nameValidator, false, k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        Iterator<?> it = iterable.iterator();
        while (it.hasNext() && (next = it.next()) != null) {
            V vFromObject = fromObject(k, next);
            validateValue(this.valueValidator, k, vFromObject);
            add0(iHashCode, iIndex, k, vFromObject);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T setShort(K k, short s) {
        return (T) set(k, fromShort(k, s));
    }

    @Override // io.netty.handler.codec.Headers
    public T setTimeMillis(K k, long j) {
        return (T) set(k, fromTimeMillis(k, j));
    }

    @Override // io.netty.handler.codec.Headers
    public int size() {
        return this.size;
    }

    public String toString() {
        return HeadersUtils.toString(getClass(), iterator(), size());
    }

    public void validateName(DefaultHeaders$NameValidator<K> defaultHeaders$NameValidator, boolean z, K k) {
        defaultHeaders$NameValidator.validateName(k);
    }

    public void validateValue(DefaultHeaders$ValueValidator<V> defaultHeaders$ValueValidator, K k, V v) {
        defaultHeaders$ValueValidator.validate(v);
    }

    public ValueConverter<V> valueConverter() {
        return this.valueConverter;
    }

    public Iterator<V> valueIterator(K k) {
        return new DefaultHeaders$ValueIterator(this, k);
    }

    public DefaultHeaders$ValueValidator<V> valueValidator() {
        return this.valueValidator;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBoolean(K k, boolean z) {
        Boolean bool = getBoolean(k);
        return bool != null ? bool.booleanValue() : z;
    }

    @Override // io.netty.handler.codec.Headers
    public boolean getBooleanAndRemove(K k, boolean z) {
        Boolean booleanAndRemove = getBooleanAndRemove(k);
        return booleanAndRemove != null ? booleanAndRemove.booleanValue() : z;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByte(K k, byte b) {
        Byte b2 = getByte(k);
        return b2 != null ? b2.byteValue() : b;
    }

    @Override // io.netty.handler.codec.Headers
    public byte getByteAndRemove(K k, byte b) {
        Byte byteAndRemove = getByteAndRemove(k);
        return byteAndRemove != null ? byteAndRemove.byteValue() : b;
    }

    @Override // io.netty.handler.codec.Headers
    public char getChar(K k, char c) {
        Character ch = getChar(k);
        return ch != null ? ch.charValue() : c;
    }

    @Override // io.netty.handler.codec.Headers
    public char getCharAndRemove(K k, char c) {
        Character charAndRemove = getCharAndRemove(k);
        return charAndRemove != null ? charAndRemove.charValue() : c;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDouble(K k, double d) {
        Double d2 = getDouble(k);
        return d2 != null ? d2.doubleValue() : d;
    }

    @Override // io.netty.handler.codec.Headers
    public double getDoubleAndRemove(K k, double d) {
        Double doubleAndRemove = getDoubleAndRemove(k);
        return doubleAndRemove != null ? doubleAndRemove.doubleValue() : d;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloat(K k, float f) {
        Float f2 = getFloat(k);
        return f2 != null ? f2.floatValue() : f;
    }

    @Override // io.netty.handler.codec.Headers
    public float getFloatAndRemove(K k, float f) {
        Float floatAndRemove = getFloatAndRemove(k);
        return floatAndRemove != null ? floatAndRemove.floatValue() : f;
    }

    @Override // io.netty.handler.codec.Headers
    public int getInt(K k, int i) {
        Integer num = getInt(k);
        return num != null ? num.intValue() : i;
    }

    @Override // io.netty.handler.codec.Headers
    public int getIntAndRemove(K k, int i) {
        Integer intAndRemove = getIntAndRemove(k);
        return intAndRemove != null ? intAndRemove.intValue() : i;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLong(K k, long j) {
        Long l = getLong(k);
        return l != null ? l.longValue() : j;
    }

    @Override // io.netty.handler.codec.Headers
    public long getLongAndRemove(K k, long j) {
        Long longAndRemove = getLongAndRemove(k);
        return longAndRemove != null ? longAndRemove.longValue() : j;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShort(K k, short s) {
        Short sh = getShort(k);
        return sh != null ? sh.shortValue() : s;
    }

    @Override // io.netty.handler.codec.Headers
    public short getShortAndRemove(K k, short s) {
        Short shortAndRemove = getShortAndRemove(k);
        return shortAndRemove != null ? shortAndRemove.shortValue() : s;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillis(K k, long j) {
        Long timeMillis = getTimeMillis(k);
        return timeMillis != null ? timeMillis.longValue() : j;
    }

    @Override // io.netty.handler.codec.Headers
    public long getTimeMillisAndRemove(K k, long j) {
        Long timeMillisAndRemove = getTimeMillisAndRemove(k);
        return timeMillisAndRemove != null ? timeMillisAndRemove.longValue() : j;
    }

    @Override // io.netty.handler.codec.Headers
    public V getAndRemove(K k, V v) {
        V andRemove = getAndRemove(k);
        return andRemove == null ? v : andRemove;
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k, Object obj) {
        return (T) add(k, fromObject(k, obj));
    }

    @Override // io.netty.handler.codec.Headers
    public T addObject(K k, Object... objArr) {
        for (Object obj : objArr) {
            addObject(k, obj);
        }
        return (T) thisT();
    }

    private T thisT() {
        return this;
    }

    @Override // io.netty.handler.codec.Headers
    public V get(K k, V v) {
        V v2 = get(k);
        return v2 == null ? v : v2;
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k, V v) {
        validateName(this.nameValidator, true, k);
        validateValue(this.valueValidator, k, v);
        ObjectUtil.checkNotNull(v, "value");
        int iHashCode = this.hashingStrategy.hashCode(k);
        add0(iHashCode, index(iHashCode), k, v);
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k, V v) {
        return contains(k, v, HashingStrategy.JAVA_HASHER);
    }

    @Override // io.netty.handler.codec.Headers
    public T add(K k, V... vArr) {
        validateName(this.nameValidator, true, k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        for (V v : vArr) {
            validateValue(this.valueValidator, k, v);
            add0(iHashCode, iIndex, k, v);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public boolean contains(K k) {
        return get(k) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.netty.handler.codec.Headers
    public T setObject(K k, Object obj) {
        return (T) set(k, ObjectUtil.checkNotNull(fromObject(k, obj), "convertedValue"));
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k, V v) {
        validateName(this.nameValidator, false, k);
        validateValue(this.valueValidator, k, v);
        ObjectUtil.checkNotNull(v, "value");
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        add0(iHashCode, iIndex, k, v);
        return (T) thisT();
    }

    public int hashCode() {
        return hashCode(HashingStrategy.JAVA_HASHER);
    }

    @Override // io.netty.handler.codec.Headers
    public T setObject(K k, Object... objArr) {
        validateName(this.nameValidator, false, k);
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        for (Object obj : objArr) {
            if (obj == null) {
                break;
            }
            V vFromObject = fromObject(k, obj);
            validateValue(this.valueValidator, k, vFromObject);
            add0(iHashCode, iIndex, k, vFromObject);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T add(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            addImpl(headers);
            return (T) thisT();
        }
        xm5.a("can't add to itself.");
        return null;
    }

    @Override // io.netty.handler.codec.Headers
    public T set(K k, V... vArr) {
        validateName(this.nameValidator, false, k);
        ObjectUtil.checkNotNull(vArr, "values");
        int iHashCode = this.hashingStrategy.hashCode(k);
        int iIndex = index(iHashCode);
        remove0(iHashCode, iIndex, k);
        for (V v : vArr) {
            if (v == null) {
                break;
            }
            validateValue(this.valueValidator, k, v);
            add0(iHashCode, iIndex, k, v);
        }
        return (T) thisT();
    }

    @Override // io.netty.handler.codec.Headers
    public T set(Headers<? extends K, ? extends V, ?> headers) {
        if (headers != this) {
            clear();
            addImpl(headers);
        }
        return (T) thisT();
    }

    public DefaultHeaders(ValueConverter<V> valueConverter, DefaultHeaders$NameValidator<K> defaultHeaders$NameValidator) {
        this(HashingStrategy.JAVA_HASHER, valueConverter, defaultHeaders$NameValidator);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter) {
        this(hashingStrategy, valueConverter, DefaultHeaders$NameValidator.NOT_NULL);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, DefaultHeaders$NameValidator<K> defaultHeaders$NameValidator) {
        this(hashingStrategy, valueConverter, defaultHeaders$NameValidator, 16);
    }

    public DefaultHeaders(HashingStrategy<K> hashingStrategy, ValueConverter<V> valueConverter, DefaultHeaders$NameValidator<K> defaultHeaders$NameValidator, int i) {
        this(hashingStrategy, valueConverter, defaultHeaders$NameValidator, i, DefaultHeaders$ValueValidator.NO_VALIDATION);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Headers) {
            return equals((Headers) obj, HashingStrategy.JAVA_HASHER);
        }
        return false;
    }

    public DefaultHeaders(ValueConverter<V> valueConverter) {
        this(HashingStrategy.JAVA_HASHER, valueConverter);
    }

    public DefaultHeaders$HeaderEntry<K, V> remove0(DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry, DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry2) {
        int iIndex = index(defaultHeaders$HeaderEntry.hash);
        DefaultHeaders$HeaderEntry<K, V>[] defaultHeaders$HeaderEntryArr = this.entries;
        DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry3 = defaultHeaders$HeaderEntryArr[iIndex];
        if (defaultHeaders$HeaderEntry3 == defaultHeaders$HeaderEntry) {
            defaultHeaders$HeaderEntry2 = defaultHeaders$HeaderEntry.next;
            defaultHeaders$HeaderEntryArr[iIndex] = defaultHeaders$HeaderEntry2;
        } else if (defaultHeaders$HeaderEntry2 == null) {
            for (DefaultHeaders$HeaderEntry<K, V> defaultHeaders$HeaderEntry4 = defaultHeaders$HeaderEntry3.next; defaultHeaders$HeaderEntry4 != null && defaultHeaders$HeaderEntry4 != defaultHeaders$HeaderEntry; defaultHeaders$HeaderEntry4 = defaultHeaders$HeaderEntry4.next) {
                defaultHeaders$HeaderEntry3 = defaultHeaders$HeaderEntry4;
            }
            defaultHeaders$HeaderEntry3.next = defaultHeaders$HeaderEntry.next;
            defaultHeaders$HeaderEntry2 = defaultHeaders$HeaderEntry3;
        } else {
            defaultHeaders$HeaderEntry2.next = defaultHeaders$HeaderEntry.next;
        }
        defaultHeaders$HeaderEntry.remove();
        this.size--;
        return defaultHeaders$HeaderEntry2;
    }
}

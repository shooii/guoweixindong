package com.google.common.collect;

import defpackage.fw3;
import defpackage.nj5;
import defpackage.sf4;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.NavigableMap;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class b extends d implements Serializable {
    private static final long serialVersionUID = 2447537837011683357L;
    private transient Map<Object, Collection<Object>> map;
    private transient int totalSize;

    public b(Map<Object, Collection<Object>> map) {
        fw3.d(map.isEmpty());
        this.map = map;
    }

    public static /* synthetic */ Map access$000(b bVar) {
        return bVar.map;
    }

    public static /* synthetic */ Iterator access$100(Collection collection) {
        return iteratorOrListIterator(collection);
    }

    public static /* synthetic */ int access$208(b bVar) {
        int i = bVar.totalSize;
        bVar.totalSize = i + 1;
        return i;
    }

    public static /* synthetic */ int access$210(b bVar) {
        int i = bVar.totalSize;
        bVar.totalSize = i - 1;
        return i;
    }

    public static /* synthetic */ int access$212(b bVar, int i) {
        int i2 = bVar.totalSize + i;
        bVar.totalSize = i2;
        return i2;
    }

    public static /* synthetic */ int access$220(b bVar, int i) {
        int i2 = bVar.totalSize - i;
        bVar.totalSize = i2;
        return i2;
    }

    public static /* synthetic */ void access$300(b bVar, Object obj) {
        bVar.removeValuesForKey(obj);
    }

    private Collection<Object> getOrCreateCollection(Object obj) {
        Collection<Object> collection = this.map.get(obj);
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateCollection = createCollection(obj);
        this.map.put(obj, collectionCreateCollection);
        return collectionCreateCollection;
    }

    private static <E> Iterator<E> iteratorOrListIterator(Collection<E> collection) {
        return collection instanceof List ? ((List) collection).listIterator() : collection.iterator();
    }

    private void removeValuesForKey(@CheckForNull Object obj) {
        Collection collection = (Collection) z.t(this.map, obj);
        if (collection != null) {
            int size = collection.size();
            collection.clear();
            this.totalSize -= size;
        }
    }

    public Map<Object, Collection<Object>> backingMap() {
        return this.map;
    }

    @Override // defpackage.b33
    public void clear() {
        Iterator<Collection<Object>> it = this.map.values().iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.map.clear();
        this.totalSize = 0;
    }

    @Override // defpackage.b33
    public boolean containsKey(@CheckForNull Object obj) {
        return this.map.containsKey(obj);
    }

    @Override // com.google.common.collect.d
    public Map<Object, Collection<Object>> createAsMap() {
        return new b$c(this, this.map);
    }

    public abstract Collection<Object> createCollection();

    public Collection<Object> createCollection(Object obj) {
        return createCollection();
    }

    @Override // com.google.common.collect.d
    public Collection<Map$Entry<Object, Object>> createEntries() {
        return this instanceof sf4 ? new d$b(this) : new d$a(this);
    }

    @Override // com.google.common.collect.d
    public Set<Object> createKeySet() {
        return new b$e(this, this.map);
    }

    @Override // com.google.common.collect.d
    public d0 createKeys() {
        return new c0$d(this);
    }

    public final Map<Object, Collection<Object>> createMaybeNavigableAsMap() {
        Map<Object, Collection<Object>> map = this.map;
        if (map instanceof NavigableMap) {
            return new b$f(this, (NavigableMap) this.map);
        }
        return map instanceof SortedMap ? new b$i(this, (SortedMap) this.map) : new b$c(this, this.map);
    }

    public final Set<Object> createMaybeNavigableKeySet() {
        Map<Object, Collection<Object>> map = this.map;
        if (map instanceof NavigableMap) {
            return new b$g(this, (NavigableMap) this.map);
        }
        return map instanceof SortedMap ? new b$j(this, (SortedMap) this.map) : new b$e(this, this.map);
    }

    public Collection<Object> createUnmodifiableEmptyCollection() {
        return unmodifiableCollectionSubclass(createCollection());
    }

    @Override // com.google.common.collect.d
    public Collection<Object> createValues() {
        return new d$c(this);
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public Collection<Map$Entry<Object, Object>> entries() {
        return super.entries();
    }

    @Override // com.google.common.collect.d
    public Iterator<Map$Entry<Object, Object>> entryIterator() {
        return new b$b(this);
    }

    @Override // defpackage.b33
    public Collection<Object> get(Object obj) {
        Collection<Object> collectionCreateCollection = this.map.get(obj);
        if (collectionCreateCollection == null) {
            collectionCreateCollection = createCollection(obj);
        }
        return wrapCollection(obj, collectionCreateCollection);
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public boolean put(Object obj, Object obj2) {
        Collection<Object> collection = this.map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.totalSize++;
            return true;
        }
        Collection<Object> collectionCreateCollection = createCollection(obj);
        if (!collectionCreateCollection.add(obj2)) {
            nj5.a("New Collection violated the Collection spec");
            return false;
        }
        this.totalSize++;
        this.map.put(obj, collectionCreateCollection);
        return true;
    }

    public Collection<Object> removeAll(@CheckForNull Object obj) {
        Collection<? extends Object> collection = (Collection) this.map.remove(obj);
        if (collection == null) {
            return createUnmodifiableEmptyCollection();
        }
        Collection<Object> collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(collection);
        this.totalSize -= collection.size();
        collection.clear();
        return unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    public Collection<Object> replaceValues(Object obj, Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        if (!it.hasNext()) {
            return removeAll(obj);
        }
        Collection<? extends Object> orCreateCollection = getOrCreateCollection(obj);
        Collection<Object> collectionCreateCollection = createCollection();
        collectionCreateCollection.addAll(orCreateCollection);
        this.totalSize -= orCreateCollection.size();
        orCreateCollection.clear();
        while (it.hasNext()) {
            if (orCreateCollection.add(it.next())) {
                this.totalSize++;
            }
        }
        return unmodifiableCollectionSubclass(collectionCreateCollection);
    }

    public final void setMap(Map<Object, Collection<Object>> map) {
        this.map = map;
        this.totalSize = 0;
        for (Collection<Object> collection : map.values()) {
            fw3.d(!collection.isEmpty());
            this.totalSize += collection.size();
        }
    }

    @Override // defpackage.b33
    public int size() {
        return this.totalSize;
    }

    public <E> Collection<E> unmodifiableCollectionSubclass(Collection<E> collection) {
        return Collections.unmodifiableCollection(collection);
    }

    @Override // com.google.common.collect.d
    public Iterator<Object> valueIterator() {
        return new b$a(this);
    }

    @Override // com.google.common.collect.d, defpackage.b33
    public Collection<Object> values() {
        return super.values();
    }

    public Collection<Object> wrapCollection(Object obj, Collection<Object> collection) {
        return new b$k(this, obj, collection, null);
    }

    public final List<Object> wrapList(Object obj, List<Object> list, @CheckForNull com.google.common.collect.b.k kVar) {
        return list instanceof RandomAccess ? new b$h(this, obj, list, kVar) : new b$l(this, obj, list, kVar);
    }
}

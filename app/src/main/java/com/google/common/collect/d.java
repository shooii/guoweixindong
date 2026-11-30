package com.google.common.collect;

import defpackage.b33;
import defpackage.fw3;
import defpackage.id2;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class d implements b33 {

    @CheckForNull
    private transient Map<Object, Collection<Object>> asMap;

    @CheckForNull
    private transient Collection<Map$Entry<Object, Object>> entries;

    @CheckForNull
    private transient Set<Object> keySet;

    @CheckForNull
    private transient d0 keys;

    @CheckForNull
    private transient Collection<Object> values;

    @Override // defpackage.b33
    public Map<Object, Collection<Object>> asMap() {
        Map<Object, Collection<Object>> map = this.asMap;
        if (map != null) {
            return map;
        }
        Map<Object, Collection<Object>> mapCreateAsMap = createAsMap();
        this.asMap = mapCreateAsMap;
        return mapCreateAsMap;
    }

    @Override // defpackage.b33
    public boolean containsEntry(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.contains(obj2);
    }

    public boolean containsValue(@CheckForNull Object obj) {
        Iterator<Collection<Object>> it = asMap().values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    public abstract Map createAsMap();

    public abstract Collection createEntries();

    public abstract Set createKeySet();

    public abstract d0 createKeys();

    public abstract Collection createValues();

    @Override // defpackage.b33
    public Collection entries() {
        Collection<Map$Entry<Object, Object>> collection = this.entries;
        if (collection != null) {
            return collection;
        }
        Collection<Map$Entry<Object, Object>> collectionCreateEntries = createEntries();
        this.entries = collectionCreateEntries;
        return collectionCreateEntries;
    }

    public abstract Iterator entryIterator();

    public boolean equals(@CheckForNull Object obj) {
        return c0.a(this, obj);
    }

    public int hashCode() {
        return asMap().hashCode();
    }

    @Override // defpackage.b33
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // defpackage.b33
    public Set<Object> keySet() {
        Set<Object> set = this.keySet;
        if (set != null) {
            return set;
        }
        Set<Object> setCreateKeySet = createKeySet();
        this.keySet = setCreateKeySet;
        return setCreateKeySet;
    }

    @Override // defpackage.b33
    public d0 keys() {
        d0 d0Var = this.keys;
        if (d0Var != null) {
            return d0Var;
        }
        d0 d0VarCreateKeys = createKeys();
        this.keys = d0VarCreateKeys;
        return d0VarCreateKeys;
    }

    @Override // defpackage.b33
    public abstract boolean put(Object obj, Object obj2);

    public boolean putAll(Object obj, Iterable<Object> iterable) {
        fw3.n(iterable);
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            return !collection.isEmpty() && get(obj).addAll(collection);
        }
        Iterator<Object> it = iterable.iterator();
        return it.hasNext() && id2.a(get(obj), it);
    }

    @Override // defpackage.b33
    public boolean remove(@CheckForNull Object obj, @CheckForNull Object obj2) {
        Collection<Object> collection = asMap().get(obj);
        return collection != null && collection.remove(obj2);
    }

    public String toString() {
        return asMap().toString();
    }

    public Iterator valueIterator() {
        return z.z(entries().iterator());
    }

    @Override // defpackage.b33
    public Collection values() {
        Collection<Object> collection = this.values;
        if (collection != null) {
            return collection;
        }
        Collection<Object> collectionCreateValues = createValues();
        this.values = collectionCreateValues;
        return collectionCreateValues;
    }

    @Override // defpackage.b33
    public boolean putAll(b33 b33Var) {
        boolean zPut = false;
        for (Map$Entry map$Entry : b33Var.entries()) {
            zPut |= put(map$Entry.getKey(), map$Entry.getValue());
        }
        return zPut;
    }
}

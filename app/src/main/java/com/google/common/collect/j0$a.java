package com.google.common.collect;

import defpackage.e65;
import java.util.Iterator;
import java.util.Map$Entry;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class j0$a extends v {
    private final transient Object[] alternatingKeysAndValues;
    private final transient int keyOffset;
    private final transient r map;
    private final transient int size;

    public j0$a(r rVar, Object[] objArr, int i, int i2) {
        this.map = rVar;
        this.alternatingKeysAndValues = objArr;
        this.keyOffset = i;
        this.size = i2;
    }

    public static /* synthetic */ int access$000(j0$a j0_a) {
        return j0_a.size;
    }

    public static /* synthetic */ Object[] access$100(j0$a j0_a) {
        return j0_a.alternatingKeysAndValues;
    }

    public static /* synthetic */ int access$200(j0$a j0_a) {
        return j0_a.keyOffset;
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        if (obj instanceof Map$Entry) {
            Map$Entry map$Entry = (Map$Entry) obj;
            Object key = map$Entry.getKey();
            Object value = map$Entry.getValue();
            if (value != null && value.equals(this.map.get(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.common.collect.o
    public int copyIntoArray(Object[] objArr, int i) {
        return asList().copyIntoArray(objArr, i);
    }

    @Override // com.google.common.collect.v
    public p createAsList() {
        return new j0$a$a(this);
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return true;
    }

    @Override // com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public e65 iterator() {
        return asList().iterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }
}

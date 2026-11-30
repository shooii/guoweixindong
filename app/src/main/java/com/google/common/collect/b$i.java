package com.google.common.collect;

import java.util.Comparator;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$i extends b$c implements SortedMap {
    public SortedSet e;
    public final /* synthetic */ b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$i(b bVar, SortedMap sortedMap) {
        super(bVar, sortedMap);
        this.f = bVar;
    }

    @Override // java.util.SortedMap
    public Comparator comparator() {
        return h().comparator();
    }

    public SortedSet f() {
        return new b$j(this.f, h());
    }

    @Override // java.util.SortedMap
    public Object firstKey() {
        return h().firstKey();
    }

    public SortedSet g() {
        SortedSet sortedSet = this.e;
        if (sortedSet != null) {
            return sortedSet;
        }
        SortedSet sortedSetF = f();
        this.e = sortedSetF;
        return sortedSetF;
    }

    public SortedMap h() {
        return (SortedMap) this.c;
    }

    public SortedMap headMap(Object obj) {
        return new b$i(this.f, h().headMap(obj));
    }

    @Override // com.google.common.collect.b$c, java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Set keySet() {
        return g();
    }

    @Override // java.util.SortedMap
    public Object lastKey() {
        return h().lastKey();
    }

    public SortedMap subMap(Object obj, Object obj2) {
        return new b$i(this.f, h().subMap(obj, obj2));
    }

    public SortedMap tailMap(Object obj) {
        return new b$i(this.f, h().tailMap(obj));
    }
}

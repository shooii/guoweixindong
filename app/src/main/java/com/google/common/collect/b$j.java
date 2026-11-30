package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$j extends b$e implements SortedSet {
    public final /* synthetic */ b c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$j(b bVar, SortedMap sortedMap) {
        super(bVar, sortedMap);
        this.c = bVar;
    }

    public SortedMap c() {
        return (SortedMap) super.a();
    }

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return c().comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return c().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new b$j(this.c, c().headMap(obj));
    }

    @Override // java.util.SortedSet
    public Object last() {
        return c().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new b$j(this.c, c().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new b$j(this.c, c().tailMap(obj));
    }
}

package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class z$o extends z$m implements SortedSet {
    public z$o(SortedMap sortedMap) {
        super(sortedMap);
    }

    public abstract SortedMap c();

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return c().comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return c().firstKey();
    }

    @Override // java.util.SortedSet
    public Object last() {
        return c().lastKey();
    }
}

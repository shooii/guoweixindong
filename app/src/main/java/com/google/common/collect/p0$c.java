package com.google.common.collect;

import defpackage.id2;
import defpackage.jw3;
import java.util.Comparator;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p0$c extends p0$b implements SortedSet {
    public p0$c(SortedSet sortedSet, jw3 jw3Var) {
        super(sortedSet, jw3Var);
    }

    @Override // java.util.SortedSet
    public Comparator comparator() {
        return ((SortedSet) this.a).comparator();
    }

    @Override // java.util.SortedSet
    public Object first() {
        return id2.k(this.a.iterator(), this.b);
    }

    @Override // java.util.SortedSet
    public SortedSet headSet(Object obj) {
        return new p0$c(((SortedSet) this.a).headSet(obj), this.b);
    }

    @Override // java.util.SortedSet
    public Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.a;
        while (true) {
            Object objLast = sortedSetHeadSet.last();
            if (this.b.apply(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public SortedSet subSet(Object obj, Object obj2) {
        return new p0$c(((SortedSet) this.a).subSet(obj, obj2), this.b);
    }

    @Override // java.util.SortedSet
    public SortedSet tailSet(Object obj) {
        return new p0$c(((SortedSet) this.a).tailSet(obj), this.b);
    }
}

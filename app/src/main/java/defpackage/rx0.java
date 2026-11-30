package defpackage;

import com.google.common.collect.y;
import java.util.Iterator;
import java.util.NavigableSet;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class rx0 extends y {
    private final y forward;

    public rx0(y yVar) {
        super(co3.from(yVar.comparator()).reverse());
        this.forward = yVar;
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    @CheckForNull
    public Object ceiling(Object obj) {
        return this.forward.floor(obj);
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.forward.contains(obj);
    }

    @Override // com.google.common.collect.y
    public y createDescendingSet() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public e65 descendingIterator() {
        return this.forward.iterator();
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ NavigableSet descendingSet() {
        return descendingSet();
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    @CheckForNull
    public Object floor(Object obj) {
        return this.forward.ceiling(obj);
    }

    @Override // com.google.common.collect.y
    public y headSetImpl(Object obj, boolean z) {
        return this.forward.tailSet(obj, z).descendingSet();
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    @CheckForNull
    public Object higher(Object obj) {
        return this.forward.lower(obj);
    }

    @Override // com.google.common.collect.y
    public int indexOf(@CheckForNull Object obj) {
        int iIndexOf = this.forward.indexOf(obj);
        return iIndexOf == -1 ? iIndexOf : (size() - 1) - iIndexOf;
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return this.forward.isPartialView();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public e65 iterator() {
        return this.forward.descendingIterator();
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    @CheckForNull
    public Object lower(Object obj) {
        return this.forward.higher(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.forward.size();
    }

    @Override // com.google.common.collect.y
    public y subSetImpl(Object obj, boolean z, Object obj2, boolean z2) {
        return this.forward.subSet(obj2, z2, obj, z).descendingSet();
    }

    @Override // com.google.common.collect.y
    public y tailSetImpl(Object obj, boolean z) {
        return this.forward.headSet(obj, z).descendingSet();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public y descendingSet() {
        return this.forward;
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return descendingIterator();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }
}

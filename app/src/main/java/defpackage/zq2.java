package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class zq2 extends y0 {
    public final yq2 a;

    public zq2(yq2 yq2Var) {
        yq2Var.getClass();
        this.a = yq2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return f((Map$Entry) obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection collection) {
        collection.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.y0
    public boolean c(Map$Entry map$Entry) {
        map$Entry.getClass();
        return this.a.containsEntry$kotlin_stdlib(map$Entry);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        collection.getClass();
        return this.a.containsAllEntries$kotlin_stdlib(collection);
    }

    @Override // defpackage.y0
    public boolean d(Map$Entry map$Entry) {
        map$Entry.getClass();
        return this.a.removeEntry$kotlin_stdlib(map$Entry);
    }

    public boolean f(Map$Entry map$Entry) {
        map$Entry.getClass();
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.d1
    public int getSize() {
        return this.a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.a.entriesIterator$kotlin_stdlib();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        collection.getClass();
        this.a.checkIsMutable$kotlin_stdlib();
        return super.removeAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        collection.getClass();
        this.a.checkIsMutable$kotlin_stdlib();
        return super.retainAll(collection);
    }
}

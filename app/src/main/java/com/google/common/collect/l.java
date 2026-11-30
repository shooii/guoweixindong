package com.google.common.collect;

import defpackage.co3;
import defpackage.e65;
import defpackage.id2;
import defpackage.qt;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class l extends j {
    public l(k kVar) {
        super(kVar);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.collect.v, com.google.common.collect.o
    public p asList() {
        return p.of();
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return false;
    }

    @Override // com.google.common.collect.j, com.google.common.collect.y
    public y createDescendingSet() {
        return y.emptySet(co3.natural().reverse());
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public /* bridge */ /* synthetic */ Iterator descendingIterator() {
        return descendingIterator();
    }

    @Override // com.google.common.collect.v, java.util.Collection, java.util.Set
    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof Set) {
            return ((Set) obj).isEmpty();
        }
        return false;
    }

    @Override // com.google.common.collect.y, java.util.SortedSet
    public Comparable first() {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.v, java.util.Collection, java.util.Set
    public int hashCode() {
        return 0;
    }

    @Override // com.google.common.collect.j, com.google.common.collect.y
    public /* bridge */ /* synthetic */ y headSetImpl(Object obj, boolean z) {
        return headSetImpl((Comparable) obj, z);
    }

    @Override // com.google.common.collect.y
    public int indexOf(@CheckForNull Object obj) {
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return true;
    }

    @Override // com.google.common.collect.v
    public boolean isHashCodeFast() {
        return true;
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return false;
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }

    @Override // com.google.common.collect.y, java.util.SortedSet
    public Comparable last() {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.j
    public g0 range() {
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 0;
    }

    @Override // com.google.common.collect.j, com.google.common.collect.y
    public /* bridge */ /* synthetic */ y subSetImpl(Object obj, boolean z, Object obj2, boolean z2) {
        return subSetImpl((Comparable) obj, z, (Comparable) obj2, z2);
    }

    @Override // com.google.common.collect.j, com.google.common.collect.y
    public /* bridge */ /* synthetic */ y tailSetImpl(Object obj, boolean z) {
        return tailSetImpl((Comparable) obj, z);
    }

    @Override // com.google.common.collect.j, java.util.AbstractCollection
    public String toString() {
        return "[]";
    }

    @Override // com.google.common.collect.j, com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return new l$b(this.domain, null);
    }

    @Override // com.google.common.collect.y, java.util.NavigableSet
    public e65 descendingIterator() {
        return id2.g();
    }

    @Override // com.google.common.collect.y, com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public e65 iterator() {
        return id2.g();
    }

    @Override // com.google.common.collect.y, java.util.SortedSet
    public /* bridge */ /* synthetic */ Object first() {
        return first();
    }

    @Override // com.google.common.collect.y, java.util.SortedSet
    public /* bridge */ /* synthetic */ Object last() {
        return last();
    }

    @Override // com.google.common.collect.j
    public g0 range(qt qtVar, qt qtVar2) {
        throw new NoSuchElementException();
    }

    @Override // com.google.common.collect.j
    public j headSetImpl(Comparable comparable, boolean z) {
        return this;
    }

    @Override // com.google.common.collect.j
    public j tailSetImpl(Comparable comparable, boolean z) {
        return this;
    }

    @Override // com.google.common.collect.j
    public j subSetImpl(Comparable comparable, boolean z, Comparable comparable2, boolean z2) {
        return this;
    }

    @Override // com.google.common.collect.j
    public j intersection(j jVar) {
        return this;
    }
}

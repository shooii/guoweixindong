package com.google.common.collect;

import defpackage.fw3;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p$c extends p {
    private final transient p forwardList;

    public p$c(p pVar) {
        this.forwardList = pVar;
    }

    private int reverseIndex(int i) {
        return (size() - 1) - i;
    }

    private int reversePosition(int i) {
        return size() - i;
    }

    @Override // com.google.common.collect.p, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.forwardList.contains(obj);
    }

    @Override // java.util.List
    public Object get(int i) {
        fw3.l(i, size());
        return this.forwardList.get(reverseIndex(i));
    }

    @Override // com.google.common.collect.p, java.util.List
    public int indexOf(@CheckForNull Object obj) {
        int iLastIndexOf = this.forwardList.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return reverseIndex(iLastIndexOf);
        }
        return -1;
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return this.forwardList.isPartialView();
    }

    @Override // com.google.common.collect.p, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return super.iterator();
    }

    @Override // com.google.common.collect.p, java.util.List
    public int lastIndexOf(@CheckForNull Object obj) {
        int iIndexOf = this.forwardList.indexOf(obj);
        if (iIndexOf >= 0) {
            return reverseIndex(iIndexOf);
        }
        return -1;
    }

    @Override // com.google.common.collect.p, java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator() {
        return super.listIterator();
    }

    @Override // com.google.common.collect.p
    public p reverse() {
        return this.forwardList;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.forwardList.size();
    }

    @Override // com.google.common.collect.p, java.util.List
    public p subList(int i, int i2) {
        fw3.r(i, i2, size());
        return this.forwardList.subList(reversePosition(i2), reversePosition(i)).reverse();
    }

    @Override // com.google.common.collect.p, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.p, java.util.List
    public /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return super.listIterator(i);
    }

    @Override // com.google.common.collect.p, java.util.List
    public /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }
}

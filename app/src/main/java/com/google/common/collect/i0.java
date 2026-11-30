package com.google.common.collect;

import defpackage.fw3;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class i0 extends p {
    static final p EMPTY = new i0(new Object[0], 0);
    final transient Object[] array;
    private final transient int size;

    public i0(Object[] objArr, int i) {
        this.array = objArr;
        this.size = i;
    }

    @Override // com.google.common.collect.p, com.google.common.collect.o
    public int copyIntoArray(Object[] objArr, int i) {
        System.arraycopy(this.array, 0, objArr, i, this.size);
        return i + this.size;
    }

    @Override // java.util.List
    public Object get(int i) {
        fw3.l(i, this.size);
        Object obj = this.array[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // com.google.common.collect.o
    public Object[] internalArray() {
        return this.array;
    }

    @Override // com.google.common.collect.o
    public int internalArrayEnd() {
        return this.size;
    }

    @Override // com.google.common.collect.o
    public int internalArrayStart() {
        return 0;
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.p, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }
}

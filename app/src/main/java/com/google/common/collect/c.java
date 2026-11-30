package com.google.common.collect;

import defpackage.df0;
import defpackage.fw3;
import defpackage.qc2;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class c extends e implements Serializable {
    private static final long serialVersionUID = 0;
    transient f0 backingMap;
    transient long size;

    public c(int i) {
        this.backingMap = newBackingMap(i);
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int iC = n0.c(objectInputStream);
        this.backingMap = newBackingMap(3);
        n0.b(this, objectInputStream, iC);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        n0.e(this, objectOutputStream);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.d0
    public final int add(Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        fw3.g(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.backingMap.m(obj);
        f0 f0Var = this.backingMap;
        if (iM == -1) {
            f0Var.u(obj, i);
            this.size += (long) i;
            return 0;
        }
        int iK = f0Var.k(iM);
        long j = i;
        long j2 = ((long) iK) + j;
        fw3.i(j2 <= 2147483647L, "too many occurrences: %s", j2);
        this.backingMap.B(iM, (int) j2);
        this.size += j;
        return iK;
    }

    public void addTo(d0 d0Var) {
        fw3.n(d0Var);
        int iE = this.backingMap.e();
        while (iE >= 0) {
            d0Var.add(this.backingMap.i(iE), this.backingMap.k(iE));
            iE = this.backingMap.s(iE);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.backingMap.a();
        this.size = 0L;
    }

    @Override // com.google.common.collect.d0
    public final int count(@CheckForNull Object obj) {
        return this.backingMap.f(obj);
    }

    @Override // com.google.common.collect.e
    public final int distinctElements() {
        return this.backingMap.C();
    }

    @Override // com.google.common.collect.e
    public final Iterator<Object> elementIterator() {
        return new c$a(this);
    }

    @Override // com.google.common.collect.e
    public final Iterator<d0$a> entryIterator() {
        return new c$b(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator<Object> iterator() {
        return e0.h(this);
    }

    public abstract f0 newBackingMap(int i);

    @Override // com.google.common.collect.e, com.google.common.collect.d0
    public final int remove(@CheckForNull Object obj, int i) {
        if (i == 0) {
            return count(obj);
        }
        fw3.g(i > 0, "occurrences cannot be negative: %s", i);
        int iM = this.backingMap.m(obj);
        if (iM == -1) {
            return 0;
        }
        int iK = this.backingMap.k(iM);
        f0 f0Var = this.backingMap;
        if (iK > i) {
            f0Var.B(iM, iK - i);
        } else {
            f0Var.x(iM);
            i = iK;
        }
        this.size -= (long) i;
        return iK;
    }

    @Override // com.google.common.collect.e, com.google.common.collect.d0
    public final boolean setCount(Object obj, int i, int i2) {
        df0.b(i, "oldCount");
        df0.b(i2, "newCount");
        int iM = this.backingMap.m(obj);
        if (iM == -1) {
            if (i != 0) {
                return false;
            }
            if (i2 > 0) {
                this.backingMap.u(obj, i2);
                this.size += (long) i2;
            }
            return true;
        }
        if (this.backingMap.k(iM) != i) {
            return false;
        }
        f0 f0Var = this.backingMap;
        if (i2 == 0) {
            f0Var.x(iM);
            this.size -= (long) i;
        } else {
            f0Var.B(iM, i2);
            this.size += (long) (i2 - i);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.d0
    public final int size() {
        return qc2.m(this.size);
    }

    @Override // com.google.common.collect.e, com.google.common.collect.d0
    public final int setCount(Object obj, int i) {
        df0.b(i, "count");
        f0 f0Var = this.backingMap;
        int iV = i == 0 ? f0Var.v(obj) : f0Var.u(obj, i);
        this.size += (long) (i - iV);
        return iV;
    }
}

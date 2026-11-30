package com.google.common.collect;

import defpackage.d63;
import defpackage.df0;
import defpackage.fw3;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class o$a extends o$b {
    public Object[] a;
    public int b;
    public boolean c;

    public o$a(int i) {
        df0.b(i, "initialCapacity");
        this.a = new Object[i];
        this.b = 0;
    }

    @Override // com.google.common.collect.o$b
    public o$b b(Object... objArr) {
        h(objArr, objArr.length);
        return this;
    }

    @Override // com.google.common.collect.o$b
    public o$b c(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            i(collection.size());
            if (collection instanceof o) {
                this.b = ((o) collection).copyIntoArray(this.a, this.b);
                return this;
            }
        }
        super.c(iterable);
        return this;
    }

    public o$a g(Object obj) {
        fw3.n(obj);
        i(1);
        Object[] objArr = this.a;
        int i = this.b;
        this.b = i + 1;
        objArr[i] = obj;
        return this;
    }

    public final void h(Object[] objArr, int i) {
        d63.c(objArr, i);
        i(i);
        System.arraycopy(objArr, 0, this.a, this.b, i);
        this.b += i;
    }

    public final void i(int i) {
        Object[] objArr = this.a;
        int iF = o$b.f(objArr.length, this.b + i);
        if (iF > objArr.length || this.c) {
            this.a = Arrays.copyOf(this.a, iF);
            this.c = false;
        }
    }
}

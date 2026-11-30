package com.google.common.collect;

import defpackage.df0;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e0$e implements Iterator {
    public final d0 a;
    public final Iterator b;
    public d0$a c;
    public int d;
    public int e;
    public boolean f;

    public e0$e(d0 d0Var, Iterator it) {
        this.a = d0Var;
        this.b = it;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.d > 0 || this.b.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        int count = this.d;
        if (count == 0) {
            d0$a d0_a = (d0$a) this.b.next();
            this.c = d0_a;
            count = d0_a.getCount();
            this.d = count;
            this.e = count;
        }
        this.d = count - 1;
        this.f = true;
        d0$a d0_a2 = this.c;
        Objects.requireNonNull(d0_a2);
        return d0_a2.getElement();
    }

    @Override // java.util.Iterator
    public void remove() {
        df0.e(this.f);
        if (this.e == 1) {
            this.b.remove();
        } else {
            d0 d0Var = this.a;
            d0$a d0_a = this.c;
            Objects.requireNonNull(d0_a);
            d0Var.remove(d0_a.getElement());
        }
        this.e--;
        this.f = false;
    }
}

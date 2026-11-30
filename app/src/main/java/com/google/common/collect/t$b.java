package com.google.common.collect;

import defpackage.fw3;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class t$b extends o$b {
    public f0 a;
    public boolean b;
    public boolean c;

    public t$b(int i) {
        this.b = false;
        this.c = false;
        this.a = f0.c(i);
    }

    public static f0 m(Iterable iterable) {
        if (iterable instanceof k0) {
            return ((k0) iterable).contents;
        }
        if (iterable instanceof c) {
            return ((c) iterable).backingMap;
        }
        return null;
    }

    @Override // com.google.common.collect.o$b
    public /* bridge */ /* synthetic */ o$b a(Object obj) {
        return g(obj);
    }

    @Override // com.google.common.collect.o$b
    public /* bridge */ /* synthetic */ o e() {
        return l();
    }

    public t$b g(Object obj) {
        return k(obj, 1);
    }

    public t$b h(Object... objArr) {
        super.b(objArr);
        return this;
    }

    public t$b i(Iterable iterable) {
        Objects.requireNonNull(this.a);
        if (!(iterable instanceof d0)) {
            super.c(iterable);
            return this;
        }
        d0 d0VarD = e0.d(iterable);
        f0 f0VarM = m(d0VarD);
        if (f0VarM != null) {
            f0 f0Var = this.a;
            f0Var.d(Math.max(f0Var.C(), f0VarM.C()));
            for (int iE = f0VarM.e(); iE >= 0; iE = f0VarM.s(iE)) {
                k(f0VarM.i(iE), f0VarM.k(iE));
            }
        } else {
            Set setEntrySet = d0VarD.entrySet();
            f0 f0Var2 = this.a;
            f0Var2.d(Math.max(f0Var2.C(), setEntrySet.size()));
            for (d0$a d0_a : d0VarD.entrySet()) {
                k(d0_a.getElement(), d0_a.getCount());
            }
        }
        return this;
    }

    public t$b j(Iterator it) {
        super.d(it);
        return this;
    }

    public t$b k(Object obj, int i) {
        Objects.requireNonNull(this.a);
        if (i == 0) {
            return this;
        }
        if (this.b) {
            this.a = new f0(this.a);
            this.c = false;
        }
        this.b = false;
        fw3.n(obj);
        f0 f0Var = this.a;
        f0Var.u(obj, i + f0Var.f(obj));
        return this;
    }

    public t l() {
        Objects.requireNonNull(this.a);
        if (this.a.C() == 0) {
            return t.of();
        }
        if (this.c) {
            this.a = new f0(this.a);
            this.c = false;
        }
        this.b = true;
        return new k0(this.a);
    }

    public t$b() {
        this(4);
    }
}

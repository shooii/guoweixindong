package com.google.common.collect;

import defpackage.fw3;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class y$a extends v$a {
    public final Comparator f;

    public y$a(Comparator comparator, int i) {
        super(i, false);
        this.f = (Comparator) fw3.n(comparator);
    }

    @Override // com.google.common.collect.v$a, com.google.common.collect.o$b
    public /* bridge */ /* synthetic */ o$b a(Object obj) {
        return q(obj);
    }

    @Override // com.google.common.collect.v$a, com.google.common.collect.o$b
    public /* bridge */ /* synthetic */ o e() {
        return u();
    }

    @Override // com.google.common.collect.v$a
    public /* bridge */ /* synthetic */ v$a j(Object obj) {
        return q(obj);
    }

    @Override // com.google.common.collect.v$a
    public /* bridge */ /* synthetic */ v$a k(Object[] objArr) {
        return r(objArr);
    }

    @Override // com.google.common.collect.v$a
    public /* bridge */ /* synthetic */ v$a l(Iterable iterable) {
        return s(iterable);
    }

    @Override // com.google.common.collect.v$a
    public /* bridge */ /* synthetic */ v$a m(Iterator it) {
        return t(it);
    }

    @Override // com.google.common.collect.v$a
    public /* bridge */ /* synthetic */ v o() {
        return u();
    }

    @Override // com.google.common.collect.v$a
    public /* bridge */ /* synthetic */ v$a p(v$a v_a) {
        return v(v_a);
    }

    public y$a q(Object obj) {
        super.j(obj);
        return this;
    }

    public y$a r(Object... objArr) {
        super.k(objArr);
        return this;
    }

    public y$a s(Iterable iterable) {
        super.l(iterable);
        return this;
    }

    public y$a t(Iterator it) {
        super.m(it);
        return this;
    }

    public y u() {
        y yVarConstruct = y.construct(this.f, this.b, this.a);
        this.b = yVarConstruct.size();
        this.c = true;
        return yVarConstruct;
    }

    public y$a v(v$a v_a) {
        super.p(v_a);
        return this;
    }

    public y$a(Comparator comparator) {
        this.f = (Comparator) fw3.n(comparator);
    }
}

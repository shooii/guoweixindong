package com.google.common.collect;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class p$a extends o$a {
    public p$a() {
        this(4);
    }

    @Override // com.google.common.collect.o$b
    public /* bridge */ /* synthetic */ o$b a(Object obj) {
        return j(obj);
    }

    @Override // com.google.common.collect.o$b
    public /* bridge */ /* synthetic */ o e() {
        return n();
    }

    public p$a j(Object obj) {
        super.g(obj);
        return this;
    }

    public p$a k(Object... objArr) {
        super.b(objArr);
        return this;
    }

    public p$a l(Iterable iterable) {
        super.c(iterable);
        return this;
    }

    public p$a m(Iterator it) {
        super.d(it);
        return this;
    }

    public p n() {
        this.c = true;
        return p.asImmutableList(this.a, this.b);
    }

    public p o(Comparator comparator) {
        this.c = true;
        Arrays.sort(this.a, 0, this.b, comparator);
        return p.asImmutableList(this.a, this.b);
    }

    public p$a p(p$a p_a) {
        h(p_a.a, p_a.b);
        return this;
    }

    public p$a(int i) {
        super(i);
    }
}

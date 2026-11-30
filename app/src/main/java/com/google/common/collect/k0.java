package com.google.common.collect;

import defpackage.qc2;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class k0 extends t {
    static final k0 EMPTY = new k0(f0.b());
    final transient f0 contents;

    @CheckForNull
    private transient v elementSet;
    private final transient int size;

    public k0(f0 f0Var) {
        this.contents = f0Var;
        long jK = 0;
        for (int i = 0; i < f0Var.C(); i++) {
            jK += (long) f0Var.k(i);
        }
        this.size = qc2.m(jK);
    }

    @Override // com.google.common.collect.t, com.google.common.collect.d0
    public int count(@CheckForNull Object obj) {
        return this.contents.f(obj);
    }

    @Override // com.google.common.collect.t, com.google.common.collect.d0
    public v elementSet() {
        v vVar = this.elementSet;
        if (vVar != null) {
            return vVar;
        }
        k0$b k0_b = new k0$b(this, null);
        this.elementSet = k0_b;
        return k0_b;
    }

    @Override // com.google.common.collect.t
    public d0$a getEntry(int i) {
        return this.contents.g(i);
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.d0
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.t, com.google.common.collect.o
    public Object writeReplace() {
        return new k0$c(this);
    }

    @Override // com.google.common.collect.t, com.google.common.collect.d0
    public /* bridge */ /* synthetic */ Set elementSet() {
        return elementSet();
    }
}

package com.google.common.collect;

import defpackage.gs1;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r0$b extends gs1 implements Set {
    public final Collection a;
    public final /* synthetic */ r0 b;

    public r0$b(r0 r0Var, Collection collection) {
        this.b = r0Var;
        this.a = collection;
    }

    @Override // defpackage.ls1
    public /* bridge */ /* synthetic */ Object delegate() {
        return delegate();
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return p0.a(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return p0.d(this);
    }

    @Override // defpackage.gs1, defpackage.ls1
    public Collection delegate() {
        return this.a;
    }
}

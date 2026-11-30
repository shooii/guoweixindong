package com.google.common.collect;

import defpackage.a92;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class k0$b extends a92 {
    final /* synthetic */ k0 this$0;

    private k0$b(k0 k0Var) {
        this.this$0 = k0Var;
    }

    @Override // com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return this.this$0.contains(obj);
    }

    @Override // defpackage.a92
    public Object get(int i) {
        return this.this$0.contents.i(i);
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.this$0.contents.C();
    }

    @Override // defpackage.a92, com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }

    public /* synthetic */ k0$b(k0 k0Var, k0$a k0_a) {
        this(k0Var);
    }
}

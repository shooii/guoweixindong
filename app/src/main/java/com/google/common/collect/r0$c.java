package com.google.common.collect;

import defpackage.i34;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r0$c extends r0 {
    final /* synthetic */ r0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0$c(r0 r0Var) {
        super(new r0$d(r0Var.rangesByLowerBound), null);
        this.this$0 = r0Var;
    }

    @Override // com.google.common.collect.r0, defpackage.h1
    public void add(g0 g0Var) {
        this.this$0.remove(g0Var);
    }

    @Override // com.google.common.collect.r0, defpackage.i34
    public i34 complement() {
        return this.this$0;
    }

    @Override // com.google.common.collect.r0, defpackage.h1
    public boolean contains(Comparable<?> comparable) {
        return !this.this$0.contains(comparable);
    }

    @Override // com.google.common.collect.r0, defpackage.h1
    public void remove(g0 g0Var) {
        this.this$0.add(g0Var);
    }
}

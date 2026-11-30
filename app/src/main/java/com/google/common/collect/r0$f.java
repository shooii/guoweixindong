package com.google.common.collect;

import defpackage.fw3;
import defpackage.i34;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r0$f extends r0 {
    private final g0 restriction;
    final /* synthetic */ r0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0$f(r0 r0Var, g0 g0Var) {
        super(new r0$g(g0.all(), g0Var, r0Var.rangesByLowerBound, null), null);
        this.this$0 = r0Var;
        this.restriction = g0Var;
    }

    @Override // com.google.common.collect.r0, defpackage.h1
    public void add(g0 g0Var) {
        fw3.k(this.restriction.encloses(g0Var), "Cannot add range %s to subRangeSet(%s)", g0Var, this.restriction);
        this.this$0.add(g0Var);
    }

    @Override // com.google.common.collect.r0, defpackage.h1
    public void clear() {
        this.this$0.remove(this.restriction);
    }

    @Override // com.google.common.collect.r0, defpackage.h1
    public boolean contains(Comparable<?> comparable) {
        return this.restriction.contains(comparable) && this.this$0.contains(comparable);
    }

    @Override // com.google.common.collect.r0, defpackage.h1, defpackage.i34
    public boolean encloses(g0 g0Var) {
        g0 g0VarAccess$600;
        return (this.restriction.isEmpty() || !this.restriction.encloses(g0Var) || (g0VarAccess$600 = r0.access$600(this.this$0, g0Var)) == null || g0VarAccess$600.intersection(this.restriction).isEmpty()) ? false : true;
    }

    @Override // com.google.common.collect.r0, defpackage.h1
    @CheckForNull
    public g0 rangeContaining(Comparable<?> comparable) {
        g0 g0VarRangeContaining;
        if (this.restriction.contains(comparable) && (g0VarRangeContaining = this.this$0.rangeContaining(comparable)) != null) {
            return g0VarRangeContaining.intersection(this.restriction);
        }
        return null;
    }

    @Override // com.google.common.collect.r0, defpackage.h1
    public void remove(g0 g0Var) {
        if (g0Var.isConnected(this.restriction)) {
            this.this$0.remove(g0Var.intersection(this.restriction));
        }
    }

    @Override // com.google.common.collect.r0
    public i34 subRangeSet(g0 g0Var) {
        if (g0Var.encloses(this.restriction)) {
            return this;
        }
        return g0Var.isConnected(this.restriction) ? new r0$f(this, this.restriction.intersection(g0Var)) : u.of();
    }
}

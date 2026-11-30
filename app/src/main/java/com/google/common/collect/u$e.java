package com.google.common.collect;

import defpackage.fw3;
import defpackage.hd2;
import defpackage.tm0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class u$e extends p {
    private final boolean positiveBoundedAbove;
    private final boolean positiveBoundedBelow;
    private final int size;
    final /* synthetic */ u this$0;

    public u$e(u uVar) {
        this.this$0 = uVar;
        boolean zHasLowerBound = ((g0) u.access$000(uVar).get(0)).hasLowerBound();
        this.positiveBoundedBelow = zHasLowerBound;
        boolean zHasUpperBound = ((g0) hd2.f(u.access$000(uVar))).hasUpperBound();
        this.positiveBoundedAbove = zHasUpperBound;
        int size = u.access$000(uVar).size();
        size = zHasLowerBound ? size : size - 1;
        this.size = zHasUpperBound ? size + 1 : size;
    }

    @Override // java.util.List
    public g0 get(int i) {
        tm0 tm0VarBelowAll;
        fw3.l(i, this.size);
        if (this.positiveBoundedBelow) {
            tm0VarBelowAll = i == 0 ? tm0.belowAll() : ((g0) u.access$000(this.this$0).get(i - 1)).upperBound;
        } else {
            tm0VarBelowAll = ((g0) u.access$000(this.this$0).get(i)).upperBound;
        }
        return g0.create(tm0VarBelowAll, (this.positiveBoundedAbove && i == this.size + (-1)) ? tm0.aboveAll() : ((g0) u.access$000(this.this$0).get(i + (!this.positiveBoundedBelow ? 1 : 0))).lowerBound);
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.size;
    }

    @Override // com.google.common.collect.p, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return get(i);
    }
}

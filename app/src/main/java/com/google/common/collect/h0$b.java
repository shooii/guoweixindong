package com.google.common.collect;

import defpackage.l1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class h0$b extends l1 {
    public final Comparable b;
    public final /* synthetic */ h0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0$b(h0 h0Var, Comparable comparable) {
        super(comparable);
        this.c = h0Var;
        this.b = h0Var.first();
    }

    @Override // defpackage.l1
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        return b((Comparable) obj);
    }

    public Comparable b(Comparable comparable) {
        if (h0.access$000(comparable, this.b)) {
            return null;
        }
        return this.c.domain.previous(comparable);
    }
}

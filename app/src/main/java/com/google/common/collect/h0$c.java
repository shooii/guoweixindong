package com.google.common.collect;

import defpackage.e82;
import defpackage.fw3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class h0$c extends e82 {
    final /* synthetic */ h0 this$0;

    public h0$c(h0 h0Var) {
        this.this$0 = h0Var;
    }

    @Override // defpackage.e82
    public /* bridge */ /* synthetic */ o delegateCollection() {
        return delegateCollection();
    }

    @Override // java.util.List
    public Comparable get(int i) {
        fw3.l(i, size());
        h0 h0Var = this.this$0;
        return h0Var.domain.offset(h0Var.first(), i);
    }

    @Override // defpackage.e82, com.google.common.collect.p, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // defpackage.e82
    public y delegateCollection() {
        return this.this$0;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return get(i);
    }
}

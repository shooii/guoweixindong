package com.google.common.collect;

import defpackage.fw3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class u$a extends p {
    final /* synthetic */ u this$0;
    final /* synthetic */ int val$fromIndex;
    final /* synthetic */ int val$length;
    final /* synthetic */ g0 val$range;

    public u$a(u uVar, int i, int i2, g0 g0Var) {
        this.val$length = i;
        this.val$fromIndex = i2;
        this.val$range = g0Var;
        this.this$0 = uVar;
    }

    @Override // java.util.List
    public g0 get(int i) {
        fw3.l(i, this.val$length);
        return (i == 0 || i == this.val$length + (-1)) ? ((g0) u.access$000(this.this$0).get(i + this.val$fromIndex)).intersection(this.val$range) : (g0) u.access$000(this.this$0).get(i + this.val$fromIndex);
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.val$length;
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

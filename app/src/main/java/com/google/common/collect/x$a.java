package com.google.common.collect;

import defpackage.e65;
import defpackage.i82;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class x$a extends i82 {
    final /* synthetic */ x this$0;

    public x$a(x xVar) {
        this.this$0 = xVar;
    }

    @Override // com.google.common.collect.v
    public p createAsList() {
        return new x$a$a(this);
    }

    @Override // com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public e65 iterator() {
        return asList().iterator();
    }

    @Override // defpackage.i82
    public r map() {
        return this.this$0;
    }

    @Override // defpackage.i82, com.google.common.collect.v, com.google.common.collect.o
    public Object writeReplace() {
        return super.writeReplace();
    }

    @Override // com.google.common.collect.v, com.google.common.collect.o, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public /* bridge */ /* synthetic */ Iterator iterator() {
        return iterator();
    }
}

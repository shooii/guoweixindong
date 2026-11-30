package com.google.common.collect;

import java.util.AbstractMap$SimpleImmutableEntry;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class x$a$a extends p {
    final /* synthetic */ x$a this$1;

    public x$a$a(x$a x_a) {
        this.this$1 = x_a;
    }

    @Override // java.util.List
    public Map$Entry<Object, Object> get(int i) {
        return new AbstractMap$SimpleImmutableEntry(x.access$100(this.this$1.this$0).asList().get(i), x.access$200(this.this$1.this$0).get(i));
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.this$1.this$0.size();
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

package com.google.common.collect;

import defpackage.fw3;
import java.util.AbstractMap$SimpleImmutableEntry;
import java.util.Map$Entry;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class j0$a$a extends p {
    final /* synthetic */ j0$a this$0;

    public j0$a$a(j0$a j0_a) {
        this.this$0 = j0_a;
    }

    @Override // java.util.List
    public Map$Entry<Object, Object> get(int i) {
        fw3.l(i, j0$a.access$000(this.this$0));
        int i2 = i * 2;
        Object obj = j0$a.access$100(this.this$0)[j0$a.access$200(this.this$0) + i2];
        Objects.requireNonNull(obj);
        Object obj2 = j0$a.access$100(this.this$0)[i2 + (j0$a.access$200(this.this$0) ^ 1)];
        Objects.requireNonNull(obj2);
        return new AbstractMap$SimpleImmutableEntry(obj, obj2);
    }

    @Override // com.google.common.collect.o
    public boolean isPartialView() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return j0$a.access$000(this.this$0);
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

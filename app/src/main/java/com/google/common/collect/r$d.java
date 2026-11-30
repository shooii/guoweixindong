package com.google.common.collect;

import defpackage.e65;
import javax.annotation.CheckForNull;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class r$d extends r$c {
    final /* synthetic */ r this$0;

    private r$d(r rVar) {
        this.this$0 = rVar;
    }

    @Override // com.google.common.collect.r, java.util.Map
    public boolean containsKey(@CheckForNull Object obj) {
        return this.this$0.containsKey(obj);
    }

    @Override // com.google.common.collect.r$c, com.google.common.collect.r
    public v createKeySet() {
        return this.this$0.keySet();
    }

    @Override // com.google.common.collect.r$c
    public e65 entryIterator() {
        return new r$d$a(this, this.this$0.entrySet().iterator());
    }

    @Override // com.google.common.collect.r, java.util.Map
    @CheckForNull
    public v get(@CheckForNull Object obj) {
        Object obj2 = this.this$0.get(obj);
        if (obj2 == null) {
            return null;
        }
        return v.of(obj2);
    }

    @Override // com.google.common.collect.r, java.util.Map
    public int hashCode() {
        return this.this$0.hashCode();
    }

    @Override // com.google.common.collect.r
    public boolean isHashCodeFast() {
        return this.this$0.isHashCodeFast();
    }

    @Override // com.google.common.collect.r
    public boolean isPartialView() {
        return this.this$0.isPartialView();
    }

    @Override // java.util.Map
    public int size() {
        return this.this$0.size();
    }

    @Override // com.google.common.collect.r$c, com.google.common.collect.r
    public Object writeReplace() {
        return super.writeReplace();
    }

    public /* synthetic */ r$d(r rVar, r$a r_a) {
        this(rVar);
    }

    @Override // com.google.common.collect.r, java.util.Map
    @CheckForNull
    public /* bridge */ /* synthetic */ Object get(@CheckForNull Object obj) {
        return get(obj);
    }
}

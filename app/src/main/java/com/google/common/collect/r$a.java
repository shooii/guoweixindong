package com.google.common.collect;

import defpackage.e65;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$a extends e65 {
    public final /* synthetic */ e65 a;
    public final /* synthetic */ r b;

    public r$a(r rVar, e65 e65Var) {
        this.a = e65Var;
        this.b = rVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        return ((Map$Entry) this.a.next()).getKey();
    }
}

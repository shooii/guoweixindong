package com.google.common.collect;

import defpackage.e65;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class t$a extends e65 {
    public int a;
    public Object b;
    public final /* synthetic */ Iterator c;
    public final /* synthetic */ t d;

    public t$a(t tVar, Iterator it) {
        this.c = it;
        this.d = tVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a > 0 || this.c.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        int count = this.a;
        if (count <= 0) {
            d0$a d0_a = (d0$a) this.c.next();
            this.b = d0_a.getElement();
            count = d0_a.getCount();
            this.a = count;
        }
        this.a = count - 1;
        Object obj = this.b;
        Objects.requireNonNull(obj);
        return obj;
    }
}

package com.google.common.collect;

import defpackage.e65;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$d$a extends e65 {
    public final /* synthetic */ Iterator a;
    public final /* synthetic */ r$d b;

    public r$d$a(r$d r_d, Iterator it) {
        this.a = it;
        this.b = r_d;
    }

    public Map$Entry a() {
        return new r$d$a$a(this, (Map$Entry) this.a.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return a();
    }
}

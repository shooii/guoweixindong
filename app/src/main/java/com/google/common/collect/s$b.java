package com.google.common.collect;

import defpackage.e65;
import defpackage.id2;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class s$b extends e65 {
    public Iterator a;
    public Iterator b = id2.g();
    public final /* synthetic */ s c;

    public s$b(s sVar) {
        this.c = sVar;
        this.a = sVar.map.values().iterator();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b.hasNext() || this.a.hasNext();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.b.hasNext()) {
            this.b = ((o) this.a.next()).iterator();
        }
        return this.b.next();
    }
}

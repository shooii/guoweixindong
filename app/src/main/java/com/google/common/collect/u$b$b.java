package com.google.common.collect;

import defpackage.id2;
import defpackage.w0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class u$b$b extends w0 {
    public final Iterator c;
    public Iterator d = id2.g();
    public final /* synthetic */ u$b e;

    public u$b$b(u$b u_b) {
        this.e = u_b;
        this.c = u.access$000(u_b.this$0).reverse().iterator();
    }

    @Override // defpackage.w0
    public /* bridge */ /* synthetic */ Object a() {
        return d();
    }

    public Comparable d() {
        while (!this.d.hasNext()) {
            if (!this.c.hasNext()) {
                return (Comparable) b();
            }
            this.d = j.create((g0) this.c.next(), u$b.access$100(this.e)).descendingIterator();
        }
        return (Comparable) this.d.next();
    }
}

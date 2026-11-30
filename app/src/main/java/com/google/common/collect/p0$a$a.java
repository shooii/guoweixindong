package com.google.common.collect;

import defpackage.w0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p0$a$a extends w0 {
    public final Iterator c;
    public final /* synthetic */ p0$a d;

    public p0$a$a(p0$a p0_a) {
        this.d = p0_a;
        this.c = p0_a.a.iterator();
    }

    @Override // defpackage.w0
    public Object a() {
        while (this.c.hasNext()) {
            Object next = this.c.next();
            if (this.d.b.contains(next)) {
                return next;
            }
        }
        return b();
    }
}

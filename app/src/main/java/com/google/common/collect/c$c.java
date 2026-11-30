package com.google.common.collect;

import defpackage.df0;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class c$c implements Iterator {
    public int a;
    public int b = -1;
    public int c;
    public final /* synthetic */ c d;

    public c$c(c cVar) {
        this.d = cVar;
        this.a = cVar.backingMap.e();
        this.c = cVar.backingMap.d;
    }

    public final void a() {
        if (this.d.backingMap.d == this.c) {
            return;
        }
        td.a();
    }

    public abstract Object b(int i);

    @Override // java.util.Iterator
    public boolean hasNext() {
        a();
        return this.a >= 0;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        Object objB = b(this.a);
        int i = this.a;
        this.b = i;
        this.a = this.d.backingMap.s(i);
        return objB;
    }

    @Override // java.util.Iterator
    public void remove() {
        a();
        df0.e(this.b != -1);
        c cVar = this.d;
        cVar.size -= (long) cVar.backingMap.x(this.b);
        this.a = this.d.backingMap.t(this.a, this.b);
        this.b = -1;
        this.c = this.d.backingMap.d;
    }
}

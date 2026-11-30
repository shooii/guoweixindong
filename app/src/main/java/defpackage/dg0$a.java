package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class dg0$a implements Iterator {
    public int a;
    public int b;
    public int c = -1;
    public final /* synthetic */ dg0 d;

    public dg0$a(dg0 dg0Var) {
        this.d = dg0Var;
        this.a = dg0.access$000(dg0Var);
        this.b = dg0Var.firstEntryIndex();
    }

    public final void a() {
        if (dg0.access$000(this.d) == this.a) {
            return;
        }
        td.a();
    }

    public void b() {
        this.a += 32;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.b >= 0;
    }

    @Override // java.util.Iterator
    public Object next() {
        a();
        if (!hasNext()) {
            gv.a();
            return null;
        }
        int i = this.b;
        this.c = i;
        Object objAccess$100 = dg0.access$100(this.d, i);
        this.b = this.d.getSuccessor(this.b);
        return objAccess$100;
    }

    @Override // java.util.Iterator
    public void remove() {
        a();
        df0.e(this.c >= 0);
        b();
        dg0 dg0Var = this.d;
        dg0Var.remove(dg0.access$100(dg0Var, this.c));
        this.b = this.d.adjustAfterRemove(this.b, this.c);
        this.c = -1;
    }
}

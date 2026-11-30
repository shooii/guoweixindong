package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class cg0$e implements Iterator {
    public int a;
    public int b;
    public int c;
    public final /* synthetic */ cg0 d;

    public cg0$e(cg0 cg0Var) {
        this.d = cg0Var;
        this.a = cg0.access$000(cg0Var);
        this.b = cg0Var.firstEntryIndex();
        this.c = -1;
    }

    public final void a() {
        if (cg0.access$000(this.d) == this.a) {
            return;
        }
        td.a();
    }

    public abstract Object b(int i);

    public void c() {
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
        Object objB = b(i);
        this.b = this.d.getSuccessor(this.b);
        return objB;
    }

    @Override // java.util.Iterator
    public void remove() {
        a();
        df0.e(this.c >= 0);
        c();
        cg0 cg0Var = this.d;
        cg0Var.remove(cg0.access$100(cg0Var, this.c));
        this.b = this.d.adjustAfterRemove(this.b, this.c);
        this.c = -1;
    }

    public /* synthetic */ cg0$e(cg0 cg0Var, cg0$a cg0_a) {
        this(cg0Var);
    }
}

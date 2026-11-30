package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class x0$b implements Iterator, yh2 {
    public int a;
    public final /* synthetic */ x0 b;

    public x0$b(x0 x0Var) {
        this.b = x0Var;
    }

    public final int a() {
        return this.a;
    }

    public final void b(int i) {
        this.a = i;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.a < this.b.size();
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            gv.a();
            return null;
        }
        x0 x0Var = this.b;
        int i = this.a;
        this.a = i + 1;
        return x0Var.get(i);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class x0$c extends x0$b implements ListIterator, yh2 {
    public final /* synthetic */ x0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0$c(x0 x0Var, int i) {
        super(x0Var);
        this.c = x0Var;
        x0.Companion.c(i, x0Var.size());
        b(i);
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return a() > 0;
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return a();
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            gv.a();
            return null;
        }
        x0 x0Var = this.c;
        b(a() - 1);
        return x0Var.get(a());
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return a() - 1;
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

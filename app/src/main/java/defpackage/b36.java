package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b36 extends v26 implements ListIterator {
    public final /* synthetic */ e36 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b36(e36 e36Var, int i) {
        super(e36Var, ((List) e36Var.b).listIterator(i));
        this.d = e36Var;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        boolean zIsEmpty = this.d.isEmpty();
        a();
        ((ListIterator) this.a).add(obj);
        h36 h36Var = this.d.f;
        h36.zzq(h36Var, h36.zzg(h36Var) + 1);
        if (zIsEmpty) {
            this.d.a();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        a();
        return ((ListIterator) this.a).hasPrevious();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        a();
        return ((ListIterator) this.a).nextIndex();
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        return ((ListIterator) this.a).previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        a();
        return ((ListIterator) this.a).previousIndex();
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        a();
        ((ListIterator) this.a).set(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b36(e36 e36Var) {
        super(e36Var);
        this.d = e36Var;
    }
}

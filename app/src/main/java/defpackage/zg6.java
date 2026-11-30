package defpackage;

import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class zg6 implements Iterator {
    public final ArrayDeque a;
    public l86 b;

    public /* synthetic */ zg6(r86 r86Var, wg6 wg6Var) {
        if (!(r86Var instanceof fh6)) {
            this.a = null;
            this.b = (l86) r86Var;
            return;
        }
        fh6 fh6Var = (fh6) r86Var;
        ArrayDeque arrayDeque = new ArrayDeque(fh6Var.zzf());
        this.a = arrayDeque;
        arrayDeque.push(fh6Var);
        this.b = b(fh6.zzg(fh6Var));
    }

    public final l86 a() {
        l86 l86VarB;
        l86 l86Var = this.b;
        l86 l86Var2 = null;
        if (l86Var == null) {
            gv.a();
            return null;
        }
        do {
            ArrayDeque arrayDeque = this.a;
            if (arrayDeque != null && !arrayDeque.isEmpty()) {
                l86VarB = b(fh6.zzx((fh6) this.a.pop()));
            }
            this.b = l86Var2;
            return l86Var;
        } while (l86VarB.zzd() == 0);
        l86Var2 = l86VarB;
        this.b = l86Var2;
        return l86Var;
    }

    public final l86 b(r86 r86Var) {
        while (r86Var instanceof fh6) {
            fh6 fh6Var = (fh6) r86Var;
            this.a.push(fh6Var);
            r86Var = fh6.zzg(fh6Var);
        }
        return (l86) r86Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return a();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}

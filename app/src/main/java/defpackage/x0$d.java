package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class x0$d extends x0 implements RandomAccess {
    public final x0 a;
    public final int b;
    public int c;

    public x0$d(x0 x0Var, int i, int i2) {
        x0Var.getClass();
        this.a = x0Var;
        this.b = i;
        x0.Companion.d(i, i2, x0Var.size());
        this.c = i2 - i;
    }

    @Override // defpackage.x0, java.util.List
    public Object get(int i) {
        x0.Companion.b(i, this.c);
        return this.a.get(this.b + i);
    }

    @Override // defpackage.o0
    public int getSize() {
        return this.c;
    }

    @Override // defpackage.x0, java.util.List
    public List subList(int i, int i2) {
        x0.Companion.d(i, i2, this.c);
        x0 x0Var = this.a;
        int i3 = this.b;
        return new x0$d(x0Var, i + i3, i3 + i2);
    }
}

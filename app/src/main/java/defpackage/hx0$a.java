package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class hx0$a implements Iterator, yh2 {
    public int a = -1;
    public int b;
    public int c;
    public ba2 d;
    public int e;
    public final /* synthetic */ hx0 f;

    public hx0$a(hx0 hx0Var) {
        this.f = hx0Var;
        int iD = l34.d(hx0.e(hx0Var), 0, hx0.c(hx0Var).length());
        this.b = iD;
        this.c = iD;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX WARN: Code duplicated, block: B:12:0x0030 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x0097  */
    private final void a() {
        ep3 ep3Var;
        if (this.c < 0) {
            this.a = 0;
            this.d = null;
            return;
        }
        if (hx0.d(this.f) > 0) {
            int i = this.e + 1;
            this.e = i;
            if (i >= hx0.d(this.f)) {
                this.d = new ba2(this.b, cp4.J(hx0.c(this.f)));
                this.c = -1;
            } else if (this.c > hx0.c(this.f).length() && (ep3Var = (ep3) hx0.b(this.f).invoke(hx0.c(this.f), Integer.valueOf(this.c))) != null) {
                int iIntValue = ((Number) ep3Var.component1()).intValue();
                int iIntValue2 = ((Number) ep3Var.component2()).intValue();
                this.d = l34.g(this.b, iIntValue);
                int i2 = iIntValue + iIntValue2;
                this.b = i2;
                this.c = i2 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.d = new ba2(this.b, cp4.J(hx0.c(this.f)));
                this.c = -1;
            }
        } else if (this.c > hx0.c(this.f).length()) {
            this.d = new ba2(this.b, cp4.J(hx0.c(this.f)));
            this.c = -1;
        } else {
            int iIntValue3 = ((Number) ep3Var.component1()).intValue();
            int iIntValue4 = ((Number) ep3Var.component2()).intValue();
            this.d = l34.g(this.b, iIntValue3);
            int i3 = iIntValue3 + iIntValue4;
            this.b = i3;
            this.c = i3 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.a = 1;
    }

    public ba2 b() {
        if (this.a == -1) {
            a();
        }
        if (this.a == 0) {
            gv.a();
            return null;
        }
        ba2 ba2Var = this.d;
        ba2Var.getClass();
        this.d = null;
        this.a = -1;
        return ba2Var;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        if (this.a == -1) {
            a();
        }
        return this.a == 1;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        return b();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

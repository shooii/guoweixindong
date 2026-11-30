package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pf2 extends oe2 {
    public final if2 f;
    public final boolean g;
    public final boolean h;

    public pf2(if2 if2Var, String str, oe2$b... oe2_bArr) {
        super(str, oe2_bArr);
        this.f = if2Var;
        boolean z = if2Var instanceof nf2;
        boolean z2 = true;
        this.g = z || (if2Var instanceof of2);
        if ((if2Var instanceof if2$d) || (z && ((nf2) if2Var).a < 0)) {
            z2 = false;
        }
        this.h = z2;
    }

    @Override // defpackage.oe2
    public boolean b(Object obj) {
        oe2$a oe2_a = new oe2$a(this, null, this.f, null, 0L);
        oe2_a.f = obj;
        return this.f.b(oe2_a);
    }

    @Override // defpackage.oe2
    public Object c(Object obj) {
        oe2$a oe2_a = new oe2$a(this, null, this.f, null, 0L);
        oe2_a.f = obj;
        this.f.c(oe2_a);
        return oe2_a.g;
    }

    @Override // defpackage.oe2
    public Object d(xf2 xf2Var) {
        oe2$a oe2_a = new oe2$a(this, null, this.f, null, 0L);
        if (this.h) {
            this.f.a(xf2Var, oe2_a);
        } else {
            oe2_a.f = xf2Var.w1();
            this.f.c(oe2_a);
        }
        return oe2_a.g;
    }

    @Override // defpackage.oe2
    public boolean i() {
        return this.g;
    }

    @Override // defpackage.oe2
    public boolean n(Object obj) {
        oe2$a oe2_a = new oe2$a(this, null, this.f, null, 0L);
        oe2_a.f = obj;
        return this.f.d(oe2_a);
    }

    @Override // defpackage.oe2
    public void o(Object obj, Object obj2) {
        oe2$a oe2_a = new oe2$a(this, null, this.f, null, 0L);
        oe2_a.f = obj;
        this.f.e(oe2_a, obj2);
    }
}

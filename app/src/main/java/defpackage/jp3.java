package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class jp3 extends h0 {
    public final ip3 a = new ip3();
    public el2 b = new el2();

    @Override // defpackage.h0, defpackage.is
    public void b(g92 g92Var) {
        CharSequence charSequenceD = this.b.d();
        if (charSequenceD.length() > 0) {
            g92Var.a(charSequenceD.toString(), this.a);
        }
    }

    @Override // defpackage.h0, defpackage.is
    public boolean c() {
        return true;
    }

    @Override // defpackage.is
    public cs e() {
        return this.a;
    }

    @Override // defpackage.h0, defpackage.is
    public void f(CharSequence charSequence) {
        this.b.f(charSequence);
    }

    @Override // defpackage.is
    public es g(sp3 sp3Var) {
        return !sp3Var.a() ? es.b(sp3Var.getIndex()) : es.d();
    }

    @Override // defpackage.h0, defpackage.is
    public void h() {
        if (this.b.d().length() == 0) {
            this.a.l();
        }
    }

    public CharSequence i() {
        return this.b.d();
    }

    public List j() {
        return this.b.c();
    }
}

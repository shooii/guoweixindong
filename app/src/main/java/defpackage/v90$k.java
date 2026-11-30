package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class v90$k extends v90 {
    public final v90 a;

    public v90$k(v90 v90Var) {
        this.a = (v90) fw3.n(v90Var);
    }

    @Override // defpackage.jw3
    public /* bridge */ /* synthetic */ boolean apply(Object obj) {
        return super.e((Character) obj);
    }

    @Override // defpackage.v90
    public boolean m(char c) {
        return !this.a.m(c);
    }

    @Override // defpackage.v90
    public boolean n(CharSequence charSequence) {
        return this.a.o(charSequence);
    }

    @Override // defpackage.v90
    public boolean o(CharSequence charSequence) {
        return this.a.n(charSequence);
    }

    @Override // defpackage.v90
    public v90 p() {
        return this.a;
    }

    public String toString() {
        return this.a + ".negate()";
    }
}

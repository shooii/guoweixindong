package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ri$b implements Runnable {
    public final /* synthetic */ ri a;

    public ri$b(ri riVar) {
        this.a = riVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ri riVar = this.a;
        if (riVar.o) {
            if (riVar.m) {
                riVar.m = false;
                riVar.a.m();
            }
            ri$a ri_a = this.a.a;
            if (ri_a.h() || !this.a.u()) {
                this.a.o = false;
                return;
            }
            ri riVar2 = this.a;
            if (riVar2.n) {
                riVar2.n = false;
                riVar2.c();
            }
            ri_a.a();
            this.a.j(ri_a.b(), ri_a.c());
            va5.V(this.a.c, this);
        }
    }
}

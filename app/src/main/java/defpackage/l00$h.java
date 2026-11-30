package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l00$h {
    public l00$h$a a;
    public final /* synthetic */ l00 b;

    public l00$h(l00 l00Var) {
        this.b = l00Var;
        this.a = null;
    }

    public void a() {
        l00$h$a l00_h_a = this.a;
        if (l00_h_a != null) {
            l00_h_a.c();
        }
        this.a = null;
    }

    public void b() {
        this.b.Z("Camera receive onErrorCallback");
        a();
    }

    public boolean c() {
        l00$h$a l00_h_a = this.a;
        return (l00_h_a == null || l00_h_a.f()) ? false : true;
    }

    public void d() {
        l00$i l00_i = this.b.e;
        l00$i l00_i2 = l00$i.OPENING;
        l00 l00Var = this.b;
        if (l00_i != l00_i2) {
            l00Var.Z("Don't need the onError timeout handler.");
            return;
        }
        l00Var.Z("Camera waiting for onError.");
        a();
        this.a = new l00$h$a(this);
    }

    public /* synthetic */ l00$h(l00 l00Var, l00$a l00_a) {
        this(l00Var);
    }
}

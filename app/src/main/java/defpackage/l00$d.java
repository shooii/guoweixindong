package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l00$d implements kw1 {
    public final /* synthetic */ q80 a;
    public final /* synthetic */ l00 b;

    public l00$d(l00 l00Var, q80 q80Var) {
        this.b = l00Var;
        this.a = q80Var;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        if (th instanceof zw0$a) {
            mf4 mf4VarB0 = this.b.b0(((zw0$a) th).getDeferrableSurface());
            if (mf4VarB0 != null) {
                this.b.w0(mf4VarB0);
                return;
            }
            return;
        }
        boolean z = th instanceof CancellationException;
        l00 l00Var = this.b;
        if (z) {
            l00Var.Z("Unable to configure camera cancelled");
            return;
        }
        l00$i l00_i = l00Var.e;
        l00$i l00_i2 = l00$i.OPENED;
        if (l00_i == l00_i2) {
            this.b.D0(l00_i2, d60$b.b(4, th));
        }
        wn2.d("Camera2CameraImpl", "Unable to configure camera " + this.b, th);
        l00 l00Var2 = this.b;
        if (l00Var2.m == this.a) {
            l00Var2.A0(false);
        }
    }

    public void b(Void r2) {
        if (this.b.u.e() == 2 && this.b.e == l00$i.OPENED) {
            this.b.C0(l00$i.CONFIGURED);
        }
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }
}

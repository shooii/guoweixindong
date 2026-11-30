package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class wt5 extends ts5 {
    public final lw4 b;
    public final mw4 c;
    public final sm4 d;

    public wt5(int i, lw4 lw4Var, mw4 mw4Var, sm4 sm4Var) {
        super(i);
        this.c = mw4Var;
        this.b = lw4Var;
        this.d = sm4Var;
        if (i == 2 && lw4Var.c()) {
            xm5.a("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // defpackage.eu5
    public final void a(Status status) {
        this.c.d(this.d.a(status));
    }

    @Override // defpackage.eu5
    public final void b(Exception exc) {
        this.c.d(exc);
    }

    @Override // defpackage.eu5
    public final void c(gs5 gs5Var) throws DeadObjectException {
        try {
            this.b.b(gs5Var.u(), this.c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(eu5.e(e2));
        } catch (RuntimeException e3) {
            this.c.d(e3);
        }
    }

    @Override // defpackage.eu5
    public final void d(rr5 rr5Var, boolean z) {
        rr5Var.b(this.c, z);
    }

    @Override // defpackage.ts5
    public final boolean f(gs5 gs5Var) {
        return this.b.c();
    }

    @Override // defpackage.ts5
    public final uh1[] g(gs5 gs5Var) {
        return this.b.e();
    }
}

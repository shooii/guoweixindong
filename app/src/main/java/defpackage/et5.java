package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class et5 extends ts5 {
    public final mw4 b;

    public et5(int i, mw4 mw4Var) {
        super(i);
        this.b = mw4Var;
    }

    @Override // defpackage.eu5
    public final void a(Status status) {
        this.b.d(new va(status));
    }

    @Override // defpackage.eu5
    public final void b(Exception exc) {
        this.b.d(exc);
    }

    @Override // defpackage.eu5
    public final void c(gs5 gs5Var) throws DeadObjectException {
        try {
            h(gs5Var);
        } catch (DeadObjectException e) {
            a(eu5.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(eu5.e(e2));
        } catch (RuntimeException e3) {
            this.b.d(e3);
        }
    }

    public abstract void h(gs5 gs5Var);
}

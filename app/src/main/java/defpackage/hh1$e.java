package defpackage;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hh1$e implements rv3 {
    public final hh1$d a;
    public final hh1$g b;
    public final rv3 c;

    public hh1$e(rv3 rv3Var, hh1$d hh1_d, hh1$g hh1_g) {
        this.c = rv3Var;
        this.a = hh1_d;
        this.b = hh1_g;
    }

    @Override // defpackage.rv3
    public boolean a(Object obj) {
        if (obj instanceof hh1$f) {
            ((hh1$f) obj).d().b(true);
        }
        this.b.a(obj);
        return this.c.a(obj);
    }

    @Override // defpackage.rv3
    public Object acquire() {
        Object objAcquire = this.c.acquire();
        if (objAcquire == null) {
            objAcquire = this.a.a();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + objAcquire.getClass());
            }
        }
        if (objAcquire instanceof hh1$f) {
            ((hh1$f) objAcquire).d().b(false);
        }
        return objAcquire;
    }
}

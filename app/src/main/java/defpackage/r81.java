package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class r81 extends vg4 {
    public r81(v84 v84Var) {
        super(v84Var);
    }

    public abstract void bind(gs4 gs4Var, Object obj);

    public final int handle(Object obj) {
        gs4 gs4VarAcquire = acquire();
        try {
            bind(gs4VarAcquire, obj);
            return gs4VarAcquire.u();
        } finally {
            release(gs4VarAcquire);
        }
    }

    public final int handleMultiple(Iterable<Object> iterable) {
        gs4 gs4VarAcquire = acquire();
        try {
            Iterator<Object> it = iterable.iterator();
            int iU = 0;
            while (it.hasNext()) {
                bind(gs4VarAcquire, it.next());
                iU += gs4VarAcquire.u();
            }
            release(gs4VarAcquire);
            return iU;
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }

    public final int handleMultiple(Object[] objArr) {
        gs4 gs4VarAcquire = acquire();
        try {
            int iU = 0;
            for (Object obj : objArr) {
                bind(gs4VarAcquire, obj);
                iU += gs4VarAcquire.u();
            }
            release(gs4VarAcquire);
            return iU;
        } catch (Throwable th) {
            release(gs4VarAcquire);
            throw th;
        }
    }
}

package androidx.room;

import androidx.lifecycle.l;
import defpackage.uc2;
import defpackage.v84;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e extends l {
    public final v84 l;
    public final boolean m;
    public final Callable n;
    public final uc2 o;
    public final c$c p;
    public final AtomicBoolean q = new AtomicBoolean(true);
    public final AtomicBoolean r = new AtomicBoolean(false);
    public final AtomicBoolean s = new AtomicBoolean(false);
    public final Runnable t = new e$a(this);
    public final Runnable u = new e$b(this);

    public e(v84 v84Var, uc2 uc2Var, boolean z, Callable callable, String[] strArr) {
        this.l = v84Var;
        this.m = z;
        this.n = callable;
        this.o = uc2Var;
        this.p = new e$c(this, strArr);
    }

    public static /* synthetic */ void o(e eVar, Object obj) {
        eVar.l(obj);
    }

    @Override // androidx.lifecycle.l
    public void j() {
        super.j();
        this.o.b(this);
        p().execute(this.t);
    }

    @Override // androidx.lifecycle.l
    public void k() {
        super.k();
        this.o.c(this);
    }

    public Executor p() {
        boolean z = this.m;
        v84 v84Var = this.l;
        return z ? v84Var.getTransactionExecutor() : v84Var.getQueryExecutor();
    }
}

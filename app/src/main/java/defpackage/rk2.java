package defpackage;

import androidx.lifecycle.g;
import androidx.lifecycle.g$a;
import androidx.lifecycle.g$b;
import androidx.lifecycle.m;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rk2 implements hk2, tk2 {
    public final Set a = new HashSet();
    public final g b;

    public rk2(g gVar) {
        this.b = gVar;
        gVar.a(this);
    }

    @Override // defpackage.hk2
    public void a(sk2 sk2Var) {
        this.a.add(sk2Var);
        if (this.b.b() == g$b.DESTROYED) {
            sk2Var.onDestroy();
        } else if (this.b.b().isAtLeast(g$b.STARTED)) {
            sk2Var.onStart();
        } else {
            sk2Var.onStop();
        }
    }

    @Override // defpackage.hk2
    public void b(sk2 sk2Var) {
        this.a.remove(sk2Var);
    }

    @m(g$a.ON_DESTROY)
    public void onDestroy(uk2 uk2Var) {
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            ((sk2) it.next()).onDestroy();
        }
        uk2Var.getLifecycle().c(this);
    }

    @m(g$a.ON_START)
    public void onStart(uk2 uk2Var) {
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            ((sk2) it.next()).onStart();
        }
    }

    @m(g$a.ON_STOP)
    public void onStop(uk2 uk2Var) {
        Iterator it = b85.i(this.a).iterator();
        while (it.hasNext()) {
            ((sk2) it.next()).onStop();
        }
    }
}

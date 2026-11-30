package defpackage;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gs5 implements my1$a, my1$b {
    public final pa$f b;
    public final za c;
    public final rr5 d;
    public final int g;
    public final bt5 h;
    public boolean i;
    public final /* synthetic */ ny1 m;
    public final Queue a = new LinkedList();
    public final Set e = new HashSet();
    public final Map f = new HashMap();
    public final List j = new ArrayList();
    public hi0 k = null;
    public int l = 0;

    public gs5(ny1 ny1Var, jy1 jy1Var) {
        this.m = ny1Var;
        pa$f pa_fK = jy1Var.k(ny1.n(ny1Var).getLooper(), this);
        this.b = pa_fK;
        this.c = jy1Var.h();
        this.d = new rr5();
        this.g = jy1Var.j();
        if (pa_fK.f()) {
            this.h = jy1Var.l(ny1.m(ny1Var), ny1.n(ny1Var));
        } else {
            this.h = null;
        }
    }

    public static /* bridge */ /* synthetic */ void A(gs5 gs5Var, is5 is5Var) {
        if (gs5Var.j.contains(is5Var) && !gs5Var.i) {
            if (gs5Var.b.isConnected()) {
                gs5Var.i();
            } else {
                gs5Var.D();
            }
        }
    }

    public static /* bridge */ /* synthetic */ void B(gs5 gs5Var, is5 is5Var) {
        uh1[] uh1VarArrG;
        if (gs5Var.j.remove(is5Var)) {
            ny1.n(gs5Var.m).removeMessages(15, is5Var);
            ny1.n(gs5Var.m).removeMessages(16, is5Var);
            uh1 uh1VarA = is5.a(is5Var);
            ArrayList arrayList = new ArrayList(gs5Var.a.size());
            for (eu5 eu5Var : gs5Var.a) {
                if ((eu5Var instanceof ts5) && (uh1VarArrG = ((ts5) eu5Var).g(gs5Var)) != null && xd.b(uh1VarArrG, uh1VarA)) {
                    arrayList.add(eu5Var);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                eu5 eu5Var2 = (eu5) arrayList.get(i);
                gs5Var.a.remove(eu5Var2);
                eu5Var2.b(new m65(uh1VarA));
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean L(gs5 gs5Var) {
        return gs5Var.i;
    }

    public static /* bridge */ /* synthetic */ pa$f t(gs5 gs5Var) {
        return gs5Var.b;
    }

    public static /* bridge */ /* synthetic */ za v(gs5 gs5Var) {
        return gs5Var.c;
    }

    public static /* bridge */ /* synthetic */ void x(gs5 gs5Var, Status status) {
        gs5Var.g(status);
    }

    public static /* bridge */ /* synthetic */ void y(gs5 gs5Var) {
        gs5Var.j();
    }

    public static /* bridge */ /* synthetic */ void z(gs5 gs5Var, int i) {
        gs5Var.k(i);
    }

    public final void C() {
        ew3.d(ny1.n(this.m));
        this.k = null;
    }

    public final void D() {
        ew3.d(ny1.n(this.m));
        if (this.b.isConnected() || this.b.isConnecting()) {
            return;
        }
        try {
            ny1 ny1Var = this.m;
            int iB = ny1.u(ny1Var).b(ny1.m(ny1Var), this.b);
            if (iB != 0) {
                hi0 hi0Var = new hi0(iB, null);
                Log.w("GoogleApiManager", "The service for " + this.b.getClass().getName() + " is not available: " + hi0Var.toString());
                G(hi0Var, null);
                return;
            }
            ny1 ny1Var2 = this.m;
            pa$f pa_f = this.b;
            ks5 ks5Var = new ks5(ny1Var2, pa_f, this.c);
            if (pa_f.f()) {
                ((bt5) ew3.k(this.h)).B(ks5Var);
            }
            try {
                this.b.j(ks5Var);
            } catch (SecurityException e) {
                G(new hi0(10), e);
            }
        } catch (IllegalStateException e2) {
            G(new hi0(10), e2);
        }
    }

    public final void E(eu5 eu5Var) {
        ew3.d(ny1.n(this.m));
        if (this.b.isConnected()) {
            if (o(eu5Var)) {
                l();
                return;
            } else {
                this.a.add(eu5Var);
                return;
            }
        }
        this.a.add(eu5Var);
        hi0 hi0Var = this.k;
        if (hi0Var == null || !hi0Var.d()) {
            D();
        } else {
            G(this.k, null);
        }
    }

    public final void F() {
        this.l++;
    }

    public final void G(hi0 hi0Var, Exception exc) {
        ew3.d(ny1.n(this.m));
        bt5 bt5Var = this.h;
        if (bt5Var != null) {
            bt5Var.C();
        }
        C();
        ny1.u(this.m).c();
        f(hi0Var);
        if ((this.b instanceof uu5) && hi0Var.a() != 24) {
            ny1.y(this.m, true);
            ny1 ny1Var = this.m;
            ny1.n(ny1Var).sendMessageDelayed(ny1.n(ny1Var).obtainMessage(19), 300000L);
        }
        if (hi0Var.a() == 4) {
            g(ny1.p());
            return;
        }
        if (this.a.isEmpty()) {
            this.k = hi0Var;
            return;
        }
        ny1 ny1Var2 = this.m;
        if (exc != null) {
            ew3.d(ny1.n(ny1Var2));
            h(null, exc, false);
            return;
        }
        boolean zC = ny1.c(ny1Var2);
        za zaVar = this.c;
        if (!zC) {
            g(ny1.q(zaVar, hi0Var));
            return;
        }
        h(ny1.q(zaVar, hi0Var), null, true);
        if (this.a.isEmpty() || p(hi0Var) || this.m.e(hi0Var, this.g)) {
            return;
        }
        if (hi0Var.a() == 18) {
            this.i = true;
        }
        if (!this.i) {
            g(ny1.q(this.c, hi0Var));
            return;
        }
        ny1 ny1Var3 = this.m;
        ny1.n(ny1Var3).sendMessageDelayed(Message.obtain(ny1.n(ny1Var3), 9, this.c), 5000L);
    }

    public final void H(hi0 hi0Var) {
        ew3.d(ny1.n(this.m));
        pa$f pa_f = this.b;
        pa_f.a("onSignInFailed for " + pa_f.getClass().getName() + " with " + String.valueOf(hi0Var));
        G(hi0Var, null);
    }

    public final void I() {
        ew3.d(ny1.n(this.m));
        if (this.i) {
            D();
        }
    }

    public final void J() {
        ew3.d(ny1.n(this.m));
        g(ny1.p);
        this.d.d();
        for (zl2 zl2Var : (zl2[]) this.f.keySet().toArray(new zl2[0])) {
            E(new au5(zl2Var, new mw4()));
        }
        f(new hi0(4));
        if (this.b.isConnected()) {
            this.b.e(new fs5(this));
        }
    }

    public final void K() {
        ew3.d(ny1.n(this.m));
        if (this.i) {
            n();
            ny1 ny1Var = this.m;
            g(ny1.o(ny1Var).g(ny1.m(ny1Var)) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.b.a("Timing out connection while resuming.");
        }
    }

    @Override // defpackage.fi0
    public final void a(Bundle bundle) {
        if (Looper.myLooper() == ny1.n(this.m).getLooper()) {
            j();
        } else {
            ny1.n(this.m).post(new cs5(this));
        }
    }

    @Override // defpackage.tl3
    public final void b(hi0 hi0Var) {
        G(hi0Var, null);
    }

    public final boolean c() {
        return this.b.f();
    }

    public final boolean d() {
        return q(true);
    }

    public final uh1 e(uh1[] uh1VarArr) {
        if (uh1VarArr != null && uh1VarArr.length != 0) {
            uh1[] uh1VarArrL = this.b.l();
            if (uh1VarArrL == null) {
                uh1VarArrL = new uh1[0];
            }
            nd ndVar = new nd(uh1VarArrL.length);
            for (uh1 uh1Var : uh1VarArrL) {
                ndVar.put(uh1Var.a(), Long.valueOf(uh1Var.b()));
            }
            for (uh1 uh1Var2 : uh1VarArr) {
                Long l = (Long) ndVar.get(uh1Var2.a());
                if (l == null || l.longValue() < uh1Var2.b()) {
                    return uh1Var2;
                }
            }
        }
        return null;
    }

    public final void f(hi0 hi0Var) {
        Iterator it = this.e.iterator();
        if (!it.hasNext()) {
            this.e.clear();
            return;
        }
        ch5.a(it.next());
        if (bi3.a(hi0Var, hi0.e)) {
            this.b.b();
        }
        throw null;
    }

    public final void g(Status status) {
        ew3.d(ny1.n(this.m));
        h(status, null, false);
    }

    public final void h(Status status, Exception exc, boolean z) {
        ew3.d(ny1.n(this.m));
        if ((status == null) == (exc == null)) {
            xm5.a("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            eu5 eu5Var = (eu5) it.next();
            if (!z || eu5Var.a == 2) {
                if (status != null) {
                    eu5Var.a(status);
                } else {
                    eu5Var.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void i() {
        ArrayList arrayList = new ArrayList(this.a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            eu5 eu5Var = (eu5) arrayList.get(i);
            if (!this.b.isConnected()) {
                return;
            }
            if (o(eu5Var)) {
                this.a.remove(eu5Var);
            }
        }
    }

    public final void j() {
        C();
        f(hi0.e);
        n();
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            xs5 xs5Var = (xs5) it.next();
            if (e(xs5Var.a.b()) != null) {
                it.remove();
            } else {
                try {
                    xs5Var.a.c(this.b, new mw4());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    this.b.a("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        i();
        l();
    }

    public final void k(int i) {
        C();
        this.i = true;
        this.d.c(i, this.b.m());
        za zaVar = this.c;
        ny1 ny1Var = this.m;
        ny1.n(ny1Var).sendMessageDelayed(Message.obtain(ny1.n(ny1Var), 9, zaVar), 5000L);
        za zaVar2 = this.c;
        ny1 ny1Var2 = this.m;
        ny1.n(ny1Var2).sendMessageDelayed(Message.obtain(ny1.n(ny1Var2), 11, zaVar2), 120000L);
        ny1.u(this.m).c();
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((xs5) it.next()).c.run();
        }
    }

    public final void l() {
        ny1.n(this.m).removeMessages(12, this.c);
        za zaVar = this.c;
        ny1 ny1Var = this.m;
        ny1.n(ny1Var).sendMessageDelayed(ny1.n(ny1Var).obtainMessage(12, zaVar), ny1.l(this.m));
    }

    public final void m(eu5 eu5Var) {
        eu5Var.d(this.d, c());
        try {
            eu5Var.c(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.b.a("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    public final void n() {
        if (this.i) {
            ny1 ny1Var = this.m;
            ny1.n(ny1Var).removeMessages(11, this.c);
            ny1 ny1Var2 = this.m;
            ny1.n(ny1Var2).removeMessages(9, this.c);
            this.i = false;
        }
    }

    public final boolean o(eu5 eu5Var) {
        if (!(eu5Var instanceof ts5)) {
            m(eu5Var);
            return true;
        }
        ts5 ts5Var = (ts5) eu5Var;
        uh1 uh1VarE = e(ts5Var.g(this));
        if (uh1VarE == null) {
            m(eu5Var);
            return true;
        }
        Log.w("GoogleApiManager", this.b.getClass().getName() + " could not execute call because it requires feature (" + uh1VarE.a() + ", " + uh1VarE.b() + ").");
        if (!ny1.c(this.m) || !ts5Var.f(this)) {
            ts5Var.b(new m65(uh1VarE));
            return true;
        }
        is5 is5Var = new is5(this.c, uh1VarE, null);
        int iIndexOf = this.j.indexOf(is5Var);
        List list = this.j;
        if (iIndexOf >= 0) {
            is5 is5Var2 = (is5) list.get(iIndexOf);
            ny1.n(this.m).removeMessages(15, is5Var2);
            ny1 ny1Var = this.m;
            ny1.n(ny1Var).sendMessageDelayed(Message.obtain(ny1.n(ny1Var), 15, is5Var2), 5000L);
            return false;
        }
        list.add(is5Var);
        ny1 ny1Var2 = this.m;
        ny1.n(ny1Var2).sendMessageDelayed(Message.obtain(ny1.n(ny1Var2), 15, is5Var), 5000L);
        ny1 ny1Var3 = this.m;
        ny1.n(ny1Var3).sendMessageDelayed(Message.obtain(ny1.n(ny1Var3), 16, is5Var), 120000L);
        hi0 hi0Var = new hi0(2, null);
        if (p(hi0Var)) {
            return false;
        }
        this.m.e(hi0Var, this.g);
        return false;
    }

    @Override // defpackage.fi0
    public final void onConnectionSuspended(int i) {
        if (Looper.myLooper() == ny1.n(this.m).getLooper()) {
            k(i);
        } else {
            ny1.n(this.m).post(new ds5(this, i));
        }
    }

    public final boolean p(hi0 hi0Var) {
        synchronized (ny1.v()) {
            try {
                ny1 ny1Var = this.m;
                if (ny1.r(ny1Var) == null || !ny1.x(ny1Var).contains(this.c)) {
                    return false;
                }
                ny1.r(this.m).s(hi0Var, this.g);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean q(boolean z) {
        ew3.d(ny1.n(this.m));
        if (!this.b.isConnected() || !this.f.isEmpty()) {
            return false;
        }
        if (!this.d.e()) {
            this.b.a("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        l();
        return false;
    }

    public final int r() {
        return this.g;
    }

    public final int s() {
        return this.l;
    }

    public final pa$f u() {
        return this.b;
    }

    public final Map w() {
        return this.f;
    }
}

package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ny1 implements Handler$Callback {
    public static final Status p = new Status(4, "Sign-out occurred while this API call was in progress.");
    public static final Status q = new Status(4, "The user must be signed in to make this API call.");
    public static final Object r = new Object();
    public static ny1 s;
    public vw4 c;
    public xw4 d;
    public final Context e;
    public final ky1 f;
    public final ju5 g;
    public final Handler n;
    public volatile boolean o;
    public long a = 10000;
    public boolean b = false;
    public final AtomicInteger h = new AtomicInteger(1);
    public final AtomicInteger i = new AtomicInteger(0);
    public final Map j = new ConcurrentHashMap(5, 0.75f, 1);
    public sr5 k = null;
    public final Set l = new ud();
    public final Set m = new ud();

    public ny1(Context context, Looper looper, ky1 ky1Var) {
        this.o = true;
        this.e = context;
        bv5 bv5Var = new bv5(looper, this);
        this.n = bv5Var;
        this.f = ky1Var;
        this.g = new ju5(ky1Var);
        if (w01.a(context)) {
            this.o = false;
        }
        bv5Var.sendMessage(bv5Var.obtainMessage(6));
    }

    public static /* bridge */ /* synthetic */ boolean c(ny1 ny1Var) {
        return ny1Var.o;
    }

    public static Status f(za zaVar, hi0 hi0Var) {
        return new Status(hi0Var, "API: " + zaVar.b() + " is not available on this device. Connection failed with: " + String.valueOf(hi0Var));
    }

    public static /* bridge */ /* synthetic */ long l(ny1 ny1Var) {
        return ny1Var.a;
    }

    public static /* bridge */ /* synthetic */ Context m(ny1 ny1Var) {
        return ny1Var.e;
    }

    public static /* bridge */ /* synthetic */ Handler n(ny1 ny1Var) {
        return ny1Var.n;
    }

    public static /* bridge */ /* synthetic */ ky1 o(ny1 ny1Var) {
        return ny1Var.f;
    }

    public static /* bridge */ /* synthetic */ Status p() {
        return q;
    }

    public static /* bridge */ /* synthetic */ Status q(za zaVar, hi0 hi0Var) {
        return f(zaVar, hi0Var);
    }

    public static /* bridge */ /* synthetic */ sr5 r(ny1 ny1Var) {
        return ny1Var.k;
    }

    public static ny1 t(Context context) {
        ny1 ny1Var;
        synchronized (r) {
            try {
                ny1Var = s;
                if (ny1Var == null) {
                    ny1 ny1Var2 = new ny1(context.getApplicationContext(), hy1.b().getLooper(), ky1.m());
                    s = ny1Var2;
                    ny1Var = ny1Var2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ny1Var;
    }

    public static /* bridge */ /* synthetic */ ju5 u(ny1 ny1Var) {
        return ny1Var.g;
    }

    public static /* bridge */ /* synthetic */ Object v() {
        return r;
    }

    public static /* bridge */ /* synthetic */ Map w(ny1 ny1Var) {
        return ny1Var.j;
    }

    public static /* bridge */ /* synthetic */ Set x(ny1 ny1Var) {
        return ny1Var.l;
    }

    public static /* bridge */ /* synthetic */ void y(ny1 ny1Var, boolean z) {
        ny1Var.b = true;
    }

    public final void A(ty2 ty2Var, int i, long j, int i2) {
        this.n.sendMessage(this.n.obtainMessage(18, new vs5(ty2Var, i, j, i2)));
    }

    public final void B(hi0 hi0Var, int i) {
        if (e(hi0Var, i)) {
            return;
        }
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(5, i, 0, hi0Var));
    }

    public final void C() {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void D(jy1 jy1Var) {
        Handler handler = this.n;
        handler.sendMessage(handler.obtainMessage(7, jy1Var));
    }

    public final void a(sr5 sr5Var) {
        synchronized (r) {
            try {
                if (this.k != sr5Var) {
                    this.k = sr5Var;
                    this.l.clear();
                }
                this.l.addAll(sr5Var.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(sr5 sr5Var) {
        synchronized (r) {
            try {
                if (this.k == sr5Var) {
                    this.k = null;
                    this.l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        if (this.b) {
            return false;
        }
        a94 a94VarA = z84.b().a();
        if (a94VarA != null && !a94VarA.c()) {
            return false;
        }
        int iA = this.g.a(this.e, 203400000);
        return iA == -1 || iA == 0;
    }

    public final boolean e(hi0 hi0Var, int i) {
        return this.f.w(this.e, hi0Var, i);
    }

    public final gs5 g(jy1 jy1Var) {
        Map map = this.j;
        za zaVarH = jy1Var.h();
        gs5 gs5Var = (gs5) map.get(zaVarH);
        if (gs5Var == null) {
            gs5Var = new gs5(this, jy1Var);
            this.j.put(zaVarH, gs5Var);
        }
        if (gs5Var.c()) {
            this.m.add(zaVarH);
        }
        gs5Var.D();
        return gs5Var;
    }

    public final xw4 h() {
        xw4 xw4Var = this.d;
        if (xw4Var != null) {
            return xw4Var;
        }
        xw4 xw4VarA = ww4.a(this.e);
        this.d = xw4VarA;
        return xw4VarA;
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x01be  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f9  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01be, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01f9, please report this as an issue */
    @Override // android.os.Handler$Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        gs5 gs5Var = null;
        switch (i) {
            case 1:
                this.a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.n.removeMessages(12);
                for (za zaVar : this.j.keySet()) {
                    Handler handler = this.n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, zaVar), this.a);
                }
                return true;
            case 2:
                ch5.a(message.obj);
                throw null;
            case 3:
                for (gs5 gs5Var2 : this.j.values()) {
                    gs5Var2.C();
                    gs5Var2.D();
                }
                return true;
            case 4:
            case 8:
            case 13:
                ws5 ws5Var = (ws5) message.obj;
                gs5 gs5VarG = (gs5) this.j.get(ws5Var.c.h());
                if (gs5VarG == null) {
                    gs5VarG = g(ws5Var.c);
                }
                if (!gs5VarG.c() || this.i.get() == ws5Var.b) {
                    gs5VarG.E(ws5Var.a);
                } else {
                    ws5Var.a.a(p);
                    gs5VarG.J();
                }
                return true;
            case 5:
                int i2 = message.arg1;
                hi0 hi0Var = (hi0) message.obj;
                for (gs5 gs5Var3 : this.j.values()) {
                    if (gs5Var3.r() == i2) {
                        gs5Var = gs5Var3;
                        if (gs5Var != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                        } else if (hi0Var.a() == 13) {
                            gs5.x(gs5Var, new Status(17, "Error resolution was canceled by the user, original error message: " + this.f.e(hi0Var.a()) + ": " + hi0Var.b()));
                        } else {
                            gs5.x(gs5Var, f(gs5.v(gs5Var), hi0Var));
                        }
                        return true;
                    }
                }
                if (gs5Var != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i2 + " while trying to fail enqueued calls.", new Exception());
                } else if (hi0Var.a() == 13) {
                    gs5.x(gs5Var, new Status(17, "Error resolution was canceled by the user, original error message: " + this.f.e(hi0Var.a()) + ": " + hi0Var.b()));
                } else {
                    gs5.x(gs5Var, f(gs5.v(gs5Var), hi0Var));
                }
                return true;
            case 6:
                if (this.e.getApplicationContext() instanceof Application) {
                    jm.c((Application) this.e.getApplicationContext());
                    jm.b().a(new bs5(this));
                    if (!jm.b().e(true)) {
                        this.a = 300000L;
                    }
                }
                return true;
            case 7:
                g((jy1) message.obj);
                return true;
            case 9:
                if (this.j.containsKey(message.obj)) {
                    ((gs5) this.j.get(message.obj)).I();
                }
                return true;
            case 10:
                Iterator it = this.m.iterator();
                while (it.hasNext()) {
                    gs5 gs5Var4 = (gs5) this.j.remove((za) it.next());
                    if (gs5Var4 != null) {
                        gs5Var4.J();
                    }
                }
                this.m.clear();
                return true;
            case 11:
                if (this.j.containsKey(message.obj)) {
                    ((gs5) this.j.get(message.obj)).K();
                }
                return true;
            case 12:
                if (this.j.containsKey(message.obj)) {
                    ((gs5) this.j.get(message.obj)).d();
                }
                return true;
            case 14:
                ch5.a(message.obj);
                throw null;
            case 15:
                is5 is5Var = (is5) message.obj;
                if (this.j.containsKey(is5.b(is5Var))) {
                    gs5.A((gs5) this.j.get(is5.b(is5Var)), is5Var);
                }
                return true;
            case 16:
                is5 is5Var2 = (is5) message.obj;
                if (this.j.containsKey(is5.b(is5Var2))) {
                    gs5.B((gs5) this.j.get(is5.b(is5Var2)), is5Var2);
                }
                return true;
            case 17:
                i();
                return true;
            case 18:
                vs5 vs5Var = (vs5) message.obj;
                if (vs5Var.c == 0) {
                    h().a(new vw4(vs5Var.b, Arrays.asList(vs5Var.a)));
                } else {
                    vw4 vw4Var = this.c;
                    if (vw4Var != null) {
                        List listB = vw4Var.b();
                        if (vw4Var.a() != vs5Var.b || (listB != null && listB.size() >= vs5Var.d)) {
                            this.n.removeMessages(17);
                            i();
                        } else {
                            this.c.c(vs5Var.a);
                        }
                    }
                    if (this.c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(vs5Var.a);
                        this.c = new vw4(vs5Var.b, arrayList);
                        Handler handler2 = this.n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), vs5Var.c);
                    }
                }
                return true;
            case 19:
                this.b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i);
                return false;
        }
    }

    public final void i() {
        vw4 vw4Var = this.c;
        if (vw4Var != null) {
            if (vw4Var.a() > 0 || d()) {
                h().a(vw4Var);
            }
            this.c = null;
        }
    }

    public final void j(mw4 mw4Var, int i, jy1 jy1Var) {
        us5 us5VarB;
        if (i == 0 || (us5VarB = us5.b(this, i, jy1Var.h())) == null) {
            return;
        }
        kw4 kw4VarA = mw4Var.a();
        Handler handler = this.n;
        handler.getClass();
        kw4VarA.c(new as5(handler), us5VarB);
    }

    public final int k() {
        return this.h.getAndIncrement();
    }

    public final gs5 s(za zaVar) {
        return (gs5) this.j.get(zaVar);
    }

    public final void z(jy1 jy1Var, int i, lw4 lw4Var, mw4 mw4Var, sm4 sm4Var) {
        j(mw4Var, lw4Var.d(), jy1Var);
        this.n.sendMessage(this.n.obtainMessage(4, new ws5(new wt5(i, lw4Var, mw4Var, sm4Var), this.i.get(), jy1Var)));
    }
}

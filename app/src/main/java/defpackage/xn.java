package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import com.huawei.hms.api.HuaweiApiClientImpl;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class xn {
    public int a;
    public long b;
    public long c;
    public int d;
    public long e;
    public tc7 g;
    public final Context h;
    public final Looper i;
    public final hy1 j;
    public final ly1 k;
    public final Handler l;
    public f52 o;
    public xn$c p;
    public IInterface q;
    public eb6 s;
    public final xn$a u;
    public final xn$b v;
    public final int w;
    public final String x;
    public volatile String y;
    public static final uh1[] E = new uh1[0];
    public static final String[] D = {"service_esmobile", "service_googleme"};
    public volatile String f = null;
    public final Object m = new Object();
    public final Object n = new Object();
    public final ArrayList r = new ArrayList();
    public int t = 1;
    public hi0 z = null;
    public boolean A = false;
    public volatile ut6 B = null;
    public AtomicInteger C = new AtomicInteger(0);

    public xn(Context context, Looper looper, hy1 hy1Var, ly1 ly1Var, int i, xn$a xn_a, xn$b xn_b, String str) {
        ew3.l(context, "Context must not be null");
        this.h = context;
        ew3.l(looper, "Looper must not be null");
        this.i = looper;
        ew3.l(hy1Var, "Supervisor must not be null");
        this.j = hy1Var;
        ew3.l(ly1Var, "API availability must not be null");
        this.k = ly1Var;
        this.l = new a16(this, looper);
        this.w = i;
        this.u = xn_a;
        this.v = xn_b;
        this.x = str;
    }

    public static /* bridge */ /* synthetic */ hi0 O(xn xnVar) {
        return xnVar.z;
    }

    public static /* bridge */ /* synthetic */ xn$a P(xn xnVar) {
        return xnVar.u;
    }

    public static /* bridge */ /* synthetic */ xn$b Q(xn xnVar) {
        return xnVar.v;
    }

    public static /* bridge */ /* synthetic */ Object R(xn xnVar) {
        return xnVar.n;
    }

    public static /* bridge */ /* synthetic */ ArrayList T(xn xnVar) {
        return xnVar.r;
    }

    public static /* bridge */ /* synthetic */ void U(xn xnVar, hi0 hi0Var) {
        xnVar.z = hi0Var;
    }

    public static /* bridge */ /* synthetic */ void V(xn xnVar, f52 f52Var) {
        xnVar.o = f52Var;
    }

    public static /* bridge */ /* synthetic */ void W(xn xnVar, int i, IInterface iInterface) {
        xnVar.d0(i, null);
    }

    public static /* bridge */ /* synthetic */ void X(xn xnVar, ut6 ut6Var) {
        xnVar.B = ut6Var;
        if (xnVar.N()) {
            ji0 ji0Var = ut6Var.d;
            z84.b().c(ji0Var == null ? null : ji0Var.f());
        }
    }

    public static /* bridge */ /* synthetic */ void Y(xn xnVar, int i) {
        int i2;
        int i3;
        synchronized (xnVar.m) {
            i2 = xnVar.t;
        }
        if (i2 == 3) {
            xnVar.A = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = xnVar.l;
        handler.sendMessage(handler.obtainMessage(i3, xnVar.C.get(), 16));
    }

    public static /* bridge */ /* synthetic */ boolean a0(xn xnVar) {
        return xnVar.A;
    }

    public static /* bridge */ /* synthetic */ boolean b0(xn xnVar, int i, int i2, IInterface iInterface) {
        synchronized (xnVar.m) {
            try {
                if (xnVar.t != i) {
                    return false;
                }
                xnVar.d0(i2, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static /* bridge */ /* synthetic */ boolean c0(xn xnVar) {
        if (xnVar.A || TextUtils.isEmpty(xnVar.A()) || TextUtils.isEmpty(xnVar.x())) {
            return false;
        }
        try {
            Class.forName(xnVar.A());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public abstract String A();

    public abstract String B();

    public String C() {
        return "com.google.android.gms";
    }

    public ji0 D() {
        ut6 ut6Var = this.B;
        if (ut6Var == null) {
            return null;
        }
        return ut6Var.d;
    }

    public boolean E() {
        return k() >= 211700000;
    }

    public boolean F() {
        return this.B != null;
    }

    public void G(IInterface iInterface) {
        this.c = System.currentTimeMillis();
    }

    public void H(hi0 hi0Var) {
        this.d = hi0Var.a();
        this.e = System.currentTimeMillis();
    }

    public void I(int i) {
        this.a = i;
        this.b = System.currentTimeMillis();
    }

    public void J(int i, IBinder iBinder, Bundle bundle, int i2) {
        this.l.sendMessage(this.l.obtainMessage(1, i2, -1, new ed6(this, i, iBinder, bundle)));
    }

    public boolean K() {
        return false;
    }

    public void L(String str) {
        this.y = str;
    }

    public void M(int i) {
        this.l.sendMessage(this.l.obtainMessage(6, this.C.get(), i));
    }

    public boolean N() {
        return false;
    }

    public final String S() {
        String str = this.x;
        return str == null ? this.h.getClass().getName() : str;
    }

    public final void Z(int i, Bundle bundle, int i2) {
        this.l.sendMessage(this.l.obtainMessage(7, i2, -1, new mg6(this, i, null)));
    }

    public void a(String str) {
        this.f = str;
        disconnect();
    }

    public String b() {
        tc7 tc7Var;
        if (isConnected() && (tc7Var = this.g) != null) {
            return tc7Var.a();
        }
        tl5.a("Failed to connect when checking package");
        return null;
    }

    public boolean d() {
        return true;
    }

    public final void d0(int i, IInterface iInterface) {
        tc7 tc7Var;
        ew3.a((i == 4) == (iInterface != null));
        synchronized (this.m) {
            try {
                this.t = i;
                this.q = iInterface;
                if (i == 1) {
                    eb6 eb6Var = this.s;
                    if (eb6Var != null) {
                        hy1 hy1Var = this.j;
                        String strB = this.g.b();
                        ew3.k(strB);
                        hy1Var.d(strB, this.g.a(), 4225, eb6Var, S(), this.g.c());
                        this.s = null;
                    }
                } else if (i == 2 || i == 3) {
                    eb6 eb6Var2 = this.s;
                    if (eb6Var2 != null && (tc7Var = this.g) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + tc7Var.b() + " on " + tc7Var.a());
                        hy1 hy1Var2 = this.j;
                        String strB2 = this.g.b();
                        ew3.k(strB2);
                        hy1Var2.d(strB2, this.g.a(), 4225, eb6Var2, S(), this.g.c());
                        this.C.incrementAndGet();
                    }
                    eb6 eb6Var3 = new eb6(this, this.C.get());
                    this.s = eb6Var3;
                    tc7 tc7Var2 = (this.t != 3 || x() == null) ? new tc7(C(), B(), false, 4225, E()) : new tc7(u().getPackageName(), x(), true, 4225, false);
                    this.g = tc7Var2;
                    if (tc7Var2.c() && k() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.g.b())));
                    }
                    hy1 hy1Var3 = this.j;
                    String strB3 = this.g.b();
                    ew3.k(strB3);
                    if (!hy1Var3.e(new q27(strB3, this.g.a(), 4225, this.g.c()), eb6Var3, S(), s())) {
                        Log.w("GmsClient", "unable to connect to service: " + this.g.b() + " on " + this.g.a());
                        Z(16, null, this.C.get());
                    }
                } else if (i == 4) {
                    ew3.k(iInterface);
                    G(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void disconnect() {
        this.C.incrementAndGet();
        synchronized (this.r) {
            try {
                int size = this.r.size();
                int i = 0;
                while (true) {
                    ArrayList arrayList = this.r;
                    if (i < size) {
                        ((j46) arrayList.get(i)).d();
                        i++;
                    } else {
                        arrayList.clear();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.n) {
            this.o = null;
        }
        d0(1, null);
    }

    public void e(xn$e xn_e) {
        xn_e.a();
    }

    public boolean f() {
        return false;
    }

    public void h(c52 c52Var, Set set) {
        Bundle bundleW = w();
        String str = this.y;
        int i = ly1.a;
        Scope[] scopeArr = hx1.o;
        Bundle bundle = new Bundle();
        int i2 = this.w;
        uh1[] uh1VarArr = hx1.p;
        hx1 hx1Var = new hx1(6, i2, i, null, null, scopeArr, bundle, null, uh1VarArr, uh1VarArr, true, 0, false, str);
        hx1Var.d = this.h.getPackageName();
        hx1Var.g = bundleW;
        if (set != null) {
            hx1Var.f = (Scope[]) set.toArray(new Scope[0]);
        }
        if (f()) {
            Account accountQ = q();
            if (accountQ == null) {
                accountQ = new Account(HuaweiApiClientImpl.DEFAULT_ACCOUNT, "com.google");
            }
            hx1Var.h = accountQ;
            if (c52Var != null) {
                hx1Var.e = c52Var.asBinder();
            }
        } else if (K()) {
            hx1Var.h = q();
        }
        hx1Var.i = E;
        hx1Var.j = r();
        if (N()) {
            hx1Var.m = true;
        }
        try {
            try {
                synchronized (this.n) {
                    try {
                        f52 f52Var = this.o;
                        if (f52Var != null) {
                            f52Var.h(new s76(this, this.C.get()), hx1Var);
                        } else {
                            Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } catch (RemoteException | RuntimeException e) {
                Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
                J(8, null, null, this.C.get());
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            M(3);
        } catch (SecurityException e3) {
            throw e3;
        }
    }

    public boolean isConnected() {
        boolean z;
        synchronized (this.m) {
            z = this.t == 4;
        }
        return z;
    }

    public boolean isConnecting() {
        boolean z;
        synchronized (this.m) {
            int i = this.t;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    public void j(xn$c xn_c) {
        ew3.l(xn_c, "Connection progress callbacks cannot be null.");
        this.p = xn_c;
        d0(2, null);
    }

    public abstract int k();

    public final uh1[] l() {
        ut6 ut6Var = this.B;
        if (ut6Var == null) {
            return null;
        }
        return ut6Var.b;
    }

    public String m() {
        return this.f;
    }

    public final void n() {
        if (isConnected()) {
            return;
        }
        uk5.a("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    public abstract IInterface o(IBinder iBinder);

    public boolean p() {
        return false;
    }

    public abstract Account q();

    public uh1[] r() {
        return E;
    }

    public abstract Executor s();

    public Bundle t() {
        return null;
    }

    public final Context u() {
        return this.h;
    }

    public int v() {
        return this.w;
    }

    public Bundle w() {
        return new Bundle();
    }

    public String x() {
        return null;
    }

    public abstract Set y();

    public final IInterface z() {
        IInterface iInterface;
        synchronized (this.m) {
            try {
                if (this.t == 5) {
                    throw new DeadObjectException();
                }
                n();
                iInterface = this.q;
                ew3.l(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }
}

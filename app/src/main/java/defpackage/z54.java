package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Handler$Callback;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bumptech.glide.a;
import com.bumptech.glide.b$d;
import com.bumptech.glide.d;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class z54 implements Handler$Callback {
    public static final z54$b k = new z54$a();
    public volatile x54 a;
    public final Handler d;
    public final z54$b e;
    public final qu1 i;
    public final xk2 j;
    public final Map b = new HashMap();
    public final Map c = new HashMap();
    public final nd f = new nd();
    public final nd g = new nd();
    public final Bundle h = new Bundle();

    public z54(z54$b z54_b, d dVar) {
        z54_b = z54_b == null ? k : z54_b;
        this.e = z54_b;
        this.d = new Handler(Looper.getMainLooper(), this);
        this.j = new xk2(z54_b);
        this.i = b(dVar);
    }

    public static void a(Activity activity) {
        if (activity.isDestroyed()) {
            xm5.a("You cannot start a load for a destroyed activity");
        }
    }

    public static qu1 b(d dVar) {
        if (oz1.h && oz1.g) {
            return dVar.a(b$d.class) ? new tp1() : new up1();
        }
        return new r21();
    }

    public static Activity c(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static boolean n(Context context) {
        Activity activityC = c(context);
        return activityC == null || !activityC.isFinishing();
    }

    public final x54 d(Context context, FragmentManager fragmentManager, Fragment fragment, boolean z) {
        y54 y54VarK = k(fragmentManager, fragment);
        x54 x54VarE = y54VarK.e();
        if (x54VarE != null) {
            return x54VarE;
        }
        x54 x54VarA = this.e.a(a.c(context), y54VarK.c(), y54VarK.f(), context);
        if (z) {
            x54VarA.onStart();
        }
        y54VarK.k(x54VarA);
        return x54VarA;
    }

    public x54 e(ws1 ws1Var) {
        cw3.e(ws1Var.v(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (b85.q()) {
            return h(ws1Var.v().getApplicationContext());
        }
        if (ws1Var.m() != null) {
            this.i.a(ws1Var.m());
        }
        qt1 qt1VarU = ws1Var.u();
        Context contextV = ws1Var.v();
        return this.j.b(contextV, a.c(contextV.getApplicationContext()), ws1Var.getLifecycle(), qt1VarU, ws1Var.l0());
    }

    public x54 f(bt1 bt1Var) {
        if (b85.q()) {
            return h(bt1Var.getApplicationContext());
        }
        a(bt1Var);
        this.i.a(bt1Var);
        boolean zN = n(bt1Var);
        return this.j.b(bt1Var, a.c(bt1Var.getApplicationContext()), bt1Var.getLifecycle(), bt1Var.c0(), zN);
    }

    public x54 g(Activity activity) {
        if (b85.q()) {
            return h(activity.getApplicationContext());
        }
        if (activity instanceof bt1) {
            return f((bt1) activity);
        }
        a(activity);
        this.i.a(activity);
        return d(activity, activity.getFragmentManager(), null, n(activity));
    }

    public x54 h(Context context) {
        if (context == null) {
            xm5.a("You cannot start a load on a null Context");
            return null;
        }
        if (b85.r() && !(context instanceof Application)) {
            if (context instanceof bt1) {
                return f((bt1) context);
            }
            if (context instanceof Activity) {
                return g((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return h(contextWrapper.getBaseContext());
                }
            }
        }
        return i(context);
    }

    @Override // android.os.Handler$Callback
    public boolean handleMessage(Message message) {
        qt1 qt1Var;
        qt1 qt1Var2;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = message.arg1 == 1;
        int i = message.what;
        Object objRemove = null;
        if (i != 1) {
            if (i != 2) {
                z = false;
            } else {
                qt1 qt1Var3 = (qt1) message.obj;
                if (p(qt1Var3, z3)) {
                    objRemove = this.c.remove(qt1Var3);
                    qt1Var = qt1Var3;
                    z2 = true;
                    qt1Var2 = qt1Var;
                }
                z2 = true;
                z = false;
            }
            qt1Var2 = null;
        } else {
            FragmentManager fragmentManager = (FragmentManager) message.obj;
            if (o(fragmentManager, z3)) {
                objRemove = this.b.remove(fragmentManager);
                qt1Var = fragmentManager;
                z2 = true;
                qt1Var2 = qt1Var;
            }
            z2 = true;
            z = false;
            qt1Var2 = null;
        }
        if (Log.isLoggable("RMRetriever", 5) && z && objRemove == null) {
            Log.w("RMRetriever", "Failed to remove expected request manager fragment, manager: " + qt1Var2);
        }
        return z2;
    }

    public final x54 i(Context context) {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        this.a = this.e.a(a.c(context.getApplicationContext()), new cd(), new v71(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    public y54 j(Activity activity) {
        return k(activity.getFragmentManager(), null);
    }

    public final y54 k(FragmentManager fragmentManager, Fragment fragment) {
        y54 y54Var = (y54) this.b.get(fragmentManager);
        if (y54Var != null) {
            return y54Var;
        }
        y54 y54Var2 = (y54) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (y54Var2 != null) {
            return y54Var2;
        }
        y54 y54Var3 = new y54();
        y54Var3.j(fragment);
        this.b.put(fragmentManager, y54Var3);
        fragmentManager.beginTransaction().add(y54Var3, "com.bumptech.glide.manager").commitAllowingStateLoss();
        this.d.obtainMessage(1, fragmentManager).sendToTarget();
        return y54Var3;
    }

    public wr4 l(qt1 qt1Var) {
        return m(qt1Var, null);
    }

    public final wr4 m(qt1 qt1Var, ws1 ws1Var) {
        wr4 wr4Var = (wr4) this.c.get(qt1Var);
        if (wr4Var != null) {
            return wr4Var;
        }
        wr4 wr4Var2 = (wr4) qt1Var.f0("com.bumptech.glide.manager");
        if (wr4Var2 != null) {
            return wr4Var2;
        }
        wr4 wr4Var3 = new wr4();
        wr4Var3.X1(ws1Var);
        this.c.put(qt1Var, wr4Var3);
        qt1Var.m().d(wr4Var3, "com.bumptech.glide.manager").h();
        this.d.obtainMessage(2, qt1Var).sendToTarget();
        return wr4Var3;
    }

    public final boolean o(FragmentManager fragmentManager, boolean z) {
        y54 y54Var = (y54) this.b.get(fragmentManager);
        y54 y54Var2 = (y54) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (y54Var2 == y54Var) {
            return true;
        }
        if (y54Var2 != null && y54Var2.e() != null) {
            u33.a("We've added two fragments with requests! Old: ", y54Var2, " New: ", y54Var);
            return false;
        }
        if (z || fragmentManager.isDestroyed()) {
            if (Log.isLoggable("RMRetriever", 5)) {
                if (fragmentManager.isDestroyed()) {
                    Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added");
                } else {
                    Log.w("RMRetriever", "Tried adding Fragment twice and failed twice, giving up!");
                }
            }
            y54Var.c().c();
            return true;
        }
        FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(y54Var, "com.bumptech.glide.manager");
        if (y54Var2 != null) {
            fragmentTransactionAdd.remove(y54Var2);
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
        this.d.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
        Log.isLoggable("RMRetriever", 3);
        return false;
    }

    public final boolean p(qt1 qt1Var, boolean z) {
        wr4 wr4Var = (wr4) this.c.get(qt1Var);
        wr4 wr4Var2 = (wr4) qt1Var.f0("com.bumptech.glide.manager");
        if (wr4Var2 == wr4Var) {
            return true;
        }
        if (wr4Var2 != null && wr4Var2.S1() != null) {
            u33.a("We've added two fragments with requests! Old: ", wr4Var2, " New: ", wr4Var);
            return false;
        }
        if (z || qt1Var.F0()) {
            if (qt1Var.F0()) {
                if (Log.isLoggable("RMRetriever", 5)) {
                    Log.w("RMRetriever", "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                }
            } else if (Log.isLoggable("RMRetriever", 6)) {
                Log.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
            }
            wr4Var.Q1().c();
            return true;
        }
        du1 du1VarD = qt1Var.m().d(wr4Var, "com.bumptech.glide.manager");
        if (wr4Var2 != null) {
            du1VarD.o(wr4Var2);
        }
        du1VarD.j();
        this.d.obtainMessage(2, 1, 0, qt1Var).sendToTarget();
        Log.isLoggable("RMRetriever", 3);
        return false;
    }
}

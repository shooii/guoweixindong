package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup$LayoutParams;
import android.window.OnBackInvokedDispatcher;
import java.lang.ref.WeakReference;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class nb {
    public static ad$a a = new ad$a(new ad$b());
    public static int b = -100;
    public static xm2 c = null;
    public static xm2 d = null;
    public static Boolean e = null;
    public static boolean f = false;
    public static final ud g = new ud();
    public static final Object h = new Object();
    public static final Object i = new Object();

    public static void F(nb nbVar) {
        synchronized (h) {
            G(nbVar);
        }
    }

    public static void G(nb nbVar) {
        synchronized (h) {
            try {
                Iterator it = g.iterator();
                while (it.hasNext()) {
                    nb nbVar2 = (nb) ((WeakReference) it.next()).get();
                    if (nbVar2 == nbVar || nbVar2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void L(int i2) {
        if ((i2 == -1 || i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3) && b != i2) {
            b = i2;
            g();
        }
    }

    public static void P(Context context) {
        if (w(context)) {
            if (bu.b()) {
                if (f) {
                    return;
                }
                a.execute(new mb(context));
                return;
            }
            synchronized (i) {
                try {
                    xm2 xm2Var = c;
                    if (xm2Var == null) {
                        xm2 xm2VarB = d;
                        if (xm2VarB == null) {
                            xm2VarB = xm2.b(ad.b(context));
                            d = xm2VarB;
                        }
                        if (xm2VarB.e()) {
                        } else {
                            c = d;
                        }
                    } else if (!xm2Var.equals(d)) {
                        xm2 xm2Var2 = c;
                        d = xm2Var2;
                        ad.a(context, xm2Var2.g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static /* synthetic */ void c(Context context) {
        ad.c(context);
        f = true;
    }

    public static void d(nb nbVar) {
        synchronized (h) {
            G(nbVar);
            g.add(new WeakReference(nbVar));
        }
    }

    public static void g() {
        synchronized (h) {
            try {
                Iterator it = g.iterator();
                while (it.hasNext()) {
                    nb nbVar = (nb) ((WeakReference) it.next()).get();
                    if (nbVar != null) {
                        nbVar.f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static nb j(Activity activity, hb hbVar) {
        return new ob(activity, hbVar);
    }

    public static nb k(Dialog dialog, hb hbVar) {
        return new ob(dialog, hbVar);
    }

    public static xm2 m() {
        if (bu.b()) {
            Object objQ = q();
            if (objQ != null) {
                return xm2.i(nb$b.a(objQ));
            }
        } else {
            xm2 xm2Var = c;
            if (xm2Var != null) {
                return xm2Var;
            }
        }
        return xm2.d();
    }

    public static int o() {
        return b;
    }

    public static Object q() {
        Context contextN;
        Iterator it = g.iterator();
        while (it.hasNext()) {
            nb nbVar = (nb) ((WeakReference) it.next()).get();
            if (nbVar != null && (contextN = nbVar.n()) != null) {
                return contextN.getSystemService("locale");
            }
        }
        return null;
    }

    public static xm2 s() {
        return c;
    }

    public static boolean w(Context context) {
        if (e == null) {
            try {
                Bundle bundle = yc.a(context).metaData;
                if (bundle != null) {
                    e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager$NameNotFoundException unused) {
                e = Boolean.FALSE;
            }
        }
        return e.booleanValue();
    }

    public abstract void A(Bundle bundle);

    public abstract void B();

    public abstract void C(Bundle bundle);

    public abstract void D();

    public abstract void E();

    public abstract boolean H(int i2);

    public abstract void I(int i2);

    public abstract void J(View view);

    public abstract void K(View view, ViewGroup$LayoutParams viewGroup$LayoutParams);

    public abstract void N(int i2);

    public abstract void O(CharSequence charSequence);

    public abstract void e(View view, ViewGroup$LayoutParams viewGroup$LayoutParams);

    public abstract boolean f();

    public Context i(Context context) {
        h(context);
        return context;
    }

    public abstract View l(int i2);

    public abstract Context n();

    public abstract int p();

    public abstract MenuInflater r();

    public abstract l2 t();

    public abstract void u();

    public abstract void v();

    public abstract void x(Configuration configuration);

    public abstract void y(Bundle bundle);

    public abstract void z();

    public void M(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    public void h(Context context) {
    }
}

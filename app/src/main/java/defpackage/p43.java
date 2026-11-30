package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build$VERSION;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p43 {
    public static p43 f;
    public final Executor a;
    public final CopyOnWriteArrayList b;
    public final Object c;
    public int d;
    public boolean e;

    public p43(Context context) {
        Executor executorA = km.a();
        this.a = executorA;
        this.b = new CopyOnWriteArrayList();
        this.c = new Object();
        this.d = 0;
        executorA.execute(new o43(this, context));
    }

    public static /* synthetic */ void a(p43 p43Var, Context context) {
        p43Var.j(context);
    }

    public static /* synthetic */ Executor b(p43 p43Var) {
        return p43Var.a;
    }

    public static /* synthetic */ void c(p43 p43Var, Context context) {
        p43Var.i(context);
    }

    public static /* synthetic */ void d(p43 p43Var, int i) {
        p43Var.m(i);
    }

    public static synchronized p43 e(Context context) {
        p43 p43Var;
        p43Var = f;
        if (p43Var == null) {
            p43Var = new p43(context);
            f = p43Var;
        }
        return p43Var;
    }

    public static int f(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
                return 3;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
            case 17:
                return 4;
            case 13:
                return 5;
            case 16:
            case 19:
            default:
                return 6;
            case 18:
                return 2;
            case 20:
                return 9;
        }
    }

    public static int h(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        int i = 0;
        if (connectivityManager == null) {
            return 0;
        }
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            i = 1;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 2;
                    }
                    if (type != 4 && type != 5) {
                        if (type != 6) {
                            return type != 9 ? 8 : 7;
                        }
                        return 5;
                    }
                }
                return f(activeNetworkInfo);
            }
        } catch (SecurityException unused) {
        }
        return i;
    }

    public int g() {
        int i;
        synchronized (this.c) {
            i = this.d;
        }
        return i;
    }

    public final void i(Context context) {
        int iH = h(context);
        if (Build$VERSION.SDK_INT < 31 || iH != 5) {
            m(iH);
        } else {
            p43$b.a(context, this);
        }
    }

    public final void j(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new p43$e(this, null), intentFilter);
    }

    public void k(p43$c p43_c, Executor executor) {
        boolean z;
        l();
        p43$d p43_d = new p43$d(this, p43_c, executor);
        synchronized (this.c) {
            this.b.add(p43_d);
            z = this.e;
        }
        if (z) {
            p43_d.b();
        }
    }

    public final void l() {
        for (p43$d p43_d : this.b) {
            if (p43_d.c()) {
                this.b.remove(p43_d);
            }
        }
    }

    public final void m(int i) {
        l();
        synchronized (this.c) {
            try {
                if (this.e && this.d == i) {
                    return;
                }
                this.e = true;
                this.d = i;
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    ((p43$d) it.next()).b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

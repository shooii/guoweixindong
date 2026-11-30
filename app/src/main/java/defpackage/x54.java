package defpackage;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.a;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x54 implements ComponentCallbacks2, sk2 {
    public static final f64 l = (f64) f64.m0(Bitmap.class).M();
    public static final f64 m = (f64) f64.m0(lx1.class).M();
    public static final f64 n = (f64) ((f64) f64.n0(g21.c).W(mx3.LOW)).e0(true);
    public final a a;
    public final Context b;
    public final hk2 c;
    public final h64 d;
    public final a64 e;
    public final iw4 f;
    public final Runnable g;
    public final li0 h;
    public final CopyOnWriteArrayList i;
    public f64 j;
    public boolean k;

    public x54(a aVar, hk2 hk2Var, a64 a64Var, h64 h64Var, mi0 mi0Var, Context context) {
        this.f = new iw4();
        x54$a x54_a = new x54$a(this);
        this.g = x54_a;
        this.a = aVar;
        this.c = hk2Var;
        this.e = a64Var;
        this.d = h64Var;
        this.b = context;
        li0 li0VarA = mi0Var.a(context.getApplicationContext(), new x54$b(this, h64Var));
        this.h = li0VarA;
        aVar.o(this);
        if (b85.q()) {
            b85.u(x54_a);
        } else {
            hk2Var.a(this);
        }
        hk2Var.a(li0VarA);
        this.i = new CopyOnWriteArrayList(aVar.i().c());
        x(aVar.i().d());
    }

    public final void A(dw4 dw4Var) {
        boolean z = z(dw4Var);
        q54 request = dw4Var.getRequest();
        if (z || this.a.p(dw4Var) || request == null) {
            return;
        }
        dw4Var.e(null);
        request.clear();
    }

    public r54 h(Class cls) {
        return new r54(this.a, this, cls, this.b);
    }

    public r54 i() {
        return h(Bitmap.class).n0(l);
    }

    public r54 j() {
        return h(Drawable.class);
    }

    public r54 k() {
        return h(lx1.class).n0(m);
    }

    public void l(dw4 dw4Var) {
        if (dw4Var == null) {
            return;
        }
        A(dw4Var);
    }

    public List m() {
        return this.i;
    }

    public synchronized f64 n() {
        return this.j;
    }

    public f35 o(Class cls) {
        return this.a.i().e(cls);
    }

    @Override // defpackage.sk2
    public synchronized void onDestroy() {
        try {
            this.f.onDestroy();
            Iterator it = this.f.i().iterator();
            while (it.hasNext()) {
                l((dw4) it.next());
            }
            this.f.h();
            this.d.b();
            this.c.b(this);
            this.c.b(this.h);
            b85.v(this.g);
            this.a.s(this);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.sk2
    public synchronized void onStart() {
        w();
        this.f.onStart();
    }

    @Override // defpackage.sk2
    public synchronized void onStop() {
        v();
        this.f.onStop();
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i) {
        if (i == 60 && this.k) {
            u();
        }
    }

    public r54 p(Bitmap bitmap) {
        return j().A0(bitmap);
    }

    public r54 q(File file) {
        return j().B0(file);
    }

    public r54 r(Integer num) {
        return j().C0(num);
    }

    public r54 s(String str) {
        return j().E0(str);
    }

    public synchronized void t() {
        this.d.c();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.d + ", treeNode=" + this.e + "}";
    }

    public synchronized void u() {
        t();
        Iterator it = this.e.a().iterator();
        while (it.hasNext()) {
            ((x54) it.next()).t();
        }
    }

    public synchronized void v() {
        this.d.d();
    }

    public synchronized void w() {
        this.d.f();
    }

    public synchronized void x(f64 f64Var) {
        this.j = (f64) ((f64) f64Var.d()).b();
    }

    public synchronized void y(dw4 dw4Var, q54 q54Var) {
        this.f.j(dw4Var);
        this.d.g(q54Var);
    }

    public synchronized boolean z(dw4 dw4Var) {
        q54 request = dw4Var.getRequest();
        if (request == null) {
            return true;
        }
        if (!this.d.a(request)) {
            return false;
        }
        this.f.k(dw4Var);
        dw4Var.e(null);
        return true;
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    public x54(a aVar, hk2 hk2Var, a64 a64Var, Context context) {
        this(aVar, hk2Var, a64Var, new h64(), aVar.g(), context);
    }
}

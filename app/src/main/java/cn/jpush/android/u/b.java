package cn.jpush.android.u;

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class b {
    protected b$a a;
    protected cn.jpush.android.d.d b;
    protected cn.jpush.android.t.a c;
    protected Context d;
    protected int e;
    private cn.jpush.android.s.c f;

    public b(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i) {
        this.c = aVar;
        this.b = dVar;
        this.d = context;
        this.e = i;
    }

    private void a(View view) {
        Point point = new Point(0, -p.a(this.d, 94));
        Point point2 = new Point(0, 0);
        long jF = (long) this.c.f();
        Logger.d("BaseInAppWrapper", "slideIntoView startPoint: " + point + ", endPoint: " + point2 + ", toShowTime: " + jF);
        cn.jpush.android.r.a.a(view, point, point2, jF, new b$1(this, view));
    }

    private void b(View view) {
        if (this.f == null) {
            this.f = new cn.jpush.android.s.c();
        }
        long jE = (long) (this.c.e() + this.c.f());
        Logger.d("BaseInAppWrapper", "configAutoDismiss autoTickTime: " + jE);
        this.f.a(new b$2(this, view), jE, 1000L);
    }

    private void c(View view) {
        view.setOnTouchListener(new cn.jpush.android.s.b(this, null, this.b.aH, new b$3(this)));
    }

    public abstract void c();

    public abstract void d();

    public abstract View e();

    public abstract boolean f();

    public abstract void g();

    public void h() {
        try {
            View viewE = e();
            cn.jpush.android.t.a aVarK = k();
            if (aVarK != null && viewE != null) {
                a(viewE);
                int i = this.e;
                if (10 != i && 11 != i && 40 != i) {
                    return;
                }
                c(viewE);
                b(viewE);
                return;
            }
            Logger.w("BaseInAppWrapper", "startViewAnimation param is null, view:" + viewE + "config:" + aVarK);
        } catch (Throwable th) {
            Logger.w("BaseInAppWrapper", "start in-app with animation error. " + th.getMessage());
        }
    }

    public void i() {
        cn.jpush.android.s.c cVar = this.f;
        if (cVar != null) {
            cVar.a();
        }
    }

    public cn.jpush.android.d.d j() {
        return this.b;
    }

    public cn.jpush.android.t.a k() {
        return this.c;
    }

    public static boolean c(int i) {
        return 10 == i || 11 == i;
    }

    public int b(int i) {
        return p.c(this.d, i);
    }

    public static b a(Context context, cn.jpush.android.t.a aVar, cn.jpush.android.d.d dVar, int i) {
        if (i == 10 || i == 11) {
            return new a(context, aVar, dVar, i);
        }
        if (i == 20 || i == 21) {
            return new d(context, aVar, dVar, i);
        }
        if (i == 30 || i == 31) {
            return new c(context, aVar, dVar, i);
        }
        if (i != 40) {
            return null;
        }
        return new f(context, aVar, dVar, i);
    }

    public int a(int i) {
        return p.b(this.d, i);
    }

    public void a(b$a b_a) {
        this.a = b_a;
    }
}

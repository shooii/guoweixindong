package defpackage;

import android.graphics.Rect;
import android.os.Build$VERSION;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh5$f extends gh5$k {
    public static boolean h = false;
    public static Method i;
    public static Class j;
    public static Field k;
    public static Field l;
    public final WindowInsets c;
    public s92[] d;
    public s92 e;
    public gh5 f;
    public s92 g;

    public gh5$f(gh5 gh5Var, gh5$f gh5_f) {
        this(gh5Var, new WindowInsets(gh5_f.c));
    }

    private s92 s(int i2, boolean z) {
        s92 s92VarA = s92.e;
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((i2 & i3) != 0) {
                s92VarA = s92.a(s92VarA, t(i3, z));
            }
        }
        return s92VarA;
    }

    private s92 u() {
        gh5 gh5Var = this.f;
        return gh5Var != null ? gh5Var.g() : s92.e;
    }

    private s92 v(View view) {
        if (Build$VERSION.SDK_INT >= 30) {
            zu.a("getVisibleInsets() should not be called on API >= 30. Use WindowInsets.isVisible() instead.");
            return null;
        }
        if (!h) {
            w();
        }
        Method method = i;
        if (method != null && j != null && k != null) {
            try {
                Object objInvoke = method.invoke(view, null);
                if (objInvoke == null) {
                    Log.w("WindowInsetsCompat", "Failed to get visible insets. getViewRootImpl() returned null from the provided view. This means that the view is either not attached or the method has been overridden", new NullPointerException());
                    return null;
                }
                Rect rect = (Rect) k.get(l.get(objInvoke));
                if (rect != null) {
                    return s92.c(rect);
                }
                return null;
            } catch (ReflectiveOperationException e) {
                Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
            }
        }
        return null;
    }

    private static void w() {
        try {
            i = View.class.getDeclaredMethod("getViewRootImpl", null);
            Class<?> cls = Class.forName("android.view.View$AttachInfo");
            j = cls;
            k = cls.getDeclaredField("mVisibleInsets");
            l = Class.forName("android.view.ViewRootImpl").getDeclaredField("mAttachInfo");
            k.setAccessible(true);
            l.setAccessible(true);
        } catch (ReflectiveOperationException e) {
            Log.e("WindowInsetsCompat", "Failed to get visible insets. (Reflection error). " + e.getMessage(), e);
        }
        h = true;
    }

    @Override // defpackage.gh5$k
    public void d(View view) {
        s92 s92VarV = v(view);
        if (s92VarV == null) {
            s92VarV = s92.e;
        }
        q(s92VarV);
    }

    @Override // defpackage.gh5$k
    public void e(gh5 gh5Var) {
        gh5Var.r(this.f);
        gh5Var.q(this.g);
    }

    @Override // defpackage.gh5$k
    public boolean equals(Object obj) {
        if (super.equals(obj)) {
            return Objects.equals(this.g, ((gh5$f) obj).g);
        }
        return false;
    }

    @Override // defpackage.gh5$k
    public s92 g(int i2) {
        return s(i2, false);
    }

    @Override // defpackage.gh5$k
    public final s92 k() {
        s92 s92Var = this.e;
        if (s92Var != null) {
            return s92Var;
        }
        s92 s92VarB = s92.b(this.c.getSystemWindowInsetLeft(), this.c.getSystemWindowInsetTop(), this.c.getSystemWindowInsetRight(), this.c.getSystemWindowInsetBottom());
        this.e = s92VarB;
        return s92VarB;
    }

    @Override // defpackage.gh5$k
    public gh5 m(int i2, int i3, int i4, int i5) {
        gh5$b gh5_b = new gh5$b(gh5.t(this.c));
        gh5_b.c(gh5.m(k(), i2, i3, i4, i5));
        gh5_b.b(gh5.m(i(), i2, i3, i4, i5));
        return gh5_b.a();
    }

    @Override // defpackage.gh5$k
    public boolean o() {
        return this.c.isRound();
    }

    @Override // defpackage.gh5$k
    public void p(s92[] s92VarArr) {
        this.d = s92VarArr;
    }

    @Override // defpackage.gh5$k
    public void q(s92 s92Var) {
        this.g = s92Var;
    }

    @Override // defpackage.gh5$k
    public void r(gh5 gh5Var) {
        this.f = gh5Var;
    }

    public s92 t(int i2, boolean z) {
        s92 s92VarG;
        int i3;
        if (i2 == 1) {
            return z ? s92.b(0, Math.max(u().b, k().b), 0, 0) : s92.b(0, k().b, 0, 0);
        }
        if (i2 == 2) {
            if (z) {
                s92 s92VarU = u();
                s92 s92VarI = i();
                return s92.b(Math.max(s92VarU.a, s92VarI.a), 0, Math.max(s92VarU.c, s92VarI.c), Math.max(s92VarU.d, s92VarI.d));
            }
            s92 s92VarK = k();
            gh5 gh5Var = this.f;
            s92VarG = gh5Var != null ? gh5Var.g() : null;
            int iMin = s92VarK.d;
            if (s92VarG != null) {
                iMin = Math.min(iMin, s92VarG.d);
            }
            return s92.b(s92VarK.a, 0, s92VarK.c, iMin);
        }
        if (i2 != 8) {
            if (i2 == 16) {
                return j();
            }
            if (i2 == 32) {
                return h();
            }
            if (i2 == 64) {
                return l();
            }
            if (i2 != 128) {
                return s92.e;
            }
            gh5 gh5Var2 = this.f;
            n21 n21VarE = gh5Var2 != null ? gh5Var2.e() : f();
            return n21VarE != null ? s92.b(n21VarE.b(), n21VarE.d(), n21VarE.c(), n21VarE.a()) : s92.e;
        }
        s92[] s92VarArr = this.d;
        s92VarG = s92VarArr != null ? s92VarArr[gh5$l.b(8)] : null;
        if (s92VarG != null) {
            return s92VarG;
        }
        s92 s92VarK2 = k();
        s92 s92VarU2 = u();
        int i4 = s92VarK2.d;
        if (i4 > s92VarU2.d) {
            return s92.b(0, 0, 0, i4);
        }
        s92 s92Var = this.g;
        return (s92Var == null || s92Var.equals(s92.e) || (i3 = this.g.d) <= s92VarU2.d) ? s92.e : s92.b(0, 0, 0, i3);
    }

    public gh5$f(gh5 gh5Var, WindowInsets windowInsets) {
        super(gh5Var);
        this.e = null;
        this.c = windowInsets;
    }
}

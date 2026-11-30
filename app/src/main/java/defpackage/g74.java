package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff$Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable$ConstantState;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class g74 {
    public static g74 i;
    public WeakHashMap a;
    public sh4 b;
    public ok4 c;
    public final WeakHashMap d = new WeakHashMap(0);
    public TypedValue e;
    public boolean f;
    public g74$b g;
    public static final PorterDuff$Mode h = PorterDuff$Mode.SRC_IN;
    public static final g74$a j = new g74$a(6);

    public static long d(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    public static PorterDuffColorFilter f(ColorStateList colorStateList, PorterDuff$Mode porterDuff$Mode, int[] iArr) {
        if (colorStateList == null || porterDuff$Mode == null) {
            return null;
        }
        return k(colorStateList.getColorForState(iArr, 0), porterDuff$Mode);
    }

    public static synchronized g74 g() {
        try {
            if (i == null) {
                g74 g74Var = new g74();
                i = g74Var;
                o(g74Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return i;
    }

    public static synchronized PorterDuffColorFilter k(int i2, PorterDuff$Mode porterDuff$Mode) {
        PorterDuffColorFilter porterDuffColorFilterI;
        g74$a g74_a = j;
        porterDuffColorFilterI = g74_a.i(i2, porterDuff$Mode);
        if (porterDuffColorFilterI == null) {
            porterDuffColorFilterI = new PorterDuffColorFilter(i2, porterDuff$Mode);
            g74_a.j(i2, porterDuff$Mode, porterDuffColorFilterI);
        }
        return porterDuffColorFilterI;
    }

    public static boolean p(Drawable drawable) {
        return (drawable instanceof q85) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    public static void v(Drawable drawable, rz4 rz4Var, int[] iArr) {
        int[] state = drawable.getState();
        if (!u31.a(drawable) || drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = rz4Var.d;
            if (z || rz4Var.c) {
                drawable.setColorFilter(f(z ? rz4Var.a : null, rz4Var.c ? rz4Var.b : h, iArr));
            } else {
                drawable.clearColorFilter();
            }
        }
    }

    public final synchronized boolean a(Context context, long j2, Drawable drawable) {
        try {
            Drawable$ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            hp2 hp2Var = (hp2) this.d.get(context);
            if (hp2Var == null) {
                hp2Var = new hp2();
                this.d.put(context, hp2Var);
            }
            hp2Var.h(j2, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(Context context, int i2, ColorStateList colorStateList) {
        WeakHashMap weakHashMap = this.a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            this.a = weakHashMap;
        }
        ok4 ok4Var = (ok4) weakHashMap.get(context);
        if (ok4Var == null) {
            ok4Var = new ok4();
            this.a.put(context, ok4Var);
        }
        ok4Var.a(i2, colorStateList);
    }

    public final void c(Context context) {
        if (this.f) {
            return;
        }
        this.f = true;
        Drawable drawableI = i(context, u04.a);
        if (drawableI == null || !p(drawableI)) {
            this.f = false;
            uk5.a("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    public final Drawable e(Context context, int i2) {
        TypedValue typedValue = this.e;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.e = typedValue;
        }
        context.getResources().getValue(i2, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        g74$b g74_b = this.g;
        Drawable drawableA = g74_b == null ? null : g74_b.a(this, context, i2);
        if (drawableA != null) {
            drawableA.setChangingConfigurations(typedValue.changingConfigurations);
            a(context, jD, drawableA);
        }
        return drawableA;
    }

    public final synchronized Drawable h(Context context, long j2) {
        hp2 hp2Var = (hp2) this.d.get(context);
        if (hp2Var == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) hp2Var.d(j2);
        if (weakReference != null) {
            Drawable$ConstantState drawable$ConstantState = (Drawable$ConstantState) weakReference.get();
            if (drawable$ConstantState != null) {
                return drawable$ConstantState.newDrawable(context.getResources());
            }
            hp2Var.i(j2);
        }
        return null;
    }

    public synchronized Drawable i(Context context, int i2) {
        return j(context, i2, false);
    }

    public synchronized Drawable j(Context context, int i2, boolean z) {
        Drawable drawableQ;
        try {
            c(context);
            drawableQ = q(context, i2);
            if (drawableQ == null) {
                drawableQ = e(context, i2);
            }
            if (drawableQ == null) {
                drawableQ = mk0.d(context, i2);
            }
            if (drawableQ != null) {
                drawableQ = u(context, i2, z, drawableQ);
            }
            if (drawableQ != null) {
                u31.b(drawableQ);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableQ;
    }

    public synchronized ColorStateList l(Context context, int i2) {
        ColorStateList colorStateListM;
        colorStateListM = m(context, i2);
        if (colorStateListM == null) {
            g74$b g74_b = this.g;
            colorStateListM = g74_b == null ? null : g74_b.b(context, i2);
            if (colorStateListM != null) {
                b(context, i2, colorStateListM);
            }
        }
        return colorStateListM;
    }

    public final ColorStateList m(Context context, int i2) {
        ok4 ok4Var;
        WeakHashMap weakHashMap = this.a;
        if (weakHashMap == null || (ok4Var = (ok4) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) ok4Var.d(i2);
    }

    public PorterDuff$Mode n(int i2) {
        g74$b g74_b = this.g;
        if (g74_b == null) {
            return null;
        }
        return g74_b.d(i2);
    }

    public final Drawable q(Context context, int i2) {
        int next;
        sh4 sh4Var = this.b;
        if (sh4Var == null || sh4Var.isEmpty()) {
            return null;
        }
        ok4 ok4Var = this.c;
        if (ok4Var != null) {
            String str = (String) ok4Var.d(i2);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.b.get(str) == null)) {
                return null;
            }
        } else {
            this.c = new ok4();
        }
        TypedValue typedValue = this.e;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.e = typedValue;
        }
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long jD = d(typedValue);
        Drawable drawableH = h(context, jD);
        if (drawableH != null) {
            return drawableH;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.c.a(i2, name);
                ch5.a(this.b.get(name));
                if (drawableH != null) {
                    drawableH.setChangingConfigurations(typedValue.changingConfigurations);
                    a(context, jD, drawableH);
                }
            } catch (Exception e) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
            }
        }
        if (drawableH == null) {
            this.c.a(i2, "appcompat_skip_skip");
        }
        return drawableH;
    }

    public synchronized void r(Context context) {
        hp2 hp2Var = (hp2) this.d.get(context);
        if (hp2Var != null) {
            hp2Var.a();
        }
    }

    public synchronized Drawable s(Context context, r85 r85Var, int i2) {
        try {
            Drawable drawableQ = q(context, i2);
            if (drawableQ == null) {
                drawableQ = r85Var.a(i2);
            }
            if (drawableQ == null) {
                return null;
            }
            return u(context, i2, false, drawableQ);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void t(g74$b g74_b) {
        this.g = g74_b;
    }

    public final Drawable u(Context context, int i2, boolean z, Drawable drawable) {
        ColorStateList colorStateListL = l(context, i2);
        if (colorStateListL == null) {
            g74$b g74_b = this.g;
            if ((g74_b == null || !g74_b.e(context, i2, drawable)) && !w(context, i2, drawable) && z) {
                return null;
            }
            return drawable;
        }
        if (u31.a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableP = n31.p(drawable);
        n31.n(drawableP, colorStateListL);
        PorterDuff$Mode porterDuff$ModeN = n(i2);
        if (porterDuff$ModeN != null) {
            n31.o(drawableP, porterDuff$ModeN);
        }
        return drawableP;
    }

    public boolean w(Context context, int i2, Drawable drawable) {
        g74$b g74_b = this.g;
        return g74_b != null && g74_b.c(context, i2, drawable);
    }

    public static void o(g74 g74Var) {
    }
}

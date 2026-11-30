package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff$Mode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build$VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.View$AccessibilityDelegate;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class va5 {
    public static WeakHashMap a;
    public static final int[] b = {k14.b, k14.c, k14.n, k14.y, k14.B, k14.C, k14.D, k14.E, k14.F, k14.G, k14.d, k14.e, k14.f, k14.g, k14.h, k14.i, k14.j, k14.k, k14.l, k14.m, k14.o, k14.p, k14.q, k14.r, k14.s, k14.t, k14.u, k14.v, k14.w, k14.x, k14.z, k14.A};
    public static final gm3 c = new ua5();
    public static final va5$e d = new va5$e();

    public static String[] A(View view) {
        return Build$VERSION.SDK_INT >= 31 ? va5$o.a(view) : (String[]) view.getTag(k14.N);
    }

    public static int B(View view) {
        return view.getPaddingEnd();
    }

    public static int C(View view) {
        return view.getPaddingStart();
    }

    public static gh5 D(View view) {
        return va5$i.a(view);
    }

    public static CharSequence E(View view) {
        return (CharSequence) v0().e(view);
    }

    public static String F(View view) {
        return va5$h.k(view);
    }

    public static float G(View view) {
        return va5$h.l(view);
    }

    public static int H(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float I(View view) {
        return va5$h.m(view);
    }

    public static boolean J(View view) {
        return view.hasOnClickListeners();
    }

    public static boolean K(View view) {
        return view.hasOverlappingRendering();
    }

    public static boolean L(View view) {
        return view.hasTransientState();
    }

    public static boolean M(View view) {
        Boolean bool = (Boolean) b().e(view);
        return bool != null && bool.booleanValue();
    }

    public static boolean N(View view) {
        return view.isAttachedToWindow();
    }

    public static boolean O(View view) {
        return view.isLaidOut();
    }

    public static boolean P(View view) {
        Boolean bool = (Boolean) c0().e(view);
        return bool != null && bool.booleanValue();
    }

    public static void Q(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = m(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(m(view));
                    m0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError e) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(m(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static gh5 R(View view, gh5 gh5Var) {
        WindowInsets windowInsetsS = gh5Var.s();
        if (windowInsetsS != null) {
            WindowInsets windowInsetsB = va5$g.b(view, windowInsetsS);
            if (!windowInsetsB.equals(windowInsetsS)) {
                return gh5.u(windowInsetsB, view);
            }
        }
        return gh5Var;
    }

    public static va5$f S() {
        return new va5$b(k14.K, CharSequence.class, 8, 28);
    }

    public static fk0 T(View view, fk0 fk0Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(fk0Var);
            view.getClass();
            view.getId();
        }
        if (Build$VERSION.SDK_INT >= 31) {
            return va5$o.b(view, fk0Var);
        }
        fm3 fm3Var = (fm3) view.getTag(k14.M);
        if (fm3Var == null) {
            return u(view).a(fk0Var);
        }
        fk0 fk0VarA = fm3Var.a(view, fk0Var);
        if (fk0VarA == null) {
            return null;
        }
        return u(view).a(fk0VarA);
    }

    public static void U(View view) {
        view.postInvalidateOnAnimation();
    }

    public static void V(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static void W(View view, Runnable runnable, long j) {
        view.postOnAnimationDelayed(runnable, j);
    }

    public static void X(View view, int i) {
        Y(i, view);
        Q(view, 0);
    }

    public static void Y(int i, View view) {
        List listN = n(view);
        for (int i2 = 0; i2 < listN.size(); i2++) {
            if (((f2$a) listN.get(i2)).b() == i) {
                listN.remove(i2);
                return;
            }
        }
    }

    public static void Z(View view, f2$a f2_a, CharSequence charSequence, i2 i2Var) {
        if (i2Var == null && charSequence == null) {
            X(view, f2_a.b());
        } else {
            d(view, f2_a.a(charSequence, i2Var));
        }
    }

    public static void a0(View view) {
        va5$g.c(view);
    }

    public static va5$f b() {
        return new va5$d(k14.J, Boolean.class, 28);
    }

    public static void b0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i, int i2) {
        va5$m.d(view, context, iArr, attributeSet, typedArray, i, i2);
    }

    public static int c(View view, CharSequence charSequence, i2 i2Var) {
        int iO = o(view, charSequence);
        if (iO != -1) {
            d(view, new f2$a(iO, charSequence, i2Var));
        }
        return iO;
    }

    public static va5$f c0() {
        return new va5$a(k14.O, Boolean.class, 28);
    }

    public static void d(View view, f2$a f2_a) {
        i(view);
        Y(f2_a.b(), view);
        n(view).add(f2_a);
        Q(view, 0);
    }

    public static void d0(View view, x1 x1Var) {
        if (x1Var == null && (l(view) instanceof x1$a)) {
            x1Var = new x1();
        }
        m0(view);
        view.setAccessibilityDelegate(x1Var == null ? null : x1Var.d());
    }

    public static yb5 e(View view) {
        WeakHashMap weakHashMap = a;
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            a = weakHashMap;
        }
        yb5 yb5Var = (yb5) weakHashMap.get(view);
        if (yb5Var != null) {
            return yb5Var;
        }
        yb5 yb5Var2 = new yb5(view);
        a.put(view, yb5Var2);
        return yb5Var2;
    }

    public static void e0(View view, CharSequence charSequence) {
        S().f(view, charSequence);
        if (charSequence != null) {
            d.a(view);
        } else {
            d.c(view);
        }
    }

    public static gh5 f(View view, gh5 gh5Var, Rect rect) {
        return va5$h.b(view, gh5Var, rect);
    }

    public static void f0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static gh5 g(View view, gh5 gh5Var) {
        WindowInsets windowInsetsS = gh5Var.s();
        if (windowInsetsS != null) {
            WindowInsets windowInsetsA = va5$g.a(view, windowInsetsS);
            if (!windowInsetsA.equals(windowInsetsS)) {
                return gh5.u(windowInsetsA, view);
            }
        }
        return gh5Var;
    }

    public static void g0(View view, ColorStateList colorStateList) {
        va5$h.q(view, colorStateList);
    }

    public static boolean h(View view, KeyEvent keyEvent) {
        return false;
    }

    public static void h0(View view, PorterDuff$Mode porterDuff$Mode) {
        va5$h.r(view, porterDuff$Mode);
    }

    public static void i(View view) {
        x1 x1VarK = k(view);
        if (x1VarK == null) {
            x1VarK = new x1();
        }
        d0(view, x1VarK);
    }

    public static void i0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    public static int j() {
        return View.generateViewId();
    }

    public static void j0(View view, float f) {
        va5$h.s(view, f);
    }

    public static x1 k(View view) {
        View$AccessibilityDelegate view$AccessibilityDelegateL = l(view);
        if (view$AccessibilityDelegateL == null) {
            return null;
        }
        return view$AccessibilityDelegateL instanceof x1$a ? ((x1$a) view$AccessibilityDelegateL).a : new x1(view$AccessibilityDelegateL);
    }

    public static void k0(View view, boolean z) {
        view.setHasTransientState(z);
    }

    public static View$AccessibilityDelegate l(View view) {
        return va5$m.a(view);
    }

    public static void l0(View view, int i) {
        view.setImportantForAccessibility(i);
    }

    public static CharSequence m(View view) {
        return (CharSequence) S().e(view);
    }

    public static void m0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    public static List n(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(k14.H);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(k14.H, arrayList2);
        return arrayList2;
    }

    public static void n0(View view, int i) {
        va5$k.m(view, i);
    }

    public static int o(View view, CharSequence charSequence) {
        List listN = n(view);
        for (int i = 0; i < listN.size(); i++) {
            if (TextUtils.equals(charSequence, ((f2$a) listN.get(i)).c())) {
                return ((f2$a) listN.get(i)).b();
            }
        }
        int i2 = -1;
        int i3 = 0;
        while (true) {
            int[] iArr = b;
            if (i3 >= iArr.length || i2 != -1) {
                break;
            }
            int i4 = iArr[i3];
            boolean z = true;
            for (int i5 = 0; i5 < listN.size(); i5++) {
                z &= ((f2$a) listN.get(i5)).b() != i4;
            }
            if (z) {
                i2 = i4;
            }
            i3++;
        }
        return i2;
    }

    public static void o0(View view, dl3 dl3Var) {
        va5$h.u(view, dl3Var);
    }

    public static ColorStateList p(View view) {
        return va5$h.g(view);
    }

    public static void p0(View view, int i, int i2, int i3, int i4) {
        view.setPaddingRelative(i, i2, i3, i4);
    }

    public static PorterDuff$Mode q(View view) {
        return va5$h.h(view);
    }

    public static void q0(View view, mv3 mv3Var) {
        va5$j.d(view, (PointerIcon) (mv3Var != null ? mv3Var.a() : null));
    }

    public static Rect r(View view) {
        return view.getClipBounds();
    }

    public static void r0(View view, int i, int i2) {
        va5$i.d(view, i, i2);
    }

    public static Display s(View view) {
        return view.getDisplay();
    }

    public static void s0(View view, String str) {
        va5$h.v(view, str);
    }

    public static float t(View view) {
        return va5$h.i(view);
    }

    public static void t0(View view, float f) {
        va5$h.w(view, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static gm3 u(View view) {
        return view instanceof gm3 ? (gm3) view : c;
    }

    public static void u0(View view, float f) {
        va5$h.x(view, f);
    }

    public static int v(View view) {
        return view.getImportantForAccessibility();
    }

    public static va5$f v0() {
        return new va5$c(k14.P, CharSequence.class, 64, 30);
    }

    public static int w(View view) {
        return va5$k.c(view);
    }

    public static void w0(View view) {
        va5$h.z(view);
    }

    public static int x(View view) {
        return view.getLayoutDirection();
    }

    public static int y(View view) {
        return view.getMinimumHeight();
    }

    public static int z(View view) {
        return view.getMinimumWidth();
    }

    public static /* synthetic */ fk0 a(fk0 fk0Var) {
        return fk0Var;
    }
}

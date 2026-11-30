package defpackage;

import android.R$attr;
import android.R$id;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager$NameNotFoundException;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.LayoutInflater$Factory2;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import android.view.ViewParent;
import android.view.Window;
import android.view.Window$Callback;
import android.view.WindowManager;
import android.view.WindowManager$LayoutParams;
import android.widget.FrameLayout;
import android.widget.FrameLayout$LayoutParams;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.e$a;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.lifecycle.g$b;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob extends nb implements e$a, LayoutInflater$Factory2 {
    public static final sh4 l0 = new sh4();
    public static final boolean m0 = false;
    public static final int[] n0 = {R$attr.windowBackground};
    public static final boolean o0 = !"robolectric".equals(Build.FINGERPRINT);
    public static final boolean p0 = true;
    public boolean A;
    public ViewGroup B;
    public TextView C;
    public View D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public ob$s[] M;
    public ob$s N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public Configuration S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public ob$o X;
    public ob$o Y;
    public boolean Z;
    public int c0;
    public final Runnable d0;
    public boolean e0;
    public Rect f0;
    public Rect g0;
    public sc h0;
    public ij2 i0;
    public final Object j;
    public OnBackInvokedDispatcher j0;
    public final Context k;
    public OnBackInvokedCallback k0;
    public Window l;
    public ob$m m;
    public final hb n;
    public l2 o;
    public MenuInflater p;
    public CharSequence q;
    public op0 r;
    public ob$f s;
    public ob$t t;
    public p2 u;
    public ActionBarContextView v;
    public PopupWindow w;
    public Runnable x;
    public yb5 y;
    public boolean z;

    public ob(Context context, Window window, hb hbVar, Object obj) {
        db dbVarY0;
        this.y = null;
        this.z = true;
        this.T = -100;
        this.d0 = new ob$a(this);
        this.k = context;
        this.n = hbVar;
        this.j = obj;
        if (this.T == -100 && (obj instanceof Dialog) && (dbVarY0 = Y0()) != null) {
            this.T = dbVarY0.i0().p();
        }
        if (this.T == -100) {
            sh4 sh4Var = l0;
            Integer num = (Integer) sh4Var.get(obj.getClass().getName());
            if (num != null) {
                this.T = num.intValue();
                sh4Var.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            T(window);
        }
        ub.h();
    }

    public static Configuration l0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = BitmapDescriptorFactory.HUE_RED;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f = configuration.fontScale;
            float f2 = configuration2.fontScale;
            if (f != f2) {
                configuration3.fontScale = f2;
            }
            int i = configuration.mcc;
            int i2 = configuration2.mcc;
            if (i != i2) {
                configuration3.mcc = i2;
            }
            int i3 = configuration.mnc;
            int i4 = configuration2.mnc;
            if (i3 != i4) {
                configuration3.mnc = i4;
            }
            ob$j.a(configuration, configuration2, configuration3);
            int i5 = configuration.touchscreen;
            int i6 = configuration2.touchscreen;
            if (i5 != i6) {
                configuration3.touchscreen = i6;
            }
            int i7 = configuration.keyboard;
            int i8 = configuration2.keyboard;
            if (i7 != i8) {
                configuration3.keyboard = i8;
            }
            int i9 = configuration.keyboardHidden;
            int i10 = configuration2.keyboardHidden;
            if (i9 != i10) {
                configuration3.keyboardHidden = i10;
            }
            int i11 = configuration.navigation;
            int i12 = configuration2.navigation;
            if (i11 != i12) {
                configuration3.navigation = i12;
            }
            int i13 = configuration.navigationHidden;
            int i14 = configuration2.navigationHidden;
            if (i13 != i14) {
                configuration3.navigationHidden = i14;
            }
            int i15 = configuration.orientation;
            int i16 = configuration2.orientation;
            if (i15 != i16) {
                configuration3.orientation = i16;
            }
            int i17 = configuration.screenLayout & 15;
            int i18 = configuration2.screenLayout;
            if (i17 != (i18 & 15)) {
                configuration3.screenLayout |= i18 & 15;
            }
            int i19 = configuration.screenLayout & 192;
            int i20 = configuration2.screenLayout;
            if (i19 != (i20 & 192)) {
                configuration3.screenLayout |= i20 & 192;
            }
            int i21 = configuration.screenLayout & 48;
            int i22 = configuration2.screenLayout;
            if (i21 != (i22 & 48)) {
                configuration3.screenLayout |= i22 & 48;
            }
            int i23 = configuration.screenLayout & 768;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 768)) {
                configuration3.screenLayout |= i24 & 768;
            }
            ob$k.a(configuration, configuration2, configuration3);
            int i25 = configuration.uiMode & 15;
            int i26 = configuration2.uiMode;
            if (i25 != (i26 & 15)) {
                configuration3.uiMode |= i26 & 15;
            }
            int i27 = configuration.uiMode & 48;
            int i28 = configuration2.uiMode;
            if (i27 != (i28 & 48)) {
                configuration3.uiMode |= i28 & 48;
            }
            int i29 = configuration.screenWidthDp;
            int i30 = configuration2.screenWidthDp;
            if (i29 != i30) {
                configuration3.screenWidthDp = i30;
            }
            int i31 = configuration.screenHeightDp;
            int i32 = configuration2.screenHeightDp;
            if (i31 != i32) {
                configuration3.screenHeightDp = i32;
            }
            int i33 = configuration.smallestScreenWidthDp;
            int i34 = configuration2.smallestScreenWidthDp;
            if (i33 != i34) {
                configuration3.smallestScreenWidthDp = i34;
            }
            ob$h.b(configuration, configuration2, configuration3);
        }
        return configuration3;
    }

    @Override // defpackage.nb
    public void A(Bundle bundle) {
        i0();
    }

    public int A0(Context context, int i) {
        if (i == -100) {
            return -1;
        }
        if (i != -1) {
            if (i == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return p0(context).c();
            }
            if (i != 1 && i != 2) {
                if (i == 3) {
                    return o0(context).c();
                }
                uk5.a("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                return 0;
            }
        }
        return i;
    }

    @Override // defpackage.nb
    public void B() {
        l2 l2VarT = t();
        if (l2VarT != null) {
            l2VarT.r(true);
        }
    }

    public boolean B0() {
        boolean z = this.O;
        this.O = false;
        ob$s ob_sR0 = r0(0, false);
        if (ob_sR0 != null && ob_sR0.o) {
            if (!z) {
                a0(ob_sR0, true);
            }
            return true;
        }
        p2 p2Var = this.u;
        if (p2Var != null) {
            p2Var.c();
            return true;
        }
        l2 l2VarT = t();
        return l2VarT != null && l2VarT.g();
    }

    public boolean C0(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.O = (keyEvent.getFlags() & 128) != 0;
        } else if (i == 82) {
            D0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // defpackage.nb
    public void D() {
        R(true, false);
    }

    public final boolean D0(int i, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        ob$s ob_sR0 = r0(i, true);
        if (ob_sR0.o) {
            return false;
        }
        return N0(ob_sR0, keyEvent);
    }

    @Override // defpackage.nb
    public void E() {
        l2 l2VarT = t();
        if (l2VarT != null) {
            l2VarT.r(false);
        }
    }

    public boolean E0(int i, KeyEvent keyEvent) {
        l2 l2VarT = t();
        if (l2VarT != null && l2VarT.n(i, keyEvent)) {
            return true;
        }
        ob$s ob_s = this.N;
        if (ob_s != null && M0(ob_s, keyEvent.getKeyCode(), keyEvent, 1)) {
            ob$s ob_s2 = this.N;
            if (ob_s2 != null) {
                ob_s2.n = true;
            }
            return true;
        }
        if (this.N == null) {
            ob$s ob_sR0 = r0(0, true);
            N0(ob_sR0, keyEvent);
            boolean zM0 = M0(ob_sR0, keyEvent.getKeyCode(), keyEvent, 1);
            ob_sR0.m = false;
            if (zM0) {
                return true;
            }
        }
        return false;
    }

    public boolean F0(int i, KeyEvent keyEvent) {
        if (i != 4) {
            if (i == 82) {
                G0(0, keyEvent);
                return true;
            }
        } else if (B0()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    public final boolean G0(int i, KeyEvent keyEvent) {
        boolean zN0;
        op0 op0Var;
        if (this.u != null) {
            return false;
        }
        boolean zB = true;
        ob$s ob_sR0 = r0(i, true);
        if (i != 0 || (op0Var = this.r) == null || !op0Var.a() || ViewConfiguration.get(this.k).hasPermanentMenuKey()) {
            boolean z = ob_sR0.o;
            if (z || ob_sR0.n) {
                a0(ob_sR0, true);
                zB = z;
            } else if (ob_sR0.m) {
                if (ob_sR0.r) {
                    ob_sR0.m = false;
                    zN0 = N0(ob_sR0, keyEvent);
                } else {
                    zN0 = true;
                }
                if (zN0) {
                    K0(ob_sR0, keyEvent);
                } else {
                    zB = false;
                }
            } else {
                zB = false;
            }
        } else if (this.r.e()) {
            zB = this.r.b();
        } else if (this.R || !N0(ob_sR0, keyEvent)) {
            zB = false;
        } else {
            zB = this.r.c();
        }
        if (zB) {
            AudioManager audioManager = (AudioManager) this.k.getApplicationContext().getSystemService("audio");
            if (audioManager != null) {
                audioManager.playSoundEffect(0);
                return zB;
            }
            Log.w("AppCompatDelegate", "Couldn't get audio manager");
        }
        return zB;
    }

    @Override // defpackage.nb
    public boolean H(int i) {
        int iP0 = P0(i);
        if (this.K && iP0 == 108) {
            return false;
        }
        if (this.G && iP0 == 1) {
            this.G = false;
        }
        if (iP0 == 1) {
            X0();
            this.K = true;
            return true;
        }
        if (iP0 == 2) {
            X0();
            this.E = true;
            return true;
        }
        if (iP0 == 5) {
            X0();
            this.F = true;
            return true;
        }
        if (iP0 == 10) {
            X0();
            this.I = true;
            return true;
        }
        if (iP0 == 108) {
            X0();
            this.G = true;
            return true;
        }
        if (iP0 != 109) {
            return this.l.requestFeature(iP0);
        }
        X0();
        this.H = true;
        return true;
    }

    public void H0(int i) {
        l2 l2VarT;
        if (i != 108 || (l2VarT = t()) == null) {
            return;
        }
        l2VarT.h(true);
    }

    @Override // defpackage.nb
    public void I(int i) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R$id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.k).inflate(i, viewGroup);
        this.m.c(this.l.getCallback());
    }

    public void I0(int i) {
        if (i == 108) {
            l2 l2VarT = t();
            if (l2VarT != null) {
                l2VarT.h(false);
                return;
            }
            return;
        }
        if (i == 0) {
            ob$s ob_sR0 = r0(i, true);
            if (ob_sR0.o) {
                a0(ob_sR0, false);
            }
        }
    }

    @Override // defpackage.nb
    public void J(View view) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R$id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.m.c(this.l.getCallback());
    }

    @Override // defpackage.nb
    public void K(View view, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        i0();
        ViewGroup viewGroup = (ViewGroup) this.B.findViewById(R$id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, viewGroup$LayoutParams);
        this.m.c(this.l.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public final void K0(ob$s ob_s, KeyEvent keyEvent) {
        int i;
        ViewGroup$LayoutParams layoutParams;
        if (ob_s.o || this.R) {
            return;
        }
        if (ob_s.a == 0 && (this.k.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window$Callback window$CallbackT0 = t0();
        if (window$CallbackT0 != null && !window$CallbackT0.onMenuOpened(ob_s.a, ob_s.j)) {
            a0(ob_s, true);
            return;
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager != null && N0(ob_s, keyEvent)) {
            ViewGroup viewGroup = ob_s.g;
            if (viewGroup != null && !ob_s.q) {
                View view = ob_s.i;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i = -1;
                }
                ob_s.n = false;
                WindowManager$LayoutParams windowManager$LayoutParams = new WindowManager$LayoutParams(i, -2, ob_s.d, ob_s.e, 1002, 8519680, -3);
                windowManager$LayoutParams.gravity = ob_s.c;
                windowManager$LayoutParams.windowAnimations = ob_s.f;
                windowManager.addView(ob_s.g, windowManager$LayoutParams);
                ob_s.o = true;
                if (ob_s.a == 0) {
                    b1();
                }
            }
            if (viewGroup == null) {
                if (!w0(ob_s) || ob_s.g == null) {
                    return;
                }
            } else if (ob_s.q && viewGroup.getChildCount() > 0) {
                ob_s.g.removeAllViews();
            }
            if (!v0(ob_s) || !ob_s.b()) {
                ob_s.q = true;
                return;
            }
            ViewGroup$LayoutParams layoutParams2 = ob_s.h.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new ViewGroup$LayoutParams(-2, -2);
            }
            ob_s.g.setBackgroundResource(ob_s.b);
            ViewParent parent = ob_s.h.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(ob_s.h);
            }
            ob_s.g.addView(ob_s.h, layoutParams2);
            if (!ob_s.h.hasFocus()) {
                ob_s.h.requestFocus();
            }
            i = -2;
            ob_s.n = false;
            WindowManager$LayoutParams windowManager$LayoutParams2 = new WindowManager$LayoutParams(i, -2, ob_s.d, ob_s.e, 1002, 8519680, -3);
            windowManager$LayoutParams2.gravity = ob_s.c;
            windowManager$LayoutParams2.windowAnimations = ob_s.f;
            windowManager.addView(ob_s.g, windowManager$LayoutParams2);
            ob_s.o = true;
            if (ob_s.a == 0) {
                b1();
            }
        }
    }

    public final l2 L0() {
        return this.o;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    @Override // defpackage.nb
    public void M(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedCallback onBackInvokedCallback;
        super.M(onBackInvokedDispatcher);
        OnBackInvokedDispatcher onBackInvokedDispatcher2 = this.j0;
        if (onBackInvokedDispatcher2 != null && (onBackInvokedCallback = this.k0) != null) {
            ob$l.c(onBackInvokedDispatcher2, onBackInvokedCallback);
            this.k0 = null;
        }
        if (onBackInvokedDispatcher == null) {
            Object obj = this.j;
            if (!(obj instanceof Activity) || ((Activity) obj).getWindow() == null) {
                this.j0 = onBackInvokedDispatcher;
            } else {
                this.j0 = ob$l.a((Activity) this.j);
            }
        } else {
            this.j0 = onBackInvokedDispatcher;
        }
        b1();
    }

    public final boolean M0(ob$s ob_s, int i, KeyEvent keyEvent, int i2) {
        e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((ob_s.m || N0(ob_s, keyEvent)) && (eVar = ob_s.j) != null) {
            zPerformShortcut = eVar.performShortcut(i, keyEvent, i2);
        }
        if (zPerformShortcut && (i2 & 1) == 0 && this.r == null) {
            a0(ob_s, true);
        }
        return zPerformShortcut;
    }

    @Override // defpackage.nb
    public void N(int i) {
        this.U = i;
    }

    public final boolean N0(ob$s ob_s, KeyEvent keyEvent) {
        op0 op0Var;
        op0 op0Var2;
        op0 op0Var3;
        if (this.R) {
            return false;
        }
        if (ob_s.m) {
            return true;
        }
        ob$s ob_s2 = this.N;
        if (ob_s2 != null && ob_s2 != ob_s) {
            a0(ob_s2, false);
        }
        Window$Callback window$CallbackT0 = t0();
        if (window$CallbackT0 != null) {
            ob_s.i = window$CallbackT0.onCreatePanelView(ob_s.a);
        }
        int i = ob_s.a;
        boolean z = i == 0 || i == 108;
        if (z && (op0Var3 = this.r) != null) {
            op0Var3.f();
        }
        if (ob_s.i == null) {
            if (z) {
                L0();
            }
            e eVar = ob_s.j;
            if (eVar == null || ob_s.r) {
                if (eVar == null && (!x0(ob_s) || ob_s.j == null)) {
                    return false;
                }
                if (z && this.r != null) {
                    ob$f ob_f = this.s;
                    if (ob_f == null) {
                        ob_f = new ob$f(this);
                        this.s = ob_f;
                    }
                    this.r.d(ob_s.j, ob_f);
                }
                ob_s.j.d0();
                if (!window$CallbackT0.onCreatePanelMenu(ob_s.a, ob_s.j)) {
                    ob_s.c(null);
                    if (z && (op0Var = this.r) != null) {
                        op0Var.d(null, this.s);
                    }
                    return false;
                }
                ob_s.r = false;
            }
            ob_s.j.d0();
            Bundle bundle = ob_s.s;
            if (bundle != null) {
                ob_s.j.P(bundle);
                ob_s.s = null;
            }
            if (!window$CallbackT0.onPreparePanel(0, ob_s.i, ob_s.j)) {
                if (z && (op0Var2 = this.r) != null) {
                    op0Var2.d(null, this.s);
                }
                ob_s.j.c0();
                return false;
            }
            boolean z2 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            ob_s.p = z2;
            ob_s.j.setQwertyMode(z2);
            ob_s.j.c0();
        }
        ob_s.m = true;
        ob_s.n = false;
        this.N = ob_s;
        return true;
    }

    @Override // defpackage.nb
    public final void O(CharSequence charSequence) {
        this.q = charSequence;
        op0 op0Var = this.r;
        if (op0Var != null) {
            op0Var.setWindowTitle(charSequence);
            return;
        }
        if (L0() != null) {
            L0().s(charSequence);
            return;
        }
        TextView textView = this.C;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void O0(boolean z) {
        op0 op0Var = this.r;
        if (op0Var == null || !op0Var.a() || (ViewConfiguration.get(this.k).hasPermanentMenuKey() && !this.r.g())) {
            ob$s ob_sR0 = r0(0, true);
            ob_sR0.q = true;
            a0(ob_sR0, false);
            K0(ob_sR0, null);
            return;
        }
        Window$Callback window$CallbackT0 = t0();
        if (this.r.e() && z) {
            this.r.b();
            if (this.R) {
                return;
            }
            window$CallbackT0.onPanelClosed(108, r0(0, true).j);
            return;
        }
        if (window$CallbackT0 == null || this.R) {
            return;
        }
        if (this.Z && (this.c0 & 1) != 0) {
            this.l.getDecorView().removeCallbacks(this.d0);
            this.d0.run();
        }
        ob$s ob_sR1 = r0(0, true);
        e eVar = ob_sR1.j;
        if (eVar == null || ob_sR1.r || !window$CallbackT0.onPreparePanel(0, ob_sR1.i, eVar)) {
            return;
        }
        window$CallbackT0.onMenuOpened(108, ob_sR1.j);
        this.r.c();
    }

    public final int P0(int i) {
        if (i == 8) {
            return 108;
        }
        if (i == 9) {
            return 109;
        }
        return i;
    }

    public final boolean Q(boolean z) {
        return R(z, true);
    }

    public void Q0(Configuration configuration, xm2 xm2Var) {
        ob$j.d(configuration, xm2Var);
    }

    public final boolean R(boolean z, boolean z2) {
        if (this.R) {
            return false;
        }
        int iV = V();
        int iA0 = A0(this.k, iV);
        xm2 xm2VarU = Build$VERSION.SDK_INT < 33 ? U(this.k) : null;
        if (!z2 && xm2VarU != null) {
            xm2VarU = q0(this.k.getResources().getConfiguration());
        }
        boolean zA1 = a1(iA0, xm2VarU, z);
        if (iV == 0) {
            p0(this.k).e();
        } else {
            ob$o ob_o = this.X;
            if (ob_o != null) {
                ob_o.a();
            }
        }
        if (iV == 3) {
            o0(this.k).e();
            return zA1;
        }
        ob$o ob_o2 = this.Y;
        if (ob_o2 != null) {
            ob_o2.a();
        }
        return zA1;
    }

    public void R0(xm2 xm2Var) {
        ob$j.c(xm2Var);
    }

    public final void S() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.B.findViewById(R$id.content);
        View decorView = this.l.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(a34.v0);
        typedArrayObtainStyledAttributes.getValue(a34.H0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(a34.I0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(a34.F0)) {
            typedArrayObtainStyledAttributes.getValue(a34.F0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(a34.G0)) {
            typedArrayObtainStyledAttributes.getValue(a34.G0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(a34.D0)) {
            typedArrayObtainStyledAttributes.getValue(a34.D0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(a34.E0)) {
            typedArrayObtainStyledAttributes.getValue(a34.E0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    public final boolean S0() {
        ViewGroup viewGroup;
        return this.A && (viewGroup = this.B) != null && va5.O(viewGroup);
    }

    public final void T(Window window) {
        if (this.l != null) {
            uk5.a("AppCompat has already installed itself into the Window");
            return;
        }
        Window$Callback callback = window.getCallback();
        if (callback instanceof ob$m) {
            uk5.a("AppCompat has already installed itself into the Window");
            return;
        }
        ob$m ob_m = new ob$m(this, callback);
        this.m = ob_m;
        window.setCallback(ob_m);
        tz4 tz4VarT = tz4.t(this.k, null, n0);
        Drawable drawableG = tz4VarT.g(0);
        if (drawableG != null) {
            window.setBackgroundDrawable(drawableG);
        }
        tz4VarT.v();
        this.l = window;
        if (Build$VERSION.SDK_INT < 33 || this.j0 != null) {
            return;
        }
        M(null);
    }

    public final boolean T0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.l.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || va5.N((View) viewParent)) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    public xm2 U(Context context) {
        xm2 xm2VarS;
        if (Build$VERSION.SDK_INT >= 33 || (xm2VarS = nb.s()) == null) {
            return null;
        }
        xm2 xm2VarQ0 = q0(context.getApplicationContext().getResources().getConfiguration());
        xm2 xm2VarB = an2.b(xm2VarS, xm2VarQ0);
        return xm2VarB.e() ? xm2VarQ0 : xm2VarB;
    }

    public boolean U0() {
        if (this.j0 == null) {
            return false;
        }
        ob$s ob_sR0 = r0(0, false);
        return (ob_sR0 != null && ob_sR0.o) || this.u != null;
    }

    public final int V() {
        int i = this.T;
        return i != -100 ? i : nb.o();
    }

    public p2 V0(p2$a p2_a) {
        hb hbVar;
        if (p2_a == null) {
            xm5.a("ActionMode callback can not be null.");
            return null;
        }
        p2 p2Var = this.u;
        if (p2Var != null) {
            p2Var.c();
        }
        ob$g ob_g = new ob$g(this, p2_a);
        l2 l2VarT = t();
        if (l2VarT != null) {
            p2 p2VarT = l2VarT.t(ob_g);
            this.u = p2VarT;
            if (p2VarT != null && (hbVar = this.n) != null) {
                hbVar.e(p2VarT);
            }
        }
        if (this.u == null) {
            this.u = W0(ob_g);
        }
        b1();
        return this.u;
    }

    public void W(int i, ob$s ob_s, Menu menu) {
        if (menu == null) {
            if (ob_s == null && i >= 0) {
                ob$s[] ob_sArr = this.M;
                if (i < ob_sArr.length) {
                    ob_s = ob_sArr[i];
                }
            }
            if (ob_s != null) {
                menu = ob_s.j;
            }
        }
        if ((ob_s == null || ob_s.o) && !this.R) {
            this.m.d(this.l.getCallback(), i, menu);
        }
    }

    public p2 W0(p2$a p2_a) {
        p2 p2VarA;
        hb hbVar;
        h0();
        p2 p2Var = this.u;
        if (p2Var != null) {
            p2Var.c();
        }
        if (!(p2_a instanceof ob$g)) {
            p2_a = new ob$g(this, p2_a);
        }
        hb hbVar2 = this.n;
        if (hbVar2 == null || this.R) {
            p2VarA = null;
        } else {
            try {
                p2VarA = hbVar2.a(p2_a);
            } catch (AbstractMethodError unused) {
                p2VarA = null;
            }
        }
        if (p2VarA != null) {
            this.u = p2VarA;
        } else {
            if (this.v == null) {
                if (this.J) {
                    TypedValue typedValue = new TypedValue();
                    Resources$Theme theme = this.k.getTheme();
                    theme.resolveAttribute(k04.d, typedValue, true);
                    int i = typedValue.resourceId;
                    Context ok0Var = this.k;
                    if (i != 0) {
                        Resources$Theme resources$ThemeNewTheme = ok0Var.getResources().newTheme();
                        resources$ThemeNewTheme.setTo(theme);
                        resources$ThemeNewTheme.applyStyle(typedValue.resourceId, true);
                        ok0Var = new ok0(this.k, 0);
                        ok0Var.getTheme().setTo(resources$ThemeNewTheme);
                    }
                    this.v = new ActionBarContextView(ok0Var);
                    PopupWindow popupWindow = new PopupWindow(ok0Var, (AttributeSet) null, k04.f);
                    this.w = popupWindow;
                    wv3.b(popupWindow, 2);
                    this.w.setContentView(this.v);
                    this.w.setWidth(-1);
                    ok0Var.getTheme().resolveAttribute(k04.b, typedValue, true);
                    this.v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, ok0Var.getResources().getDisplayMetrics()));
                    this.w.setHeight(-2);
                    this.x = new ob$d(this);
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.B.findViewById(i14.h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(m0()));
                        this.v = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.v != null) {
                h0();
                this.v.k();
                em4 em4Var = new em4(this.v.getContext(), this.v, p2_a, this.w == null);
                if (p2_a.c(em4Var, em4Var.e())) {
                    em4Var.k();
                    this.v.h(em4Var);
                    this.u = em4Var;
                    boolean zS0 = S0();
                    ActionBarContextView actionBarContextView = this.v;
                    if (zS0) {
                        actionBarContextView.setAlpha(BitmapDescriptorFactory.HUE_RED);
                        yb5 yb5VarB = va5.e(this.v).b(1.0f);
                        this.y = yb5VarB;
                        yb5VarB.g(new ob$e(this));
                    } else {
                        actionBarContextView.setAlpha(1.0f);
                        this.v.setVisibility(0);
                        if (this.v.getParent() instanceof View) {
                            va5.a0((View) this.v.getParent());
                        }
                    }
                    if (this.w != null) {
                        this.l.getDecorView().post(this.x);
                    }
                } else {
                    this.u = null;
                }
            }
        }
        p2 p2Var2 = this.u;
        if (p2Var2 != null && (hbVar = this.n) != null) {
            hbVar.e(p2Var2);
        }
        b1();
        return this.u;
    }

    public void X(e eVar) {
        if (this.L) {
            return;
        }
        this.L = true;
        this.r.l();
        Window$Callback window$CallbackT0 = t0();
        if (window$CallbackT0 != null && !this.R) {
            window$CallbackT0.onPanelClosed(108, eVar);
        }
        this.L = false;
    }

    public final void X0() {
        if (this.A) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void Y() {
        ob$o ob_o = this.X;
        if (ob_o != null) {
            ob_o.a();
        }
        ob$o ob_o2 = this.Y;
        if (ob_o2 != null) {
            ob_o2.a();
        }
    }

    public final db Y0() {
        for (Context baseContext = this.k; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof db) {
                return (db) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    public void Z(int i) {
        a0(r0(i, true), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Z0(Configuration configuration) {
        Activity activity = (Activity) this.j;
        if (activity instanceof uk2) {
            if (((uk2) activity).getLifecycle().b().isAtLeast(g$b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.Q || this.R) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    @Override // androidx.appcompat.view.menu.e$a
    public boolean a(e eVar, MenuItem menuItem) {
        ob$s ob_sK0;
        Window$Callback window$CallbackT0 = t0();
        if (window$CallbackT0 == null || this.R || (ob_sK0 = k0(eVar.D())) == null) {
            return false;
        }
        return window$CallbackT0.onMenuItemSelected(ob_sK0.a, menuItem);
    }

    public void a0(ob$s ob_s, boolean z) {
        ViewGroup viewGroup;
        op0 op0Var;
        if (z && ob_s.a == 0 && (op0Var = this.r) != null && op0Var.e()) {
            X(ob_s.j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager != null && ob_s.o && (viewGroup = ob_s.g) != null) {
            windowManager.removeView(viewGroup);
            if (z) {
                W(ob_s.a, ob_s, null);
            }
        }
        ob_s.m = false;
        ob_s.n = false;
        ob_s.o = false;
        ob_s.h = null;
        ob_s.q = true;
        if (this.N == ob_s) {
            this.N = null;
        }
        if (ob_s.a == 0) {
            b1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    public final boolean a1(int i, xm2 xm2Var, boolean z) {
        boolean z2;
        Configuration configurationB0 = b0(this.k, i, xm2Var, null, false);
        int iN0 = n0(this.k);
        Configuration configuration = this.S;
        if (configuration == null) {
            configuration = this.k.getResources().getConfiguration();
        }
        int i2 = configuration.uiMode & 48;
        int i3 = configurationB0.uiMode & 48;
        xm2 xm2VarQ0 = q0(configuration);
        xm2 xm2VarQ1 = xm2Var == null ? null : q0(configurationB0);
        int i4 = i2 != i3 ? 512 : 0;
        if (xm2VarQ1 != null && !xm2VarQ0.equals(xm2VarQ1)) {
            i4 |= 8196;
        }
        boolean z3 = true;
        if (((~iN0) & i4) != 0 && z && this.P && (o0 || this.Q)) {
            Object obj = this.j;
            if (!(obj instanceof Activity) || ((Activity) obj).isChild()) {
                z2 = false;
            } else {
                s2.k((Activity) this.j);
                z2 = true;
            }
        } else {
            z2 = false;
        }
        if (z2 || i4 == 0) {
            z3 = z2;
        } else {
            c1(i3, xm2VarQ1, (iN0 & i4) == i4, null);
        }
        if (z3) {
            Object obj2 = this.j;
            if (obj2 instanceof db) {
                if ((i4 & 512) != 0) {
                    ((db) obj2).o0(i);
                }
                if ((i4 & 4) != 0) {
                    ((db) this.j).n0(xm2Var);
                }
            }
        }
        if (z3 && xm2VarQ1 != null) {
            R0(q0(this.k.getResources().getConfiguration()));
        }
        return z3;
    }

    @Override // androidx.appcompat.view.menu.e$a
    public void b(e eVar) {
        O0(true);
    }

    public final Configuration b0(Context context, int i, xm2 xm2Var, Configuration configuration, boolean z) {
        int i2;
        if (i == 1) {
            i2 = 16;
        } else if (i != 2) {
            i2 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i2 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = BitmapDescriptorFactory.HUE_RED;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i2 | (configuration2.uiMode & (-49));
        if (xm2Var != null) {
            Q0(configuration2, xm2Var);
        }
        return configuration2;
    }

    public void b1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build$VERSION.SDK_INT >= 33) {
            boolean zU0 = U0();
            if (zU0 && this.k0 == null) {
                this.k0 = ob$l.b(this.j0, this);
            } else {
                if (zU0 || (onBackInvokedCallback = this.k0) == null) {
                    return;
                }
                ob$l.c(this.j0, onBackInvokedCallback);
            }
        }
    }

    public final ViewGroup c0() {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.k.obtainStyledAttributes(a34.v0);
        if (!typedArrayObtainStyledAttributes.hasValue(a34.A0)) {
            typedArrayObtainStyledAttributes.recycle();
            uk5.a("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return null;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a34.J0, false)) {
            H(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(a34.A0, false)) {
            H(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a34.B0, false)) {
            H(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(a34.C0, false)) {
            H(10);
        }
        this.J = typedArrayObtainStyledAttributes.getBoolean(a34.w0, false);
        typedArrayObtainStyledAttributes.recycle();
        j0();
        this.l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k);
        if (this.K) {
            viewGroup = this.I ? (ViewGroup) layoutInflaterFrom.inflate(y14.o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(y14.n, (ViewGroup) null);
        } else if (this.J) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(y14.f, (ViewGroup) null);
            this.H = false;
            this.G = false;
        } else if (this.G) {
            TypedValue typedValue = new TypedValue();
            this.k.getTheme().resolveAttribute(k04.d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new ok0(this.k, typedValue.resourceId) : this.k).inflate(y14.p, (ViewGroup) null);
            op0 op0Var = (op0) viewGroup.findViewById(i14.p);
            this.r = op0Var;
            op0Var.setWindowCallback(t0());
            if (this.H) {
                this.r.h(109);
            }
            if (this.E) {
                this.r.h(2);
            }
            if (this.F) {
                this.r.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.G + ", windowActionBarOverlay: " + this.H + ", android:windowIsFloating: " + this.J + ", windowActionModeOverlay: " + this.I + ", windowNoTitle: " + this.K + " }");
        }
        va5.o0(viewGroup, new ob$b(this));
        if (this.r == null) {
            this.C = (TextView) viewGroup.findViewById(i14.L);
        }
        mc5.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(i14.b);
        ViewGroup viewGroup2 = (ViewGroup) this.l.findViewById(R$id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R$id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new ob$c(this));
        return viewGroup;
    }

    public final void c1(int i, xm2 xm2Var, boolean z, Configuration configuration) {
        Resources resources = this.k.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i | (resources.getConfiguration().uiMode & (-49));
        if (xm2Var != null) {
            Q0(configuration2, xm2Var);
        }
        resources.updateConfiguration(configuration2, null);
        int i2 = this.U;
        if (i2 != 0) {
            this.k.setTheme(i2);
            this.k.getTheme().applyStyle(this.U, true);
        }
        if (z && (this.j instanceof Activity)) {
            Z0(configuration2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View d0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z;
        if (this.h0 == null) {
            String string = this.k.obtainStyledAttributes(a34.v0).getString(a34.z0);
            if (string == null) {
                this.h0 = new sc();
            } else {
                try {
                    this.h0 = (sc) this.k.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable unused) {
                    this.h0 = new sc();
                }
            }
        }
        boolean z2 = m0;
        boolean zT0 = false;
        if (z2) {
            ij2 ij2Var = this.i0;
            if (ij2Var == null) {
                ij2Var = new ij2();
                this.i0 = ij2Var;
            }
            if (ij2Var.a(attributeSet)) {
                z = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zT0 = T0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zT0 = true;
                }
                z = zT0;
            }
        } else {
            z = zT0;
        }
        return this.h0.r(view, str, context, attributeSet, z, z2, true, r85.c());
    }

    public final int d1(gh5 gh5Var, Rect rect) {
        int iK;
        boolean z;
        boolean z2;
        if (gh5Var != null) {
            iK = gh5Var.k();
        } else {
            iK = rect != null ? rect.top : 0;
        }
        ActionBarContextView actionBarContextView = this.v;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup$MarginLayoutParams)) {
            z = false;
        } else {
            ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams = (ViewGroup$MarginLayoutParams) this.v.getLayoutParams();
            boolean z3 = true;
            if (this.v.isShown()) {
                if (this.f0 == null) {
                    this.f0 = new Rect();
                    this.g0 = new Rect();
                }
                Rect rect2 = this.f0;
                Rect rect3 = this.g0;
                if (gh5Var == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(gh5Var.i(), gh5Var.k(), gh5Var.j(), gh5Var.h());
                }
                mc5.a(this.B, rect2, rect3);
                int i = rect2.top;
                int i2 = rect2.left;
                int i3 = rect2.right;
                gh5 gh5VarD = va5.D(this.B);
                int i4 = gh5VarD == null ? 0 : gh5VarD.i();
                int iJ = gh5VarD == null ? 0 : gh5VarD.j();
                if (viewGroup$MarginLayoutParams.topMargin == i && viewGroup$MarginLayoutParams.leftMargin == i2 && viewGroup$MarginLayoutParams.rightMargin == i3) {
                    z2 = false;
                } else {
                    viewGroup$MarginLayoutParams.topMargin = i;
                    viewGroup$MarginLayoutParams.leftMargin = i2;
                    viewGroup$MarginLayoutParams.rightMargin = i3;
                    z2 = true;
                }
                if (i <= 0 || this.D != null) {
                    View view = this.D;
                    if (view != null) {
                        ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams2 = (ViewGroup$MarginLayoutParams) view.getLayoutParams();
                        int i5 = viewGroup$MarginLayoutParams2.height;
                        int i6 = viewGroup$MarginLayoutParams.topMargin;
                        if (i5 != i6 || viewGroup$MarginLayoutParams2.leftMargin != i4 || viewGroup$MarginLayoutParams2.rightMargin != iJ) {
                            viewGroup$MarginLayoutParams2.height = i6;
                            viewGroup$MarginLayoutParams2.leftMargin = i4;
                            viewGroup$MarginLayoutParams2.rightMargin = iJ;
                            this.D.setLayoutParams(viewGroup$MarginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.k);
                    this.D = view2;
                    view2.setVisibility(8);
                    FrameLayout$LayoutParams frameLayout$LayoutParams = new FrameLayout$LayoutParams(-1, viewGroup$MarginLayoutParams.topMargin, 51);
                    frameLayout$LayoutParams.leftMargin = i4;
                    frameLayout$LayoutParams.rightMargin = iJ;
                    this.B.addView(this.D, -1, frameLayout$LayoutParams);
                }
                View view3 = this.D;
                z3 = view3 != null;
                if (z3 && view3.getVisibility() != 0) {
                    e1(this.D);
                }
                if (!this.I && z3) {
                    iK = 0;
                }
                z = z3;
                z3 = z2;
            } else if (viewGroup$MarginLayoutParams.topMargin != 0) {
                viewGroup$MarginLayoutParams.topMargin = 0;
                z = false;
            } else {
                z = false;
                z3 = false;
            }
            if (z3) {
                this.v.setLayoutParams(viewGroup$MarginLayoutParams);
            }
        }
        View view4 = this.D;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        return iK;
    }

    @Override // defpackage.nb
    public void e(View view, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        i0();
        ((ViewGroup) this.B.findViewById(R$id.content)).addView(view, viewGroup$LayoutParams);
        this.m.c(this.l.getCallback());
    }

    public void e0() {
        e eVar;
        op0 op0Var = this.r;
        if (op0Var != null) {
            op0Var.l();
        }
        if (this.w != null) {
            this.l.getDecorView().removeCallbacks(this.x);
            if (this.w.isShowing()) {
                try {
                    this.w.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.w = null;
        }
        h0();
        ob$s ob_sR0 = r0(0, false);
        if (ob_sR0 == null || (eVar = ob_sR0.j) == null) {
            return;
        }
        eVar.close();
    }

    public final void e1(View view) {
        int iH = va5.H(view) & 8192;
        Context context = this.k;
        view.setBackgroundColor(iH != 0 ? mk0.b(context, p04.b) : mk0.b(context, p04.a));
    }

    @Override // defpackage.nb
    public boolean f() {
        return Q(true);
    }

    public boolean f0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.j;
        if (((obj instanceof hi2$a) || (obj instanceof tb)) && (decorView = this.l.getDecorView()) != null && hi2.a(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.m.b(this.l.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? C0(keyCode, keyEvent) : F0(keyCode, keyEvent);
    }

    public void g0(int i) {
        ob$s ob_sR0;
        ob$s ob_sR1 = r0(i, true);
        if (ob_sR1.j != null) {
            Bundle bundle = new Bundle();
            ob_sR1.j.Q(bundle);
            if (bundle.size() > 0) {
                ob_sR1.s = bundle;
            }
            ob_sR1.j.d0();
            ob_sR1.j.clear();
        }
        ob_sR1.r = true;
        ob_sR1.q = true;
        if ((i != 108 && i != 0) || this.r == null || (ob_sR0 = r0(0, false)) == null) {
            return;
        }
        ob_sR0.m = false;
        N0(ob_sR0, null);
    }

    public void h0() {
        yb5 yb5Var = this.y;
        if (yb5Var != null) {
            yb5Var.c();
        }
    }

    @Override // defpackage.nb
    public Context i(Context context) {
        ob obVar;
        Context context2;
        this.P = true;
        int iA0 = A0(context, V());
        if (nb.w(context)) {
            nb.P(context);
        }
        xm2 xm2VarU = U(context);
        if (p0 && (context instanceof ContextThemeWrapper)) {
            obVar = this;
            context2 = context;
            try {
                ob$q.a((ContextThemeWrapper) context2, obVar.b0(context2, iA0, xm2VarU, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            obVar = this;
            context2 = context;
        }
        if (context2 instanceof ok0) {
            try {
                ((ok0) context2).a(obVar.b0(context2, iA0, xm2VarU, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!o0) {
            return super.i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = BitmapDescriptorFactory.HUE_RED;
        Configuration configuration2 = ob$h.a(context2, configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationB0 = obVar.b0(context2, iA0, xm2VarU, !configuration2.equals(configuration3) ? l0(configuration2, configuration3) : null, true);
        ok0 ok0Var = new ok0(context2, n24.b);
        ok0Var.a(configurationB0);
        try {
            if (context2.getTheme() != null) {
                k74$f.a(ok0Var.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.i(ok0Var);
    }

    public final void i0() {
        if (this.A) {
            return;
        }
        this.B = c0();
        CharSequence charSequenceS0 = s0();
        if (!TextUtils.isEmpty(charSequenceS0)) {
            op0 op0Var = this.r;
            if (op0Var != null) {
                op0Var.setWindowTitle(charSequenceS0);
            } else if (L0() != null) {
                L0().s(charSequenceS0);
            } else {
                TextView textView = this.C;
                if (textView != null) {
                    textView.setText(charSequenceS0);
                }
            }
        }
        S();
        J0(this.B);
        this.A = true;
        ob$s ob_sR0 = r0(0, false);
        if (this.R) {
            return;
        }
        if (ob_sR0 == null || ob_sR0.j == null) {
            y0(108);
        }
    }

    public final void j0() {
        if (this.l == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                T(((Activity) obj).getWindow());
            }
        }
        if (this.l != null) {
            return;
        }
        uk5.a("We have not been given a Window");
    }

    public ob$s k0(Menu menu) {
        ob$s[] ob_sArr = this.M;
        int length = ob_sArr != null ? ob_sArr.length : 0;
        for (int i = 0; i < length; i++) {
            ob$s ob_s = ob_sArr[i];
            if (ob_s != null && ob_s.j == menu) {
                return ob_s;
            }
        }
        return null;
    }

    @Override // defpackage.nb
    public View l(int i) {
        i0();
        return this.l.findViewById(i);
    }

    public final Context m0() {
        l2 l2VarT = t();
        Context contextJ = l2VarT != null ? l2VarT.j() : null;
        return contextJ == null ? this.k : contextJ;
    }

    @Override // defpackage.nb
    public Context n() {
        return this.k;
    }

    public final int n0(Context context) {
        if (!this.W && (this.j instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.j.getClass()), 269221888);
                if (activityInfo != null) {
                    this.V = activityInfo.configChanges;
                }
            } catch (PackageManager$NameNotFoundException unused) {
                this.V = 0;
            }
        }
        this.W = true;
        return this.V;
    }

    public final ob$o o0(Context context) {
        ob$o ob_o = this.Y;
        if (ob_o != null) {
            return ob_o;
        }
        ob$n ob_n = new ob$n(this, context);
        this.Y = ob_n;
        return ob_n;
    }

    @Override // android.view.LayoutInflater$Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // defpackage.nb
    public int p() {
        return this.T;
    }

    public final ob$o p0(Context context) {
        ob$o ob_o = this.X;
        if (ob_o != null) {
            return ob_o;
        }
        ob$p ob_p = new ob$p(this, s45.a(context));
        this.X = ob_p;
        return ob_p;
    }

    public xm2 q0(Configuration configuration) {
        return ob$j.b(configuration);
    }

    @Override // defpackage.nb
    public MenuInflater r() {
        MenuInflater ur4Var = this.p;
        if (ur4Var == null) {
            u0();
            l2 l2Var = this.o;
            ur4Var = new ur4(l2Var != null ? l2Var.j() : this.k);
            this.p = ur4Var;
        }
        return ur4Var;
    }

    public ob$s r0(int i, boolean z) {
        ob$s[] ob_sArr = this.M;
        if (ob_sArr == null || ob_sArr.length <= i) {
            ob$s[] ob_sArr2 = new ob$s[i + 1];
            if (ob_sArr != null) {
                System.arraycopy(ob_sArr, 0, ob_sArr2, 0, ob_sArr.length);
            }
            this.M = ob_sArr2;
            ob_sArr = ob_sArr2;
        }
        ob$s ob_s = ob_sArr[i];
        if (ob_s != null) {
            return ob_s;
        }
        ob$s ob_s2 = new ob$s(i);
        ob_sArr[i] = ob_s2;
        return ob_s2;
    }

    public final CharSequence s0() {
        Object obj = this.j;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.q;
    }

    @Override // defpackage.nb
    public l2 t() {
        u0();
        return this.o;
    }

    public final Window$Callback t0() {
        return this.l.getCallback();
    }

    @Override // defpackage.nb
    public void u() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k);
        if (layoutInflaterFrom.getFactory() == null) {
            jj2.a(layoutInflaterFrom, this);
        } else {
            layoutInflaterFrom.getFactory2();
        }
    }

    public final void u0() {
        l2 dh5Var;
        i0();
        if (this.G && (dh5Var = this.o) == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                dh5Var = new dh5((Activity) this.j, this.H);
                this.o = dh5Var;
            } else if (obj instanceof Dialog) {
                dh5Var = new dh5((Dialog) this.j);
                this.o = dh5Var;
            }
            if (dh5Var != null) {
                dh5Var.q(this.e0);
            }
        }
    }

    @Override // defpackage.nb
    public void v() {
        if (L0() == null || t().k()) {
            return;
        }
        y0(0);
    }

    public final boolean v0(ob$s ob_s) {
        View view = ob_s.i;
        if (view != null) {
            ob_s.h = view;
            return true;
        }
        if (ob_s.j == null) {
            return false;
        }
        ob$t ob_t = this.t;
        if (ob_t == null) {
            ob_t = new ob$t(this);
            this.t = ob_t;
        }
        View view2 = (View) ob_s.a(ob_t);
        ob_s.h = view2;
        return view2 != null;
    }

    public final boolean w0(ob$s ob_s) {
        ob_s.d(m0());
        ob_s.g = new ob$r(this, ob_s.l);
        ob_s.c = 81;
        return true;
    }

    @Override // defpackage.nb
    public void x(Configuration configuration) {
        l2 l2VarT;
        if (this.G && this.A && (l2VarT = t()) != null) {
            l2VarT.l(configuration);
        }
        ub.b().g(this.k);
        this.S = new Configuration(this.k.getResources().getConfiguration());
        R(false, false);
    }

    public final boolean x0(ob$s ob_s) {
        Resources$Theme resources$ThemeNewTheme;
        Context context = this.k;
        int i = ob_s.a;
        if ((i == 0 || i == 108) && this.r != null) {
            TypedValue typedValue = new TypedValue();
            Resources$Theme theme = context.getTheme();
            theme.resolveAttribute(k04.d, typedValue, true);
            if (typedValue.resourceId != 0) {
                resources$ThemeNewTheme = context.getResources().newTheme();
                resources$ThemeNewTheme.setTo(theme);
                resources$ThemeNewTheme.applyStyle(typedValue.resourceId, true);
                resources$ThemeNewTheme.resolveAttribute(k04.e, typedValue, true);
            } else {
                theme.resolveAttribute(k04.e, typedValue, true);
                resources$ThemeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (resources$ThemeNewTheme == null) {
                    resources$ThemeNewTheme = context.getResources().newTheme();
                    resources$ThemeNewTheme.setTo(theme);
                }
                resources$ThemeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (resources$ThemeNewTheme != null) {
                ok0 ok0Var = new ok0(context, 0);
                ok0Var.getTheme().setTo(resources$ThemeNewTheme);
                context = ok0Var;
            }
        }
        e eVar = new e(context);
        eVar.R(this);
        ob_s.c(eVar);
        return true;
    }

    @Override // defpackage.nb
    public void y(Bundle bundle) {
        String strC;
        this.P = true;
        Q(false);
        j0();
        Object obj = this.j;
        if (obj instanceof Activity) {
            try {
                strC = x33.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                l2 l2VarL0 = L0();
                if (l2VarL0 == null) {
                    this.e0 = true;
                } else {
                    l2VarL0.q(true);
                }
            }
            nb.d(this);
        }
        this.S = new Configuration(this.k.getResources().getConfiguration());
        this.Q = true;
    }

    public final void y0(int i) {
        this.c0 = (1 << i) | this.c0;
        if (this.Z) {
            return;
        }
        va5.V(this.l.getDecorView(), this.d0);
        this.Z = true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0045  */
    @Override // defpackage.nb
    public void z() {
        if (this.j instanceof Activity) {
            nb.F(this);
        }
        if (this.Z) {
            this.l.getDecorView().removeCallbacks(this.d0);
        }
        this.R = true;
        if (this.T != -100) {
            Object obj = this.j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                l0.put(this.j.getClass().getName(), Integer.valueOf(this.T));
            } else {
                l0.remove(this.j.getClass().getName());
            }
        } else {
            l0.remove(this.j.getClass().getName());
        }
        l2 l2Var = this.o;
        if (l2Var != null) {
            l2Var.m();
        }
        Y();
    }

    public boolean z0() {
        return this.z;
    }

    @Override // android.view.LayoutInflater$Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return d0(view, str, context, attributeSet);
    }

    @Override // defpackage.nb
    public void C(Bundle bundle) {
    }

    public void J0(ViewGroup viewGroup) {
    }

    public ob(Dialog dialog, hb hbVar) {
        this(dialog.getContext(), dialog.getWindow(), hbVar, dialog);
    }

    public ob(Activity activity, hb hbVar) {
        this(activity, null, hbVar, activity);
    }
}

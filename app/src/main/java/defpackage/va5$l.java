package defpackage;

import android.view.View;
import android.view.View$OnUnhandledKeyEventListener;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class va5$l {
    public static void a(View view, va5$q va5_q) {
        sh4 sh4Var = (sh4) view.getTag(k14.Q);
        if (sh4Var == null) {
            sh4Var = new sh4();
            view.setTag(k14.Q, sh4Var);
        }
        Objects.requireNonNull(va5_q);
        View$OnUnhandledKeyEventListener wa5Var = new wa5(va5_q);
        sh4Var.put(va5_q, wa5Var);
        view.addOnUnhandledKeyEventListener(wa5Var);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, va5$q va5_q) {
        View$OnUnhandledKeyEventListener view$OnUnhandledKeyEventListener;
        sh4 sh4Var = (sh4) view.getTag(k14.Q);
        if (sh4Var == null || (view$OnUnhandledKeyEventListener = (View$OnUnhandledKeyEventListener) sh4Var.get(va5_q)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(view$OnUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, uk ukVar) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}

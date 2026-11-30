package defpackage;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff$Mode;
import android.util.Log;
import android.view.MenuItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ww2 {
    public static MenuItem a(MenuItem menuItem, q2 q2Var) {
        if (menuItem instanceof vr4) {
            return ((vr4) menuItem).a(q2Var);
        }
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return menuItem;
    }

    public static void b(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof vr4) {
            ((vr4) menuItem).setAlphabeticShortcut(c, i);
        } else {
            ww2$a.g(menuItem, c, i);
        }
    }

    public static void c(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof vr4) {
            ((vr4) menuItem).setContentDescription(charSequence);
        } else {
            ww2$a.h(menuItem, charSequence);
        }
    }

    public static void d(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof vr4) {
            ((vr4) menuItem).setIconTintList(colorStateList);
        } else {
            ww2$a.i(menuItem, colorStateList);
        }
    }

    public static void e(MenuItem menuItem, PorterDuff$Mode porterDuff$Mode) {
        if (menuItem instanceof vr4) {
            ((vr4) menuItem).setIconTintMode(porterDuff$Mode);
        } else {
            ww2$a.j(menuItem, porterDuff$Mode);
        }
    }

    public static void f(MenuItem menuItem, char c, int i) {
        if (menuItem instanceof vr4) {
            ((vr4) menuItem).setNumericShortcut(c, i);
        } else {
            ww2$a.k(menuItem, c, i);
        }
    }

    public static void g(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof vr4) {
            ((vr4) menuItem).setTooltipText(charSequence);
        } else {
            ww2$a.m(menuItem, charSequence);
        }
    }
}

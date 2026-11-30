package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class kc5 {
    public static final sc5 a = new rc5();
    public static final Property b = new kc5$a(Float.class, "translationAlpha");
    public static final Property c = new kc5$b(Rect.class, "clipBounds");

    public static void a(View view) {
        a.a(view);
    }

    public static rb5 b(View view) {
        return new qb5(view);
    }

    public static float c(View view) {
        return a.b(view);
    }

    public static fh5 d(View view) {
        return new eh5(view);
    }

    public static void e(View view) {
        a.c(view);
    }

    public static void f(View view, int i, int i2, int i3, int i4) {
        a.d(view, i, i2, i3, i4);
    }

    public static void g(View view, float f) {
        a.e(view, f);
    }

    public static void h(View view, int i) {
        a.f(view, i);
    }

    public static void i(View view, Matrix matrix) {
        a.g(view, matrix);
    }

    public static void j(View view, Matrix matrix) {
        a.h(view, matrix);
    }
}

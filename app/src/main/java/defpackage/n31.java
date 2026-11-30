package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff$Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class n31 {
    public static void a(Drawable drawable, Resources$Theme resources$Theme) {
        n31$a.a(drawable, resources$Theme);
    }

    public static boolean b(Drawable drawable) {
        return n31$a.b(drawable);
    }

    public static int c(Drawable drawable) {
        return drawable.getAlpha();
    }

    public static ColorFilter d(Drawable drawable) {
        return n31$a.c(drawable);
    }

    public static int e(Drawable drawable) {
        return n31$b.a(drawable);
    }

    public static void f(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources$Theme resources$Theme) throws XmlPullParserException, IOException {
        n31$a.d(drawable, resources, xmlPullParser, attributeSet, resources$Theme);
    }

    public static boolean g(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    public static void h(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static void i(Drawable drawable, boolean z) {
        drawable.setAutoMirrored(z);
    }

    public static void j(Drawable drawable, float f, float f2) {
        n31$a.e(drawable, f, f2);
    }

    public static void k(Drawable drawable, int i, int i2, int i3, int i4) {
        n31$a.f(drawable, i, i2, i3, i4);
    }

    public static boolean l(Drawable drawable, int i) {
        return n31$b.b(drawable, i);
    }

    public static void m(Drawable drawable, int i) {
        n31$a.g(drawable, i);
    }

    public static void n(Drawable drawable, ColorStateList colorStateList) {
        n31$a.h(drawable, colorStateList);
    }

    public static void o(Drawable drawable, PorterDuff$Mode porterDuff$Mode) {
        n31$a.i(drawable, porterDuff$Mode);
    }

    public static Drawable p(Drawable drawable) {
        return drawable;
    }
}

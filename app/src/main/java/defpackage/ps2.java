package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class ps2 {
    public static int a(Context context, int i, int i2) {
        TypedValue typedValueA = ks2.a(context, i);
        return typedValueA != null ? f(context, typedValueA) : i2;
    }

    public static int b(Context context, int i, String str) {
        return f(context, ks2.c(context, i, str));
    }

    public static int c(View view, int i) {
        return f(view.getContext(), ks2.d(view, i));
    }

    public static int d(int i, int i2) {
        return vf0.j(i2, i);
    }

    public static int e(int i, int i2, float f) {
        return d(i, vf0.o(i2, Math.round(Color.alpha(i2) * f)));
    }

    public static int f(Context context, TypedValue typedValue) {
        int i = typedValue.resourceId;
        return i != 0 ? mk0.b(context, i) : typedValue.data;
    }
}

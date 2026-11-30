package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class qs2 {
    public static Rect a(Context context, int i, int i2) {
        TypedArray typedArrayI = py4.i(context, null, o24.Q, i, i2, new int[0]);
        int dimensionPixelSize = typedArrayI.getDimensionPixelSize(o24.T, context.getResources().getDimensionPixelSize(s04.e));
        int dimensionPixelSize2 = typedArrayI.getDimensionPixelSize(o24.U, context.getResources().getDimensionPixelSize(s04.f));
        int dimensionPixelSize3 = typedArrayI.getDimensionPixelSize(o24.S, context.getResources().getDimensionPixelSize(s04.d));
        int dimensionPixelSize4 = typedArrayI.getDimensionPixelSize(o24.R, context.getResources().getDimensionPixelSize(s04.c));
        typedArrayI.recycle();
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            dimensionPixelSize3 = dimensionPixelSize;
            dimensionPixelSize = dimensionPixelSize3;
        }
        return new Rect(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
    }

    public static InsetDrawable b(Drawable drawable, Rect rect) {
        return new InsetDrawable(drawable, rect.left, rect.top, rect.right, rect.bottom);
    }
}
